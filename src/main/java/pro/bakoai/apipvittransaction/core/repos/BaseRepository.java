package pro.bakoai.apipvittransaction.core.repos;

import jakarta.persistence.EntityManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import pro.bakoai.apipvittransaction.core.entities.BaseEntityUuid;

import java.util.UUID;

public class BaseRepository<T extends BaseEntityUuid> extends SimpleJpaRepository<T, UUID> implements JpaRepository<T, UUID> {
    public BaseRepository(JpaEntityInformation<T, ?> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
    }

    public BaseRepository(Class<T> domainClass, EntityManager entityManager) {
        super(domainClass, entityManager);
    }
}
