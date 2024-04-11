package pro.bakoai.apipvittransaction.core.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public abstract class BaseEntityId {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected Long id;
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
