/* Sistema de Creación de Estadios Deportivos según País
Cada país tiene estilos distintos de:
Canchas,Iluminación,Pantallas,Asientos
Ej:
Estadio USA: Pantallas gigantes, asientos VIP
Estadio Brasil: Graderías abiertas, iluminación cálida
Estadio Japón: Tecnología inteligente, techo movil

La fábrica crea componentes del estadio según el país */

// PRODUCTOS
interface Field {
    void createField();
}

interface Lighting {
    void createLighting();
}

interface Seats {
    void createSeats();
}

interface Screen {
    void createScreen();
}

//USA

class USAField implements Field {
    public void createField() {
        System.out.println("Cancha estilo USA instalada.");
    }
}

class USALighting implements Lighting {
    public void createLighting() {
        System.out.println("Iluminación LED de alta potencia instalada.");
    }
}

class USASeats implements Seats {
    public void createSeats() {
        System.out.println("Asientos VIP instalados.");
    }
}

class USAScreen implements Screen {
    public void createScreen() {
        System.out.println("Pantalla gigante 4K instalada.");
    }
}

//BRAZIL

class BrazilField implements Field {
    public void createField() {
        System.out.println("Cancha abierta estilo Brasil instalada.");
    }
}

class BrazilLighting implements Lighting {
    public void createLighting() {
        System.out.println("Iluminación cálida instalada.");
    }
}

class BrazilSeats implements Seats {
    public void createSeats() {
        System.out.println("Graderías tradicionales instaladas.");
    }
}

class BrazilScreen implements Screen {
    public void createScreen() {
        System.out.println("Pantalla estándar instalada.");
    }
}

// JAPAN

class JapanField implements Field {
    public void createField() {
        System.out.println("Cancha tecnológica instalada.");
    }
}

class JapanLighting implements Lighting {
    public void createLighting() {
        System.out.println("Iluminación inteligente instalada.");
    }
}

class JapanSeats implements Seats {
    public void createSeats() {
        System.out.println("Asientos confortables instalados.");
    }
}

class JapanScreen implements Screen {
    public void createScreen() {
        System.out.println("Pantalla inteligente instalada.");
    }
}

// INTERFACE

interface StadiumFactory {
    Field createField();
    Lighting createLighting();
    Seats createSeats();
    Screen createScreen();
}

// FABRICA

class USAFactory implements StadiumFactory {
    public Field createField() { return new USAField(); }
    public Lighting createLighting() { return new USALighting(); }
    public Seats createSeats() { return new USASeats(); }
    public Screen createScreen() { return new USAScreen(); }
}

class BrazilFactory implements StadiumFactory {
    public Field createField() { return new BrazilField(); }
    public Lighting createLighting() { return new BrazilLighting(); }
    public Seats createSeats() { return new BrazilSeats(); }
    public Screen createScreen() { return new BrazilScreen(); }
}

class JapanFactory implements StadiumFactory {
    public Field createField() { return new JapanField(); }
    public Lighting createLighting() { return new JapanLighting(); }
    public Seats createSeats() { return new JapanSeats(); }
    public Screen createScreen() { return new JapanScreen(); }
}

// CLIENTE

class StadiumBuilder {

    private Field field;
    private Lighting lighting;
    private Seats seats;
    private Screen screen;

    public StadiumBuilder(StadiumFactory factory) {
        field = factory.createField();
        lighting = factory.createLighting();
        seats = factory.createSeats();
        screen = factory.createScreen();
    }

    public void buildStadium() {
        System.out.println("Construyendo estadio...");
        field.createField();
        lighting.createLighting();
        seats.createSeats();
        screen.createScreen();
        System.out.println("Estadio construido exitosamente.\n");
    }
}

//MAIN

public class Taller_Abstract_Factory {
    public static void main (String[] args) {

        System.out.println("Estadio USA");
        StadiumBuilder usa = new StadiumBuilder(new USAFactory());
        usa.buildStadium();

        System.out.println("Estadio Brasil");
        StadiumBuilder brazil = new StadiumBuilder(new BrazilFactory());
        brazil.buildStadium();

        System.out.println("Estadio Japón");
        StadiumBuilder japan = new StadiumBuilder(new JapanFactory());
        japan.buildStadium();
    }
}