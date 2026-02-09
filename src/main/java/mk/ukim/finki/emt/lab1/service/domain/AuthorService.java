package mk.ukim.finki.emt.lab1.service.domain;
import mk.ukim.finki.emt.lab1.model.domain.Author;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AuthorService {
    List<Author> findAll();
    Optional<Author> findById(Long id);
    Author save(String name, String surname, Long countryId);
    Author update(Long id, String name, String surname, Long countryId);
    void deleteById(Long id);
}