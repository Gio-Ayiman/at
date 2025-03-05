package pro.bakoai.apipvittransaction.entities.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDto {
    private String message;
    private List<String> recipients;
    private String sender;
    private String channel;
    private String title;
}
