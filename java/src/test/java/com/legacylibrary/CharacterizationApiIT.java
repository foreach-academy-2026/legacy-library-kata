package com.legacylibrary;

import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.User;
import com.legacylibrary.domain.UserType;
import com.legacylibrary.repository.BookRepository;
import com.legacylibrary.repository.SampleData;
import com.legacylibrary.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CharacterizationApiIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SampleData sampleData;

    @Autowired
    private UserRepository users;

    @Autowired
    private BookRepository books;

    @BeforeEach
    void resetData() {
        sampleData.reset();
    }

    @Test
    @DisplayName("GET /users n'expose que le nom et le type")
    void getUsersExposesOnlyNameAndType() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[0].type").value("STUDENT"))
                .andExpect(jsonPath("$[0].notes").doesNotExist())
                .andExpect(jsonPath("$[0].loans").doesNotExist());
    }

    @Test
    @DisplayName("POST /loans avec un livre inconnu répond 404")
    void postLoanWithAnUnknownBookAnswers404() throws Exception {
        postLoan("000-000", "Alice")
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Unknown book: 000-000"));
    }

    @Test
    @DisplayName("POST /loans au-delà de la limite répond 409")
    void postLoanOverTheLimitAnswers409() throws Exception {
        users.save(new User("Gaston", UserType.GUEST));
        books.save(new PaperBook("Livre 111", "Auteur inconnu", "111"));
        postLoan("111", "Gaston").andExpect(status().isOk());

        postLoan("123-456", "Gaston")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("Gaston has reached the limit of 1 loans"));
    }

    @Test
    @DisplayName("POST /loans avec un livre numérique répond 409")
    void postLoanWithAnEBookAnswers409() throws Exception {
        postLoan("999-888", "Alice").andExpect(status().isConflict());
    }

    private ResultActions postLoan(String isbn, String userName) throws Exception {
        return mockMvc.perform(post("/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"isbn\": \"" + isbn + "\", \"userName\": \"" + userName + "\"}"));
    }
}
