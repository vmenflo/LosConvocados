package backend.service;
import java.util.List;
import org.springframework.stereotype.Service;
import backend.model.Jugador;

@Service
public class JugadorService {

    public List<Jugador> obtenerJugadores(){

        Jugador jugador1 = new Jugador(1, "Víctor");
        Jugador jugador2 = new Jugador(2, "Juan");
        Jugador jugador3 = new Jugador(3, "Daniel");

        List<Jugador> listaJugadores = List.of(jugador1,jugador2,jugador3);
        return listaJugadores;
    }

    public Jugador obtenerJugador(int id){

        List<Jugador> listaJugadores = obtenerJugadores();

        for (Jugador jugador : listaJugadores) {
        if (jugador.getId() == id) {

            return jugador;
        
            }
        }

        return null;
       
    }

}

