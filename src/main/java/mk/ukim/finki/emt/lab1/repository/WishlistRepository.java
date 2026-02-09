package mk.ukim.finki.emt.lab1.repository;

import mk.ukim.finki.emt.lab1.model.domain.Wishlist;
import mk.ukim.finki.emt.lab1.model.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    // Find all wishlist entries for a given user
    List<Wishlist> findByUser(User user);

    // Delete all wishlist entries for a specific user
    void deleteByUser(User user);
}
