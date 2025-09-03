public class Cinema {
    private String filme = "Aventura Épica";
    private double preco = 30;
    private int quant_ingresso = 10;

    public String getFilme(){
        return filme;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuant_ingresso() {
        return quant_ingresso;
    }

    public void comprar_ingresso(){
        if (quant_ingresso > 0){
            quant_ingresso = quant_ingresso - 1;
        }
        else{
            System.out.println("Não há mais ingressos disponíveis");
        }
    }

    @Override
    public String toString() {
        return "Filme: " + getFilme() + ", Preço: R$" + getPreco() + ", Disponíveis: " + getQuant_ingresso();
    }
    
}
