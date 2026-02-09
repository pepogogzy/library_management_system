package mk.ukim.finki.emt.lab1.web;

import mk.ukim.finki.emt.lab1.model.domain.Book;
import mk.ukim.finki.emt.lab1.model.domain.User;
import mk.ukim.finki.emt.lab1.model.exceptions.BookNotAvailableException;
import mk.ukim.finki.emt.lab1.repository.BookRepository;
import mk.ukim.finki.emt.lab1.repository.UserRepository;
import mk.ukim.finki.emt.lab1.service.domain.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    @Autowired
    public WishlistController(WishlistService wishlistService, UserRepository userRepository, BookRepository bookRepository) {
        this.wishlistService = wishlistService;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }


    @PostMapping("/add/{bookId}")
    public ResponseEntity<String> addBookToWishlist(@PathVariable Long bookId, @RequestParam String username) {
        try {
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Book book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new RuntimeException("Book not found"));


            wishlistService.addBookToWishlist(user, book);
            return ResponseEntity.ok("Book added to wishlist.");
        } catch (BookNotAvailableException e) {
            return ResponseEntity.badRequest().body("Book is not available for adding to wishlist.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<List<Book>> viewWishlist(@RequestParam String username) {
        try {
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<Book> books = wishlistService.getWishlist(user);
            if (books.isEmpty()) {
                return ResponseEntity.ok().body(List.of()); // Return empty list if no books
            }
            return ResponseEntity.ok(books);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(List.of());
        }
    }


    @PostMapping("/rent")
    public ResponseEntity<String> rentWishlist(@RequestParam String username) {
        try {
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            wishlistService.rentBooksFromWishlist(user);
            return ResponseEntity.ok("All available books rented successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
