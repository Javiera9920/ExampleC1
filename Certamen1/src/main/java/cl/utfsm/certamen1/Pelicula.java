package cl.utfsm.certamen1;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pelicula {
    private String nombre;            // Nombre [cite: 26]
    private String nombreAbreviado;   // Nombre Abreviado [cite: 27]
    private int edadMinima;           // Edad minima [cite: 28]
    private String genero;            // Genero [cite: 29]
}