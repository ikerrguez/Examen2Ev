public class Gato extends Animal {
    private boolean esAnimal;

    public Gato(String nombre, int edad, String chip, boolean esAnimal) {
        super(nombre, edad, chip);
        this.esAnimal = esAnimal;
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau Miau");
    }

    @Override
    public String toString() {
        return "Gato{" +
                "esAnimal=" + esAnimal +
                '}';
    }
}
