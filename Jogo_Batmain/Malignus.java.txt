public class Malignus extends Inimigo {

    public Malignus() {
        super("Malignus", 1000, 50, new Escudo(10));
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Eu vou te mataaaar...");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Nãããããããoooooooo!!!");
    }
}
 