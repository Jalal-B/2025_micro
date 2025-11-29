package ma.emsi.bichroujalaleddine.repositories;

import ma.emsi.bichroujalaleddine.entities.UserEntity;
import ma.emsi.bichroujalaleddine.entities.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
