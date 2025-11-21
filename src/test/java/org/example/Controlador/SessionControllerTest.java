package org.example.Controlador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionControllerTest {

    @Test
    void inicioSesion_usuarioNoRegistrado_esRechazado() {
        SessionController sc = new SessionController();
        boolean login = sc.iniciarSesion("fantasma", "1234");

        assertFalse(login);
        assertFalse(sc.hayUsuario());
    }

    @Test
    void inicioSesion_conUsernameNulo_esRechazado() {
        SessionController sc = new SessionController();
        sc.registrarUsuario("juan", "1234", "Juan");

        boolean login = sc.iniciarSesion(null, "1234");

        assertFalse(login);
        assertFalse(sc.hayUsuario());
    }

    @Test
    void registrarUsuarioDuplicado_lanzaIllegalStateException() {
        SessionController sc = new SessionController();
        sc.registrarUsuario("juan", "1", "Juan");

        var ex = assertThrows(IllegalStateException.class,
                () -> sc.registrarUsuario("juan", "2", "Otro"));

        assertEquals("El usuario ya existe", ex.getMessage());
    }

    @Test
    void cerrarSesion_liberaUsuarioActual() {
        SessionController sc = new SessionController();

        sc.registrarUsuario("x", "1", "X");
        sc.iniciarSesion("x", "1");

        sc.cerrarSesion();

        assertFalse(sc.hayUsuario());
        assertNull(sc.getUsuarioActual());
    }
}
