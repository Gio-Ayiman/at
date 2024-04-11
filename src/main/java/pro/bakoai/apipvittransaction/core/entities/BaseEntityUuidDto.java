package pro.bakoai.apipvittransaction.core.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
@SuperBuilder
@ToString
public abstract class BaseEntityUuidDto {
    protected UUID code;
}
