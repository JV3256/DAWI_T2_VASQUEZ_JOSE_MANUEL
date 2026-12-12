package pe.edu.cibertec.biblioteca;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibroService {
    private final LibroRepository repo;
    public LibroService(LibroRepository repo) { this.repo = repo; }
    @Transactional(readOnly = true)
    public List<Libro> listar() { return repo.findAll(); }
    @Transactional(readOnly = true)
    public Libro buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Libro no encontrado")); }
    @Transactional
    public Libro crear(LibroRequest r) {
        if (repo.existsByIsbn(r.isbn())) throw new ApiException(HttpStatus.CONFLICT, "ISBN ya registrado");
        Libro libro = new Libro(); copiar(r, libro); return repo.saveAndFlush(libro);
    }
    @Transactional
    public Libro actualizar(Long id, LibroRequest r) {
        Libro libro = buscar(id);
        if (repo.existsByIsbnAndIdNot(r.isbn(), id)) throw new ApiException(HttpStatus.CONFLICT, "ISBN registrado en otro libro");
        copiar(r, libro); return repo.saveAndFlush(libro);
    }
    @Transactional
    public void eliminar(Long id) { Libro libro = buscar(id); repo.delete(libro); }
    @Transactional
    public Libro reservar(Long id, int cantidad) {
        Libro libro = repo.findByIdForUpdate(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Libro no encontrado"));
        if (libro.getStock() == 0) throw new ApiException(HttpStatus.CONFLICT, "Libro sin stock disponible");
        if (cantidad > libro.getStock()) throw new ApiException(HttpStatus.UNPROCESSABLE_ENTITY, "Cantidad superior al stock disponible");
        libro.setStock(libro.getStock() - cantidad); return repo.saveAndFlush(libro);
    }
    private void copiar(LibroRequest r, Libro libro) {
        libro.setTitulo(r.titulo().trim()); libro.setAutor(r.autor().trim()); libro.setIsbn(r.isbn()); libro.setStock(r.stock());
    }
}
