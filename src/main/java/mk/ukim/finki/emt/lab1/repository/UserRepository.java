package mk.ukim.finki.emt.lab1.repository;
import mk.ukim.finki.emt.lab1.model.domain.User;
import mk.ukim.finki.emt.lab1.model.enumerations.Role;
import mk.ukim.finki.emt.lab1.model.projections.UserProjection;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    // Find user by username and password
    Optional<User> findByUsernameAndPassword(String username, String password);

    // Find user by username
    Optional<User> findByUsername(String username);

    // Fetch all users along with their shopping carts (EAGER loading)
    @EntityGraph(type = EntityGraph.EntityGraphType.FETCH, attributePaths = {"carts"})
    @Query("SELECT u FROM User u")
    List<User> fetchAll();

    // Load all users with carts using LAZY loading
    @EntityGraph(type = EntityGraph.EntityGraphType.LOAD, attributePaths = {"carts"})
    @Query("SELECT u FROM User u")
    List<User> loadAll();

    // Find a user by their role and return a UserProjection
    UserProjection findByRole(Role role);

    // Retrieve specific user details via projection
    @Query("SELECT u.username AS username, u.name AS name, u.surname AS surname FROM User u")
    List<UserProjection> takeUsernameAndNameAndSurnameByProjection();


}
