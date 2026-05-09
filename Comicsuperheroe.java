// CLASE PADRE
class Personaje {

    String nombre;
    int fuerza;
    int velocidad;
    int vidaHp;
    boolean defendiendo;

    // Constructor
    public Personaje(String nombre, int fuerza, int velocidad, int vidaHp) {

        this.nombre = nombre;
        this.fuerza = fuerza;
        this.velocidad = velocidad;
        this.vidaHp = vidaHp;
        defendiendo = false;
    }

    // Método atacar
    public void atacar(Personaje enemigo) {

        int daño = fuerza;

        // Si el enemigo está defendiendo recibe menos daño
        if (enemigo.defendiendo == true) {
            daño = daño / 2;
        }

        enemigo.vidaHp = enemigo.vidaHp - daño;

        System.out.println(nombre + " atacó a " + enemigo.nombre);
        System.out.println("Daño causado: " + daño);
    }

    // Método defender
    public void defender() {

        defendiendo = true;

        System.out.println(nombre + " se está defendiendo");
    }

    // Recuperar vida
    public void recuperarse(int vida) {

        vidaHp = vidaHp + vida;

        System.out.println(nombre + " recuperó " + vida + " de vida");
    }

    // Mostrar estadísticas
    public void mostrarStats() {

        System.out.println("\n----- ESTADISTICAS -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Fuerza: " + fuerza);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Vida: " + vidaHp);
        System.out.println("------------------------");
    }
}


// CLASE HEROE
class SuperHeroe extends Personaje {

    // Constructor
    public SuperHeroe(String nombre, int fuerza, int velocidad, int vidaHp) {

        super(nombre, fuerza, velocidad, vidaHp);
    }

    // Ataque con poder extra
    public void atacar(Personaje enemigo, int poderExtra) {

        int daño = fuerza + poderExtra;

        if (enemigo.defendiendo == true) {
            daño = daño / 2;
        }

        enemigo.vidaHp = enemigo.vidaHp - daño;

        System.out.println(nombre + " hizo un ataque especial");
        System.out.println("Daño causado: " + daño);
    }

    // Ataque especial
    public void ataqueEspecial(Personaje enemigo) {

        int daño = fuerza * 2;

        enemigo.vidaHp = enemigo.vidaHp - daño;

        System.out.println(nombre + " lanzó rayos de Zeus");
        System.out.println("Daño especial: " + daño);
    }
}


// CLASE VILLANO
class Villano extends Personaje {

    // Constructor
    public Villano(String nombre, int fuerza, int velocidad, int vidaHp) {

        super(nombre, fuerza, velocidad, vidaHp);
    }

    // Método hacer trampa
    public void hacerTrampa(Personaje enemigo) {

        int daño = fuerza * 2;

        enemigo.vidaHp = enemigo.vidaHp - daño;

        System.out.println(nombre + " hizo trampa");
        System.out.println("Daño causado: " + daño);
    }
}

//batallaZeus.java
// CLASE PRINCIPAL
public class Comicsuperheroe {

    public static void main(String[] args) {

        // Crear héroe
        SuperHeroe zeus = new SuperHeroe("Zeus", 50, 40, 300);

        // Crear villano
        Villano cronos = new Villano("Cronos", 45, 30, 350);

        // Mostrar estadísticas iniciales
        zeus.mostrarStats();
        cronos.mostrarStats();

        // Pelea
        zeus.atacar(cronos);

        cronos.defender();

        zeus.atacar(cronos, 20);

        zeus.ataqueEspecial(cronos);

        cronos.hacerTrampa(zeus);

        zeus.recuperarse(30);

        // Mostrar estadísticas finales
        zeus.mostrarStats();
        cronos.mostrarStats();
    }
}