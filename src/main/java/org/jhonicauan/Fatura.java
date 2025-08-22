package org.jhonicauan;

public class Fatura {
    private  String numero;
    private String descricao;
    private Integer quantidade;
    private Double precoPorItem;

    public Fatura(String numero, String descricao, Double precoPorItem, Integer quantidade) {
        this.numero = numero;
        this.descricao = descricao;
        this.precoPorItem = precoPorItem;
        this.quantidade = quantidade;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPrecoPorItem() {
        return precoPorItem;
    }

    public void setPrecoPorItem(Double precoPorItem) {
        this.precoPorItem = precoPorItem;
    }

    public Double getTotalFatura(){
        if (this.precoPorItem < 0d) this.precoPorItem = 0d;
        if (this.quantidade < 0 ) this.quantidade = 0;
        return this.precoPorItem * this.quantidade;
    }
}

