package backend.controller;

import backend.dto.CrearJugadorRequest;
import backend.model.Jugador;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import backend.service.JugadorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;


@RestController
public class JugadorController{


    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
    this.jugadorService = jugadorService;
    }

    @GetMapping("/api/jugadores")
    public List<Jugador> obtenerJugadores(){
        return jugadorService.obtenerJugadores();
    }

    @GetMapping("/api/jugadores/{id}")
    public ResponseEntity<Jugador> obtenerJugador(@PathVariable("id") int id) {

        Jugador jugador = jugadorService.obtenerJugador(id);
        if(jugador!=null){
            return ResponseEntity.ok(jugador);
        }else{
            return ResponseEntity.notFound().build();
        }
        
       
    }

    // POST agregar jugador
    @PostMapping("/api/jugadores")
    public ResponseEntity<Jugador> agregarJugador(@RequestBody CrearJugadorRequest request) {
        String nombre = request.nombre();
        if(nombre == null || nombre.isBlank()){
            return ResponseEntity.badRequest().build();
        }
        Jugador jugador = jugadorService.agregarJugador(nombre);
        return ResponseEntity.status(HttpStatus.CREATED).body(jugador);
    }

}