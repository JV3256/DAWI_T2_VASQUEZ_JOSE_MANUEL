package pe.edu.cibertec.biblioteca;

import java.net.URI;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    private final LibroService service;
    public LibroController(LibroService service) { this.service = service; }
    @GetMapping public List<Libro> listar() { return service.listar(); }
    @GetMapping("/{id}") public Libro buscar(@PathVariable Long id) { return service.buscar(id); }
    @PostMapping public ResponseEntity<Libro> crear(@Valid @RequestBody LibroRequest request) {
        Libro libro = service.crear(request);
        return ResponseEntity.created(URI.create("/api/libros/" + libro.getId())).body(libro);
    }
    @PutMapping("/{id}") public Libro actualizar(@PathVariable Long id, @Valid @RequestBody LibroRequest request) { return service.actualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
    @PostMapping("/{id}/reservas") public Libro reservar(@PathVariable Long id, @Valid @RequestBody ReservaRequest request) { return service.reservar(id, request.cantidad()); }
}
