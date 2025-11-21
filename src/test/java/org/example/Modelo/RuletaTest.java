package org.example.Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RuletaTest {

    @Test
    void constructor_rechazaSaldoInicialNegativo() {
        var ex = assertThrows(IllegalArgumentException.class,
                () -> new Ruleta(new RepositorioEnMemoria(), -5));

        assertEquals("Saldo inicial inválido", ex.getMessage());
    }

    @Test
    void depositarValido_incrementaSaldo() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 100);
        r.depositar(50);
        assertEquals(150, r.getSaldo());
    }

    @Test
    void depositarMontoNegativo_lanzaExcepcion() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 100);

        assertThrows(IllegalArgumentException.class,
                () -> r.depositar(-10));
    }

    @Test
    void depositarCero_lanzaExcepcion() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 100);

        assertThrows(IllegalArgumentException.class,
                () -> r.depositar(0));
    }

    @Test
    void jugar_conApuestaNull_lanzaExcepcion() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 100);

        var ex = assertThrows(IllegalArgumentException.class,
                () -> r.jugar(null));

        assertEquals("Apuesta requerida", ex.getMessage());
    }

    @Test
    void jugar_conMontoMayorAlSaldo_lanzaExcepcion() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 20);
        ApuestaPar apuesta = new ApuestaPar(50);

        var ex = assertThrows(IllegalArgumentException.class,
                () -> r.jugar(apuesta));

        assertEquals("Saldo insuficiente", ex.getMessage());
    }

    @Test
    void jugar_conMontoExacto_funciona() {
        Ruleta r = new Ruleta(new RepositorioEnMemoria(), 50);
        Resultado res = r.jugar(new ApuestaPar(50));
        assertNotNull(res);
    }
}
