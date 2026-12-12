package pe.edu.cibertec.biblioteca;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibroControllerTest {

    @Test
    void listarLibrosController() {

        LibroService service = mock(LibroService.class);

        LibroController controller =
                new LibroController(service);

        when(service.listar())
                .thenReturn(List.of(new Libro()));

        List<Libro> resultado =
                controller.listar();

        assertEquals(1, resultado.size());
    }

    @Test
    void buscarLibroController() {

        LibroService service = mock(LibroService.class);

        LibroController controller =
                new LibroController(service);

        Libro libro = new Libro();

        when(service.buscar(1L))
                .thenReturn(libro);

        assertNotNull(
                controller.buscar(1L));
    }
    @Test
    void actualizarLibroController() {

        LibroService service = mock(LibroService.class);

        LibroController controller =
                new LibroController(service);

        Libro libro = new Libro();

        LibroRequest request =
                new LibroRequest(
                        "Libro",
                        "Autor",
                        "1234567890123",
                        5);

        when(service.actualizar(1L, request))
                .thenReturn(libro);

        assertNotNull(
                controller.actualizar(1L, request));
    }
    @Test
    void eliminarLibroController() {

        LibroService service = mock(LibroService.class);

        LibroController controller =
                new LibroController(service);

        controller.eliminar(1L);

        verify(service, times(1))
                .eliminar(1L);
    }
    @Test
    void reservarLibroController() {

        LibroService service = mock(LibroService.class);

        LibroController controller =
                new LibroController(service);

        Libro libro = new Libro();

        ReservaRequest request =
                new ReservaRequest(2);

        when(service.reservar(1L, 2))
                .thenReturn(libro);

        assertNotNull(
                controller.reservar(1L, request));
    }
    @Test
    void crearReservaRequest() {

        ReservaRequest request =
                new ReservaRequest(3);

        assertEquals(3, request.cantidad());
    }

}