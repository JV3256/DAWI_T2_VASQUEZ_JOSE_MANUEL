package pe.edu.cibertec.biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LibroServiceTest {

    @Mock
    private LibroRepository repo;

    private LibroService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new LibroService(repo);
    }

    @Test
    void listarLibros() {

        Libro libro = new Libro();
        libro.setTitulo("Clean Code");

        when(repo.findAll())
                .thenReturn(List.of(libro));

        List<Libro> resultado = service.listar();

        assertEquals(1, resultado.size());
    }

    @Test
    void buscarLibroPorId() {

        Libro libro = new Libro();
        libro.setTitulo("Java");

        when(repo.findById(1L))
                .thenReturn(Optional.of(libro));

        Libro resultado = service.buscar(1L);

        assertEquals("Java", resultado.getTitulo());
    }

    @Test
    void crearLibro() {

        LibroRequest request =
                new LibroRequest(
                        "Spring Boot",
                        "Autor",
                        "1234567890123",
                        10);

        when(repo.existsByIsbn(request.isbn()))
                .thenReturn(false);

        Libro libroMock = new Libro();
        libroMock.setTitulo("Spring Boot");

        when(repo.saveAndFlush(any(Libro.class)))
                .thenReturn(libroMock);

        Libro libro = service.crear(request);

        assertEquals("Spring Boot", libro.getTitulo());
    }

    @Test
    void eliminarLibro() {

        Libro libro = new Libro();

        when(repo.findById(1L))
                .thenReturn(Optional.of(libro));

        service.eliminar(1L);

        verify(repo, times(1))
                .delete(libro);
    }

    @Test
    void actualizarLibro() {

        Libro libro = new Libro();

        LibroRequest request =
                new LibroRequest(
                        "Nuevo Libro",
                        "Autor",
                        "1234567890123",
                        5);

        when(repo.findById(1L))
                .thenReturn(Optional.of(libro));

        when(repo.existsByIsbnAndIdNot(
                request.isbn(),
                1L))
                .thenReturn(false);

        Libro libroActualizado = new Libro();
        libroActualizado.setTitulo("Nuevo Libro");

        when(repo.saveAndFlush(any(Libro.class)))
                .thenReturn(libroActualizado);

        Libro resultado =
                service.actualizar(1L, request);

        assertEquals(
                "Nuevo Libro",
                resultado.getTitulo());
    }
    @Test
    void reservarLibro() {

        Libro libro = new Libro();
        libro.setStock(10);

        when(repo.findByIdForUpdate(1L))
                .thenReturn(Optional.of(libro));

        Libro libroReservado = new Libro();
        libroReservado.setStock(7);

        when(repo.saveAndFlush(any(Libro.class)))
                .thenReturn(libroReservado);

        Libro resultado =
                service.reservar(1L, 3);

        assertEquals(7, resultado.getStock());
    }
    @Test
    void buscarLibroNoExiste() {

        when(repo.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ApiException.class,
                () -> service.buscar(99L));
    }

}
