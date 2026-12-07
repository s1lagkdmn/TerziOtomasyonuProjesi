package com.perdeci.ortak.hata;

/**
 * Bir iş kuralı çiğnendiğinde fırlatılır. kural alanı "Perdeci İş Kuralları (v1)"
 * belgesindeki kural numarasıdır (ör. "K9").
 */
public class IsKuraliIhlali extends RuntimeException {

    private final String kural;

    public IsKuraliIhlali(String kural, String mesaj) {
        super(mesaj);
        this.kural = kural;
    }

    public String getKural() {
        return kural;
    }
}
