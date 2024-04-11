package pro.bakoai.apipvittransaction.core.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter @AllArgsConstructor @NoArgsConstructor @Setter @SuperBuilder @ToString
public abstract class BaseEntityIdDto {
    protected Long code;
}
