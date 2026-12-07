package com.perdeci;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.perdeci.ortak.api.DurumController;
import com.perdeci.ortak.config.GuvenlikAyarlari;

@WebMvcTest(DurumController.class)
@Import(GuvenlikAyarlari.class)
@TestPropertySource(properties = "perdeci.cors.izinli-adresler=http://localhost:5173")
class DurumControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void durumUcuGirisGerektirmez() throws Exception {
        mvc.perform(get("/api/durum"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.durum").value("calisiyor"));
    }

    @Test
    void digerUclarKapali() throws Exception {
        mvc.perform(get("/api/siparisler"))
                .andExpect(status().isUnauthorized());
    }
}
