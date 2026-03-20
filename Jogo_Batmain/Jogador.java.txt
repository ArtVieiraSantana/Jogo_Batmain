import java.util.Scanner;
import java.util.Random;

public class Jogador extends Criatura implements Atacavel {

    private int ataquePerto = 100;
    private int ataqueLonge = 200;

    public Jogador(String nome) {
        super(nome, 1000);
    }

    public int getAtaquePerto() {
        return ataquePerto;
    }

    public int getAtaqueLonge() {
        return ataqueLonge;
    }

    @Override
    public int calcularAtaque() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha sua arma:");
        System.out.println("1) Faca    - Dano = " + ataquePerto);
        System.out.println("2) Pistola - Dano = " + ataqueLonge + " (chance 50%)");

        int escolha = sc.nextInt();
        while (escolha < 1 || escolha > 2) {
            System.out.println("Número inválido, digite novamente:");
            escolha = sc.nextInt();
        }

        if (escolha == 1) {
            return ataquePerto;
        } else {
            Random rd = new Random();
            int sorteio = rd.nextInt(100);
            if (sorteio >= 40) {
                return ataqueLonge;
            } else {
                System.out.println("Ataque falhou!");
                return 0;
            }
        }
    }

 
    @Override
    public void fazAtaque(Criatura alvo) {
        int dano = calcularAtaque();
        if (dano > 0) {
            alvo.tomaDano(dano);
        }
    }

    @Override
    public void fraseApresentacao() {
            System.out.println("Batmain: EU SOU O BATMAIN!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Batmain: Dessa vez eu não consegui, desculpa Gottem city...");
    }
}