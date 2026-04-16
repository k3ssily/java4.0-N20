public class Moto extends Veiculo {

    int cilindrada;

    @Override
    public void ligar(){
        System.out.println("Moto ligada");
    }
}

public class Main {
    public static void main(String[] args) {

        Moto m = new Moto();
        m.marca = "Honda";
        m.cilindrada = 160;

        m.ligar();
    }
}