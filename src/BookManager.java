import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookManager {

    public void addBook(Book book) {
        String checkSql = "SELECT COUNT(*) FROM books WHERE title = ? AND author = ?";
        String insertSql = "INSERT INTO books(title, author, published_year, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection()) {
            try (PreparedStatement check = conn.prepareStatement(checkSql)) {
                check.setString(1, book.getTitle());
                check.setString(2, book.getAuthor());
                ResultSet rs = check.executeQuery();
                rs.next();
                if (rs.getInt(1) > 0) {
                    System.out.println("Sách này đã tồn tại (trùng tên + tác giả)!");
                    return;
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, book.getTitle());
                ps.setString(2, book.getAuthor());
                ps.setInt(3, book.getPublishedYear());
                ps.setDouble(4, book.getPrice());
                ps.executeUpdate();
                System.out.println("Thêm sách thành công.");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm sách: " + e.getMessage());
        }
    }

    public void updateBook(int id, Book book) {
        String sql = "UPDATE books SET title = ?, author = ?, published_year = ?, price = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Cập nhật sách thành công.");
            else System.out.println("Không tìm thấy sách có ID: " + id);
        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Xóa sách thành công.");
            else System.out.println("Không tìm thấy sách có ID: " + id);
        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa: " + e.getMessage());
        }
    }

    public void findBooksByAuthor(String author) {
        String sql = "SELECT * FROM books WHERE author ILIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + author + "%");
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- Sách của tác giả: " + author + " ---");
            boolean found = false;
            while (rs.next()) {
                System.out.println(mapBook(rs));
                found = true;
            }
            if (!found) System.out.println("Không tìm thấy sách của tác giả này.");
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm kiếm: " + e.getMessage());
        }
    }

    public void listAllBooks() {
        String sql = "SELECT * FROM books ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\n--- Danh sách sách ---");
            while (rs.next()) System.out.println(mapBook(rs));
        } catch (SQLException e) {
            System.out.println("Lỗi khi liệt kê: " + e.getMessage());
        }
    }

    private Book mapBook(ResultSet rs) throws SQLException {
        Book b = new Book();
        b.setId(rs.getInt("id"));
        b.setTitle(rs.getString("title"));
        b.setAuthor(rs.getString("author"));
        b.setPublishedYear(rs.getInt("published_year"));
        b.setPrice(rs.getDouble("price"));
        return b;
    }
}