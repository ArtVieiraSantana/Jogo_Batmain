public class Coringadas extends Inimigo {

    public Coringadas() {
        super("Coringadas", 500, 150, new Esquiva(15));
    }

    public Coringadas(String nome, int vida, int ataque, Defensavel defesa) {
        super(nome, vida, ataque, defesa);
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Coringadas: Vamos colocar um sorriso nesses cididãos de Gottem city? HAHAHAHAHAHA");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Coringadas: Essa eu perdi HAHAHA mas na proxima você não escapa...");
    }
}