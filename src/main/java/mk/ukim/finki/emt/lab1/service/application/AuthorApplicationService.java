package mk.ukim.finki.emt.lab1.service.application;
import mk.ukim.finki.emt.lab1.dto.CreateAuthorDto;
import mk.ukim.finki.emt.lab1.dto.DisplayAuthorDto;
import mk.ukim.finki.emt.lab1.dto.UpdateAuthorDto;

import java.util.List;
import java.util.Optional;

public interface AuthorApplicationService {

    List<DisplayAuthorDto> findAll();

    Optional<DisplayAuthorDto> findById(Long id);

    Optional<DisplayAuthorDto> update(Long id, UpdateAuthorDto updateAuthorDto);

    void deleteById(Long id);

    Optional<DisplayAuthorDto> save(CreateAuthorDto createAuthorDto);
}