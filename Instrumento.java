public class Instrumento {
    public void sonido() {
        System.out.println("Sonido");
    }
}

public class Tocar extends Instrumento {
    public void correr() {
        System.out.println("El Instrumento es tocado.");
    }
}

public class MainError {
    public static void main(String[] args) {
        Instrumento a = new Tocar();
        a.Generarsonido(); // ❌ Error: no existe en Instrumento
    }
}
