
public abstract class Inimigo extends Criatura implements Atacavel {

    private int ataque;
    private Defensavel defesa;

    public Inimigo(String nome, int vida, int ataque, Defensavel defesa) {
        super(nome, vida);
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    @Override
    public int calcularAtaque() {
        return this.ataque;
    }

    @Override
    public void fazAtaque(Criatura alvo) {
        int dano = calcularAtaque();
        alvo.tomaDano(dano);
    }

    @Override
    public void tomaDano(int dano) {
        int danoFinal = defesa.calcularDefesa(dano);
        super.tomaDano(danoFinal);
    }
}