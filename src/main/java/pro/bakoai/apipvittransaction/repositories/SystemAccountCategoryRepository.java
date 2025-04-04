package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.SystemAccountCategory;

import java.util.Optional;

@Repository
public interface SystemAccountCategoryRepository extends JpaRepository<SystemAccountCategory, Long> {
    Optional<SystemAccountCategory> findByName(String name);
}
