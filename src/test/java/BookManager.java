import org.example.Book;
import org.example.BookManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setUp() {
        bookManager = new BookManager();
    }

    @Test
    @DisplayName("Test menambahkan buku")
    void testAddBook() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang ada")
    void testRemoveExistingBook() {
        Book buku = new Book("Basis Data", "ErLangga", 2021);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Basis Data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    // Buku tidak ada
    @Test
    @DisplayName("Test menghapus buku yang tidak ada")
    void testRemoveNonExistingBook() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Jaringan Komputer"); // judul tidak ada
        assertFalse(removed); // harus false karena tidak ditemukan
        assertEquals(1, bookManager.getBookCount()); // jumlah tetap 1
    }

    @Test
    @DisplayName("FAIL: Test menghapus buku yang ada")
    void testRemoveExistingBook_Fail() {
        Book buku = new Book("Basis Data", "Erlangga", 2021);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Basis Data");

        assertTrue(removed);
        assertEquals(1, bookManager.getBookCount());
    }


    // Cari berdasarkan author
    @Test
    @DisplayName("Test mencari buku berdasarkan author")
    void testFindBooksByAuthor() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        Book buku2 = new Book("Basis Data", "Andi", 2021);
        Book buku3 = new Book("Jaringan", "Budi", 2022);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);
        bookManager.addBook(buku3);

        List<Book> result = bookManager.findBooksByAuthor("Andi");
        assertEquals(2, result.size()); // Andi menulis 2 buku
        assertTrue(result.contains(buku1));
        assertTrue(result.contains(buku2));
    }

    @Test
    @DisplayName("FAIL: Test mencari buku berdasarkan author")
    void testFindBooksByAuthor_Fail() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        Book buku2 = new Book("Basis Data", "Andi", 2021);
        Book buku3 = new Book("Jaringan", "Budi", 2022);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);
        bookManager.addBook(buku3);

        List<Book> result = bookManager.findBooksByAuthor("Andi");

        assertEquals(3, result.size());
    }

    // Dapatkan semua buku
    @Test
    @DisplayName("Test mendapatkan semua buku")
    void testGetAllBooks() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        Book buku2 = new Book("Basis Data", "Erlangga", 2021);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);

        List<Book> allBooks = bookManager.getAllBooks();
        assertEquals(2, allBooks.size());
        assertTrue(allBooks.contains(buku1));
        assertTrue(allBooks.contains(buku2));
    }
}
