package mk.ukim.finki.emt.lab1.service.application.impl;

import mk.ukim.finki.emt.lab1.dto.CreateAuthorDto;
import mk.ukim.finki.emt.lab1.dto.DisplayAuthorDto;
import mk.ukim.finki.emt.lab1.dto.UpdateAuthorDto;
import mk.ukim.finki.emt.lab1.model.domain.Author;
import mk.ukim.finki.emt.lab1.model.domain.Country;
import mk.ukim.finki.emt.lab1.repository.AuthorRepository;
import mk.ukim.finki.emt.lab1.repository.CountryRepository;
import mk.ukim.finki.emt.lab1.service.application.AuthorApplicationService;
import mk.ukim.finki.emt.lab1.service.domain.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorApplicationServiceImpl implements AuthorApplicationService {

    private final AuthorService authorService;
    private final CountryRepository countryRepository;
    private final AuthorRepository authorRepository;

    public AuthorApplicationServiceImpl(AuthorService authorService, CountryRepository countryRepository, AuthorRepository authorRepository) {
        this.authorService = authorService;
        this.countryRepository = countryRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<DisplayAuthorDto> findAll() {
        return DisplayAuthorDto.from(authorService.findAll());
    }

    @Override
    public Optional<DisplayAuthorDto> findById(Long id) {
        return authorService.findById(id).map(DisplayAuthorDto::from);
    }

    @Override
    public Optional<DisplayAuthorDto> save(CreateAuthorDto createAuthorDto) {
        Country country = countryRepository.findById(createAuthorDto.countryId())
                .orElseThrow(() -> new RuntimeException("Country not found"));
        Author author = createAuthorDto.toAuthor(country);
        return Optional.of(DisplayAuthorDto.from(authorRepository.save(author)));
    }

    @Override
    public Optional<DisplayAuthorDto> update(Long id, UpdateAuthorDto updateAuthorDto) {
        Country country = countryRepository.findById(updateAuthorDto.countryId())
                .orElseThrow(() -> new RuntimeException("Country not found"));
        Author author = updateAuthorDto.toAuthor(id, country);
        return Optional.of(DisplayAuthorDto.from(authorRepository.save(author)));
    }

    @Override
    public void deleteById(Long id) {
        authorService.deleteById(id);
    }


}