package com.maplewood.classroom;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    ObjectMapper json;

    @Test
    void loginRejectsWrongPassword() throws Exception {
        mvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"alice@maplewood.test\",\"password\":\"nope\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void requestsWithoutTokenAreRejected() throws Exception {
        mvc.perform(get("/classrooms")).andExpect(status().isUnauthorized());
    }

    @Test
    void teacherSeesOwnClassroom() throws Exception {
        mvc.perform(get("/classrooms").header("Authorization", bearer("alice@maplewood.test")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Grade 3 - Room 12"));
    }

    @Test
    void teacherReadsOwnStudent() throws Exception {
        mvc.perform(get("/students/1").header("Authorization", bearer("alice@maplewood.test")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mateo Rivas"));
    }

    @Test
    void teacherCannotListAnotherTeachersRoster() throws Exception {
        mvc.perform(get("/classrooms/1/students").header("Authorization", bearer("bob@maplewood.test")))
                .andExpect(status().isForbidden());
    }

    private String bearer(String email) throws Exception {
        String body = mvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"" + email + "\",\"password\":\"classroom123\"}"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return "Bearer " + json.readTree(body).get("token").asText();
    }
}
