package mk.ukim.finki.emt.lab1.service.application.impl;
import mk.ukim.finki.emt.lab1.dto.CreateBookDto;
import mk.ukim.finki.emt.lab1.dto.DisplayBookDto;
import mk.ukim.finki.emt.lab1.dto.UpdateBookDto;
import mk.ukim.finki.emt.lab1.model.domain.Author;
import mk.ukim.finki.emt.lab1.model.domain.Book;
import mk.ukim.finki.emt.lab1.repository.AuthorRepository;
import mk.ukim.finki.emt.lab1.repository.BookRepository;
import mk.ukim.finki.emt.lab1.service.application.BookApplicationService;
import mk.ukim.finki.emt.lab1.service.domain.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookApplicationServiceImpl(BookService bookService, BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookService = bookService;
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(bookService.findAll());
    }

    @Override
    public Optional<DisplayBookDto> findById(Long id) {
        return bookService.findById(id).map(DisplayBookDto::from);
    }

    @Override
    public Optional<Book> update(Long id, UpdateBookDto updateBookDto) {
        return bookRepository.findById(id)
                .map(existingBook -> {
                    Author author = authorRepository.findById(updateBookDto.authorId())
                            .orElseThrow(() -> new RuntimeException("Author not found"));

                    Book updatedBook = updateBookDto.toBook(id, author);
                    return bookRepository.save(updatedBook);
                });
    }
    @Override
    public Optional<Book> save(CreateBookDto createBookDto) {
        Author author = authorRepository.findById(createBookDto.authorId()).orElseThrow(() -> new RuntimeException("Author not found"));
        Book book = createBookDto.toBook(author);
        return Optional.of(bookRepository.save(book));
    }

    @Override
    public void deleteById(Long id) {
        bookService.deleteById(id);
    }
}