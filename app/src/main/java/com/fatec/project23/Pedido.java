package com.fatec.project23;

import android.widget.Toast;

import java.util.ArrayList;

public class Pedido {

    String tipo;
    String opcoes;
    ArrayList<String> sobremesas;
    String tipoVenda;
    Integer quantidade;
    Boolean avista;

    public Pedido(String tipo, String opcoes, ArrayList<String> sobremesas, String tipoVenda, Integer quantidade, Boolean avista) {
        this.tipo = tipo;
        this.opcoes = opcoes;
        this.sobremesas = sobremesas;
        this.tipoVenda = tipoVenda;
        this.quantidade = quantidade;
        this.avista = avista;
    }

    public Pedido() {
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getOpcoes() {
        return opcoes;
    }

    public void setOpcoes(String opcoes) {
        this.opcoes = opcoes;
    }

    public ArrayList<String> getSobremesas() {
        return sobremesas;
    }

    public void setSobremesas(ArrayList<String> sobremesas) {
        this.sobremesas = sobremesas;
    }

    public String getTipoVenda() {
        return tipoVenda;
    }

    public void setTipoVenda(String tipoVenda) {
        this.tipoVenda = tipoVenda;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Boolean getAvista() {
        return avista;
    }

    public void setAvista(Boolean avista) {
        this.avista = avista;
    }

    public double getValorOpcao(){
        if(opcoes == null || !opcoes.contains("[")) return 0;

        try {
            String valor = this.opcoes.substring(this.opcoes.indexOf("[")+1, this.opcoes.indexOf("]"));
            valor = valor.replace(",", ".");
            return Double.parseDouble(valor);
        } catch (Exception e){
            return 0;
        }
    }

    public double getTotalSobremesas(){
        double total = 0;
        if(sobremesas == null) return 0;

        for(String s : sobremesas){
            if(!s.contains("[")) continue;
            try {
                String valor = s.substring(s.indexOf("[")+1, s.indexOf("]"));
                valor = valor.replace(",", ".");
                total += Double.parseDouble(valor);
            } catch (Exception e){
                return 0;
            }
        }
        return total;
    }
}
