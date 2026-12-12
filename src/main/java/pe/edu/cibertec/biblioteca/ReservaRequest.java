package pe.edu.cibertec.biblioteca;

import jakarta.validation.constraints.*;

public record ReservaRequest(@NotNull @Min(1) Integer cantidad) {}
