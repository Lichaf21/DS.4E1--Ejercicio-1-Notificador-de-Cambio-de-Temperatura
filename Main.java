import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface Observador {
    void actualizar(double temperatura);
}

// 2. Interfaz del Sujeto
interface Sujeto {
    void registrarObservador(Observador o);
    void desvincularObservador(Observador o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class EstacionMeteorologica implements Sujeto {
    private List<Observador> observadores;
    private double temperatura;

    public EstacionMeteorologica() {
        this.observadores = new ArrayList<>();
    }

    @Override
    public void registrarObservador(Observador o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Dispositivo suscrito con exito.");
    }

    @Override
    public void desvincularObservador(Observador o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Dispositivo desvinculado con exito.");
    }

    @Override
    public void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar(temperatura);
        }
    }

    public void setTemperatura(double nuevaTemperatura) {
        System.out.println("\n[ESTACION METEOROLOGICA] Cambio de temperatura detectado: " + nuevaTemperatura + " C");
        this.temperatura = nuevaTemperatura;
        notificarObservadores();
    }
}

// 4. Observadores Concretos
class PantallaEdificio implements Observador {
    private String nombrePantalla;

    public PantallaEdificio(String nombrePantalla) {
        this.nombrePantalla = nombrePantalla;
    }

    @Override
    public void actualizar(double temperatura) {
        System.out.println("[" + nombrePantalla + "] Actualizacion recibida. Temperatura en pantalla: " + temperatura + " C");
    }
}

class PantallaOficina implements Observador {
    private String departamento;

    public PantallaOficina(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public void actualizar(double temperatura) {
        System.out.println("[PANTALLA OFICINA - " + departamento + "] Nueva lectura ambiental: " + temperatura + " C");
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   ESTACION METEOROLOGICA - PATRON OBSERVER   ");
        System.out.println("==================================================\n");

        // Instanciacion del sujeto central
        EstacionMeteorologica estacion = new EstacionMeteorologica();

        // Instanciacion de observadores
        Observador pantallaPrincipal = new PantallaEdificio("Pantalla Hall Principal");
        Observador pantallaEntrada = new PantallaEdificio("Pantalla Acceso Norte");
        Observador pantallaRRHH = new PantallaOficina("Recursos Humanos");

        // Registro de observadores
        System.out.println("--- Suscribiendo dispositivos ---");
        estacion.registrarObservador(pantallaPrincipal);
        estacion.registrarObservador(pantallaEntrada);
        estacion.registrarObservador(pantallaRRHH);

        // Notificacion 1: Cambio de temperatura
        estacion.setTemperatura(22.5);

        // Notificacion 2: Otro cambio de temperatura
        estacion.setTemperatura(25.0);

        // Desvinculacion de un observador y prueba
        System.out.println("\n--- Desvinculando Pantalla Acceso Norte ---");
        estacion.desvincularObservador(pantallaEntrada);

        // Notificacion 3: Solo notifica a los observadores activos
        estacion.setTemperatura(21.8);
    }
}