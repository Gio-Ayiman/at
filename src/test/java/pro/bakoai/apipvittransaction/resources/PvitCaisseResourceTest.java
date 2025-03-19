package pro.bakoai.apipvittransaction.resources;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pro.bakoai.apipvittransaction.http.entities.PvitCaisseLogin;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PvitCaisseResource.class)
public class PvitCaisseResourceTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // Pour convertir les objets en JSON

    @Test
    void testLoginReturnsJsonResponse() throws Exception {
        // Création d'un objet PvitCaisseLogin
        PvitCaisseLogin loginRequest = new PvitCaisseLogin();
        loginRequest.setLogin("testUser");
        loginRequest.setPassword("testPassword");

        // Exécution de la requête
        mockMvc.perform(post("/pvit-caisse/login") // Assure-toi que c'est bien le bon endpoint
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest))) // Convertit l'objet en JSON
                .andExpect(status().isOk()) // Vérifie que le statut est 200 OK
                .andExpect(content().contentType(MediaType.APPLICATION_JSON)) // Vérifie que le Content-Type est JSON
                .andExpect(jsonPath("$.token").value("123")); // Vérifie que la réponse contient bien "token": "123"
    }
}