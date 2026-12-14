package backend.controller;

import backend.model.Jugador;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import backend.service.JugadorService;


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

}