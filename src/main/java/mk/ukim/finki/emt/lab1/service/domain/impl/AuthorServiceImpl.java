package mk.ukim.finki.emt.lab1.service.domain.impl;

import mk.ukim.finki.emt.lab1.model.domain.Author;
import mk.ukim.finki.emt.lab1.model.domain.Country;
import mk.ukim.finki.emt.lab1.repository.AuthorRepository;
import mk.ukim.finki.emt.lab1.repository.CountryRepository;
import mk.ukim.finki.emt.lab1.service.domain.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final CountryRepository countryRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository, CountryRepository countryRepository) {
        this.authorRepository = authorRepository;
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author save(String name, String surname, Long countryId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new RuntimeException("Country not found"));
        Author author = new Author(name, surname, country);
        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, String name, String surname, Long countryId) {
        return authorRepository.findById(id)
                .map(existingAuthor -> {
                    existingAuthor.setName(name);
                    existingAuthor.setSurname(surname);
                    Country country = countryRepository.findById(countryId)
                            .orElseThrow(() -> new RuntimeException("Country not found"));
                    existingAuthor.setCountry(country);
                    return authorRepository.save(existingAuthor);
                })
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    @Override
    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }
}