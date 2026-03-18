import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Refugio refugio1 = new Refugio();

        Animal perro = new Animal("Firulais",12,"Chip1");
        Animal gato = new Animal("Oreo",3,"Chip2");
        Animal perra = new Animal("Bimba",4,"Chip3");
        Animal gata = new Animal("Lola",5,"Chip4");

        System.out.println(perra);

        System.out.println("Cuantos años tiene tu animal?");
        Scanner sc = new Scanner(System.in);
        int anhos= sc.nextInt();
        System.out.println("La edad de tu animal es de " +Animal.calcularEdadHumana(anhos) + " años humanos");

    }
}
