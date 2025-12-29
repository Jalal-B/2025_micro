package ma.emsi.bichroujalaleddine.repositories;

import ma.emsi.bichroujalaleddine.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    // ✅ AJOUTE juste cette méthode pour OpenFeign
    @Query("SELECT u FROM UserEntity u WHERE u.id = :id")
    Optional<UserEntity> findByOnlyId(@Param("id") Long id);
}
