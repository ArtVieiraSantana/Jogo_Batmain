
public abstract class Arma {

    private String nome;
    private int dano;
    private int chance;

    public Arma(String nome, int dano, int chance) {
        this.nome = nome;
        this.dano = dano;
        if (chance < 0)   chance = 0;
        if (chance > 100) chance = 100;
        this.chance = chance;
    }

    public String getNome() {
        return nome;
    }

    public int getDano() {
        return dano;
    }

    public int getChance() {
        return chance;
    }

    public void descricao() {
        System.out.println(this.nome + " - Dano: " + this.dano + " - Chance: " + this.chance + "%");
    }

    public void acao(Criatura c) {
        descricao();
        c.tomaDano(this.dano);
    }
}