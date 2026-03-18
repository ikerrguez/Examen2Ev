import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class Refugio {
    protected ArrayList<Objects> Animal;
    protected int CAPACIDAD_MAXIMA=5;

    public Refugio(ArrayList<Objects> animal, int CAPACIDAD_MAXIMA) {
        Animal = animal;
        this.CAPACIDAD_MAXIMA = CAPACIDAD_MAXIMA;
    }

    public Refugio() {

    }

    public void admitirAnimal(Animal a){
        if (Animal.size()<CAPACIDAD_MAXIMA){
            //añadir el animal
            System.out.println("Animal añadido");
        }else{
            System.out.println("Capacidad agotada");
        }
    }

    public void mostrarAnimales(){
        for (Objects a : Animal){
            //imprimir las propiedades de cada animal
             System.out.println();
        }
    }

    public void hacerConcierto(){
        for (Objects a : Animal){
            //ejecutar el propio metodo de cada animal
            System.out.println();
        }
    }

    public void buscarPorEspecie(Animal animalReferencia){

    }


}

