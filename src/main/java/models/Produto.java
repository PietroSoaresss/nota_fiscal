package models;

public class Produto extends ItemNotaFiscal{

    private String codigoBarras;

    public Produto(String descricao, double valorUnitario, int quantidade, String codigoBarras) {
        super(descricao, valorUnitario, quantidade);
        this.codigoBarras = codigoBarras;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

}
