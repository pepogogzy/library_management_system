package mk.ukim.finki.emt.lab1.service.domain;

import mk.ukim.finki.emt.lab1.model.domain.Country;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public interface CountryService {
    List<Country> findAll();
    Optional<Country> findById(Long id);
    Optional<Country> save(Country country);
    Optional<Country> update(Long id, Country country);
    void deleteById(Long id);
}