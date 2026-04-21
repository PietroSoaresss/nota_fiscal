package models;

public class Servico extends ItemNotaFiscal{

    private int tempoHoras;

    public Servico(String descricao, double valorUnitario, int tempoHoras) {
        super(descricao, valorUnitario, tempoHoras);
        this.tempoHoras = tempoHoras;
    }

    public double calcularTotal(){
        return getValorUnitario()*tempoHoras;
    }

    public int getTempoHoras() {
        return tempoHoras;
    }

    public void setTempoHoras(int tempoHoras) {
        this.tempoHoras = tempoHoras;
    }
}
