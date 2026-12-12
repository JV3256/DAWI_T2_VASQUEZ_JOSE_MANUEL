    package pe.edu.cibertec.biblioteca;

    import java.util.Optional;
    import org.springframework.data.jpa.repository.*;
    import org.springframework.data.repository.query.Param;
    import jakarta.persistence.LockModeType;

    public interface LibroRepository extends JpaRepository<Libro, Long> {
        boolean existsByIsbn(String isbn);
        boolean existsByIsbnAndIdNot(String isbn, Long id);
        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("select l from Libro l where l.id = :id")
        Optional<Libro> findByIdForUpdate(@Param("id") Long id);
    }
