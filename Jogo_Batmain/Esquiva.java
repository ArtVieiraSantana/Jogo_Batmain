import java.util.Random;

public class Esquiva implements Defensavel {
 
    private int chance;
 
    public Esquiva(int chance) {
        if (chance < 0)   chance = 0;
        if (chance > 100) chance = 100;
        this.chance = chance;
    }
 
    public int getChance() {
        return chance;
    }
 
    public void setChance(int chance) {
        if (chance < 0)   chance = 0;
        if (chance > 100) chance = 100;
        this.chance = chance;
    }

    @Override
    public int calcularDefesa(int danoOriginal) {
        Random rd = new Random();
        int sorteio = rd.nextInt(100);
        if (sorteio < chance) {
            System.out.println("Esquivou do ataque!");
            return 0;
        }
        return danoOriginal;
    }
}