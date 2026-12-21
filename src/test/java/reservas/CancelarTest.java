package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;

public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);

    @Test
    public void cancelarConUnaHoraDeAnticipacionLiberaLaboratorioYCupo() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 2);

        servicio.cancelar(reserva.getId(), "ana", inicio.minusHours(1));

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(2)));
        assertTrue(servicio.reservasDe("ana").isEmpty());
    }

    @Test
    public void cancelarConMenosDeUnaHoraDeAnticipacionSeRechaza() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 2);

        IllegalStateException error = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", inicio.minusMinutes(59)));

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación",
                error.getMessage());
        assertSame(reserva, servicio.buscar(reserva.getId()));
    }

    @Test
    public void cancelarLaReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 2);

        IllegalStateException error = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "luis", inicio.minusHours(2)));

        assertEquals("Solo quien hizo la reserva puede cancelarla", error.getMessage());
        assertSame(reserva, servicio.buscar(reserva.getId()));
    }

    @Test
    public void cancelarUnaReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", inicio.minusHours(2)));

        assertEquals("La reserva no existe", error.getMessage());
    }
}
