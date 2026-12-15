package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Étape 6 · Test d'intégration : on appelle la vraie API HTTP (controller + manager + données),
 * sans navigateur, grâce à MockMvc.
 */
@SpringBootTest        // démarre la vraie application Spring
@AutoConfigureMockMvc  // permet d'appeler l'API depuis le test
class LibraryApiIT {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void resetDatabase() {
        // La « base de données » est partagée par tous les tests (listes statiques) :
        // on la remet dans son état de départ avant chaque test.
        DatabaseHelper.reset();
    }

    @Test
    @DisplayName("GET /books renvoie la liste des livres")
    void listsTheBooks() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Clean Code"));
    }

    @Test
    @DisplayName("POST /loans crée un emprunt")
    void createsALoan() throws Exception {
        mockMvc.perform(post("/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\": \"123-456\", \"userName\": \"Alice\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.book.isbn").value("123-456"))
                .andExpect(jsonPath("$.user.name").value("Alice"));
    }

    @Test
    @DisplayName("GET /users/{name}/loans renvoie les emprunts de l'utilisateur")
    void listsTheLoansOfAUser() throws Exception {
        // Arrange : Alice emprunte « Clean Code »
        mockMvc.perform(post("/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"isbn\": \"123-456\", \"userName\": \"Alice\"}"));

        // Act & Assert
        mockMvc.perform(get("/users/Alice/loans"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].book.isbn").value("123-456"));
    }

    @Test
    @DisplayName("GET /users/{name}/loans renvoie une liste vide pour un utilisateur sans emprunt")
    void listsNoLoansForAUserWithoutLoans() throws Exception {
        // Arrange : Bob n'a aucun emprunt

        // Act & Assert
        mockMvc.perform(get("/users/Bob/loans"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("GET /users/{name}/loans répond 404 pour un utilisateur inconnu")
    void answers404ForAnUnknownUser() throws Exception {
        // Arrange : personne ne s'appelle Zoé

        // Act & Assert
        mockMvc.perform(get("/users/Zoé/loans"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /users renvoie la liste des utilisateurs")
    void listsTheUsers() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Alice"));
    }

    @Test
    @DisplayName("BUG ? POST /loans avec un livre inconnu répond 200 avec un corps vide")
    void answers200WithAnEmptyBodyForAnUnknownBook() throws Exception {
        mockMvc.perform(post("/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\": \"000-000\", \"userName\": \"Alice\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }
}
