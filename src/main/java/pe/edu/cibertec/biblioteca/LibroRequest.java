package pe.edu.cibertec.biblioteca;

import jakarta.validation.constraints.*;

public record LibroRequest(
    @NotBlank @Size(max = 150) String titulo,
    @NotBlank @Size(max = 100) String autor,
    @NotBlank @Pattern(regexp = "[0-9]{13}", message = "debe tener exactamente 13 digitos") String isbn,
    @NotNull @Min(0) Integer stock
) {}
