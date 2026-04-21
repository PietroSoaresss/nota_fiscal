package models;

import java.util.ArrayList;
import java.util.List;

public class NotaFiscal {

    private int numeroNota;
    private String dataEmissao;
    private Cliente cliente;
    private List<Produto> produtos = new ArrayList<>();
    private List<Servico> servicos = new ArrayList<>();

    public void addProduto(Produto produto){
        produtos.add(produto);
    }

    public void addServicos(Servico servico){
        servicos.add(servico);
    }

    public double calcularTotal(){

        double total =0;

     for (Produto p:produtos){
         total += p.calcularTotalItem(p.getValorUnitario(),p.getQuantidade());
     }

        for (Servico s:servicos){
            total += s.calcularTotalItem(s.getValorUnitario(),s.getQuantidade());
        }

        return total;
    }

    public int getNumeroNota() {
        return numeroNota;
    }

    public void setNumeroNota(int numeroNota) {
        this.numeroNota = numeroNota;
    }

    public String getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(String dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public List<Servico> getServicos() {
        return servicos;
    }

    public void setServicos(List<Servico> servicos) {
        this.servicos = servicos;
    }

    public NotaFiscal(int numeroNota, Cliente cliente, String dataEmissao) {
        this.numeroNota = numeroNota;
        this.cliente = cliente;
        this.dataEmissao = dataEmissao;
    }
}
