package backend.service;
import java.util.List;
import org.springframework.stereotype.Service;
import backend.model.Jugador;
import java.util.ArrayList;

@Service
public class JugadorService {

    private final List<Jugador> jugadores = new ArrayList<>();
    private int siguienteId = 4;

    // Inicializar jugadores
    public JugadorService(){
        jugadores.add(new Jugador(1, "Daniel"));
        jugadores.add(new Jugador(2, "Juan"));
        jugadores.add(new Jugador(3, "Víctor"));
    }

    // Devolver lista jugadores
    public List<Jugador> obtenerJugadores(){
        return jugadores;
    }

    // Devolver un jugador por ID
    public Jugador obtenerJugador(int id){
        for (Jugador jugador : jugadores) {
        if (jugador.getId() == id) {return jugador;}
        }
        return null;
    }

    // Añadir Jugador
    public Jugador agregarJugador(String nombre){
        Jugador nuevoJugador = new Jugador(siguienteId, nombre);
        siguienteId ++;
        jugadores.add(nuevoJugador);
        return nuevoJugador;
    }

}

