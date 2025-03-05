package pro.bakoai.apipvittransaction.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.List;

@Getter
@Configuration
@PropertySource("classpath:notification.properties")
public class NotificationProperties {

    @Value("${repatriation.pvit-fees.recipients}")
    private List<String> repatriationPvitFeesRecipients;

    @Value("${repatriation.pvit-fees.title}")
    private String repatriationPvitFeesTitle;

    @Value("${repatriation.pvit-fees.message}")
    private String repatriationPvitMessage;

    @Value("${repatriation.pvit-fees.sender}")
    private String repatriationPvitSender;

}
