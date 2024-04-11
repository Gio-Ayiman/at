package pro.bakoai.apipvittransaction.core.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString @SuperBuilder
public abstract class BaseEntityUuid {
    @Id
    @UuidGenerator
    protected UUID id;
    @CreationTimestamp
    @Column(name = "CREATED_AT")
    protected LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "UPDATED_AT")
    protected LocalDateTime updatedAt;
    @Column(name = "CREATED_BY")
    protected String createdBy;
    @Column(name = "UPDATED_BY")
    protected String updatedBy;
    @Column(name = "IS_DELETED")
    protected Boolean isDeleted;
}
