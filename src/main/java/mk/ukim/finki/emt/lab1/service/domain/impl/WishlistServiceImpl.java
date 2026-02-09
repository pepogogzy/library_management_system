package mk.ukim.finki.emt.lab1.service.domain.impl;

import mk.ukim.finki.emt.lab1.model.domain.Book;
import mk.ukim.finki.emt.lab1.model.domain.User;
import mk.ukim.finki.emt.lab1.model.domain.Wishlist;
import mk.ukim.finki.emt.lab1.repository.BookRepository;
import mk.ukim.finki.emt.lab1.repository.WishlistRepository;
import mk.ukim.finki.emt.lab1.service.domain.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WishlistServiceImpl implements WishlistService {

    private final BookRepository bookRepository;
    private final WishlistRepository wishlistRepository;

    @Autowired
    public WishlistServiceImpl(BookRepository bookRepository, WishlistRepository wishlistRepository) {
        this.bookRepository = bookRepository;
        this.wishlistRepository = wishlistRepository;
    }

    @Override
    public void addBookToWishlist(User user, Book book) {
        // Check if book has available copies
        if (book.getAvailableCopies() > 0) {
            Wishlist wishlist = new Wishlist(user, book);
            wishlistRepository.save(wishlist); // Save wishlist entry
        } else {
            throw new RuntimeException("No available copies of the book to add to the wishlist.");
        }
    }

    @Override
    public void rentBooksFromWishlist(User user) {
        // Retrieve wishlist for user
        List<Wishlist> wishlist = wishlistRepository.findByUser(user);

        if (wishlist.isEmpty()) {
            throw new RuntimeException("Wishlist is empty. Nothing to rent.");
        }

        for (Wishlist item : wishlist) {
            Book book = item.getBook();

            // Ensure there are available copies before renting
            if (book.getAvailableCopies() > 0) {
                book.setAvailableCopies(book.getAvailableCopies() - 1);
                bookRepository.save(book); // Update book copies
            } else {
                throw new RuntimeException("No available copies for book: " + book.getName());
            }
        }

        // Clear user's wishlist after renting
        wishlistRepository.deleteByUser(user);
    }

    @Override
    public List<Book> getWishlist(User user) {
        return wishlistRepository.findByUser(user)
                .stream()
                .map(Wishlist::getBook) // Extract Book from Wishlist
                .collect(Collectors.toList());
    }
}
