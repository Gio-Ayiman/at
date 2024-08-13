package pro.bakoai.apipvittransaction.http.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "api.merchant")
public class ApiMerchantConfigurationProperties {
    private String url;
    private String callbackPath;
}
