package mk.ukim.finki.emt.lab1.service.application;
import mk.ukim.finki.emt.lab1.dto.CreateBookDto;
import mk.ukim.finki.emt.lab1.dto.DisplayBookDto;
import mk.ukim.finki.emt.lab1.dto.UpdateBookDto;
import mk.ukim.finki.emt.lab1.model.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookApplicationService {

    List<DisplayBookDto> findAll();

    Optional<DisplayBookDto> findById(Long id);

    Optional<Book> update(Long id, UpdateBookDto book);

    void deleteById(Long id);

    Optional<Book> save(CreateBookDto createBookDto);
}