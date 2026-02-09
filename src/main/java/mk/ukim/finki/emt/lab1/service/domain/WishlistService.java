package mk.ukim.finki.emt.lab1.service.domain;

import mk.ukim.finki.emt.lab1.model.domain.Book;
import mk.ukim.finki.emt.lab1.model.domain.User;

import java.util.List;

public interface WishlistService {

    void addBookToWishlist(User user, Book book);

    void rentBooksFromWishlist(User user);

    List<Book> getWishlist(User user);
}