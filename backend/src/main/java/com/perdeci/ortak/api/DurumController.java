package com.perdeci.ortak.api;

import java.time.OffsetDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Ön yüzün arka uca ulaşıp ulaşamadığını kontrol ettiği basit uç. */
@RestController
@RequestMapping("/api/durum")
public class DurumController {

    public record DurumYaniti(String durum, OffsetDateTime zaman) {
    }

    @GetMapping
    public DurumYaniti durum() {
        return new DurumYaniti("calisiyor", OffsetDateTime.now());
    }
}
