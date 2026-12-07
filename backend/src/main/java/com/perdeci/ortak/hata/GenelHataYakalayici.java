package com.perdeci.ortak.hata;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Tüm modüllerin hatalarını aynı biçimde (RFC 9457 ProblemDetail) döndürür. */
@RestControllerAdvice
public class GenelHataYakalayici {

    @ExceptionHandler(IsKuraliIhlali.class)
    public ProblemDetail isKuraliIhlali(IsKuraliIhlali hata) {
        ProblemDetail detay = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, hata.getMessage());
        detay.setTitle("İş kuralı ihlali");
        detay.setProperty("kural", hata.getKural());
        return detay;
    }
}
