package pro.bakoai.apipvittransaction.core.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;

@Component
public class Helper {

    public String retrieveIpAddress() {
        HttpServletRequest request = ((HttpServletRequest) RequestContextHolder.getRequestAttributes());

        return request.getRemoteUser();
    }
    
}
