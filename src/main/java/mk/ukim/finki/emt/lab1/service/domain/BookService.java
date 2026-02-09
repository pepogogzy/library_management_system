package mk.ukim.finki.emt.lab1.service.domain;

import mk.ukim.finki.emt.lab1.model.domain.Book;
import mk.ukim.finki.emt.lab1.dto.BookDto;
import mk.ukim.finki.emt.lab1.model.enumerations.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import java.util.List;
import java.util.Optional;

@Service
public interface BookService {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Optional<Book> save(Book book);

    Optional<Book> update(Long id, Book book);

    void deleteById(Long id);

    Book markAsRented(Long id);
}