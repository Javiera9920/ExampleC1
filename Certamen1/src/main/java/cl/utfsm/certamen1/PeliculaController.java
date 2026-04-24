package cl.utfsm.certamen1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/")
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();

    // 1. /verPeliculas usando GET [cite: 24, 40]
    @GetMapping("/verPeliculas")
    public ResponseEntity<List<Pelicula>> verPeliculas() {
        return new ResponseEntity<>(peliculas, HttpStatus.OK);
    }

    // 2. /crearPelicula usando POST [cite: 31, 40]
    @PostMapping("/crearPelicula")
    public ResponseEntity<String> crearPelicula(@RequestBody Pelicula p) {
        if (p.getNombre() == null || p.getNombre().isEmpty()) {
            return new ResponseEntity<>("Error: Datos incompletos", HttpStatus.BAD_REQUEST); // Error 400 [cite: 42]
        }
        peliculas.add(p);
        return new ResponseEntity<>("Película registrada", HttpStatus.CREATED); // Código 201 [cite: 42]
    }

    // 3. /peliculas/:limite usando GET [cite: 34, 40]
    @GetMapping("/peliculas/{limite}")
    public ResponseEntity<List<Pelicula>> filtrar(@PathVariable String limite) {
        List<Pelicula> resultado = peliculas.stream().filter(p -> {
            if (limite.equals("Menor_edad")) return p.getEdadMinima() <= 15; // [cite: 36]
            if (limite.equals("Adolescentes")) return p.getEdadMinima() > 15 && p.getEdadMinima() < 18; // [cite: 37]
            if (limite.equals("Mayor")) return p.getEdadMinima() >= 18; // [cite: 38]
            return false;
        }).collect(Collectors.toList());

        return new ResponseEntity<>(resultado, HttpStatus.OK);
    }
}