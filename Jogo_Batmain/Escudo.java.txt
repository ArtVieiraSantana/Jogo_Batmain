public class Escudo implements Defensavel {
 
    private int reducao;
 
    public Escudo(int reducao) {
        this.reducao = reducao;
    }
 
    public int getReducao() {
        return reducao;
    }
 
    public void setReducao(int reducao) {
        this.reducao = reducao;
    }

    @Override
    public int calcularDefesa(int danoOriginal) {
        int resultado = danoOriginal - reducao;
        return resultado < 0 ? 0 : resultado;
    }
}