package com.fatec.project23;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private ArrayList<Pedido> pedidos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listarTipos();
        listarOpcoes("");
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView){}

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l){
        Spinner spinnerTipo = findViewById(R.id.spinnerTipo);
        String tipoSelecionado = spinnerTipo.getSelectedItem().toString();

        listarOpcoes(tipoSelecionado);
    }

    public void listarOpcoes(String tipo){
        Spinner spinnerOpcoes = findViewById(R.id.spinnerOpcoes);

        ArrayAdapter<String> opcoes = new ArrayAdapter<>(this, android.R.layout.simple_list_item_checked);
        opcoes.add("Selecione...");
        if("Salgados".equals(tipo)){
            opcoes.add("Kibe [6,00]");
            opcoes.add("Coxinha [5,00]");
        }else if("Bebidas".equals(tipo)){
            opcoes.add("Refrigerante [8,00]");
            opcoes.add("Suco [10,00]");
        }else if("Bolos".equals(tipo)){
            opcoes.add("Cenoura [25,00]");
            opcoes.add("Laranja [22,00]");
        }

        spinnerOpcoes.setAdapter(opcoes);
    }

    public void listarTipos(){
        Spinner spinnerTipo = findViewById(R.id.spinnerTipo);

        ArrayAdapter<String> tipos = new ArrayAdapter<>(this, android.R.layout.simple_list_item_checked);
        tipos.add("Selecione um tipo...");
        tipos.add("Salgados");
        tipos.add("Bebidas");
        tipos.add("Bolos");

        spinnerTipo.setAdapter(tipos);
        spinnerTipo.setOnItemSelectedListener(this);
    }

    public void incluir(View view){
        Spinner spinnerTipo = findViewById(R.id.spinnerTipo);
        Spinner spinnerOpcoes = findViewById(R.id.spinnerOpcoes);
        TextView textQuantidade = findViewById(R.id.inputQuantidade);
        Switch swAvista = findViewById(R.id.switchVista);

        String opcaoSelecionada = spinnerOpcoes.getSelectedItem().toString();
        String qtdStr = textQuantidade.getText().toString();

        if(opcaoSelecionada.equals("Selecione...")){
            Toast.makeText(this, "Escolha uma opção válida!", Toast.LENGTH_SHORT).show();
            return;
        }

        if(qtdStr.isEmpty()){
            textQuantidade.setError("Informe a quantidade");
            textQuantidade.requestFocus();
            return;
        }

        int quantidade;
        try {
            quantidade = Integer.parseInt(qtdStr);
            if(quantidade <= 0){
                textQuantidade.setError("Quantidade deve ser maior que 0");
                textQuantidade.requestFocus();
                return;
            }
        } catch (NumberFormatException e){
            textQuantidade.setError("Quantidade inválida");
            textQuantidade.requestFocus();
            return;
        }

        Pedido novoPedido = new Pedido();
        novoPedido.setTipo(spinnerTipo.getSelectedItem().toString());
        novoPedido.setOpcoes(opcaoSelecionada);
        novoPedido.setSobremesas(this.getSobremesas());
        novoPedido.setTipoVenda(this.getTipoVenda());
        novoPedido.setQuantidade(quantidade);
        novoPedido.setAvista(swAvista.isChecked());

        this.pedidos.add(novoPedido);

        this.listarPedidos();
    }

    public void listarPedidos(){
        TextView txtResultado = findViewById(R.id.txtResultado);
        String resultado = "Resultado:\n\n";

        for(Pedido p : this.pedidos){

            double valorOpcao = p.getValorOpcao();
            double somaSobremesas = p.getTotalSobremesas();

            double subtotal = (valorOpcao + somaSobremesas) * p.getQuantidade();

            double desconto = p.getAvista() ? subtotal * 0.1 : 0;
            double entrega = p.getTipoVenda().equals("Delivery") ? 10 : 0;

            double total = (subtotal - desconto) + entrega;

            String nomeOpcao = p.getOpcoes().split(" \\[")[0];

            String listaSobremesas = "";
            if(p.getSobremesas() != null && !p.getSobremesas().isEmpty()){
                for(String s : p.getSobremesas()){
                    listaSobremesas += s.split(" \\[")[0] + ", ";
                }
                listaSobremesas = listaSobremesas.substring(0, listaSobremesas.length() - 2);
            } else {
                listaSobremesas = "Nenhuma";
            }

            resultado += nomeOpcao +
                    " | Qtd: " + p.getQuantidade() +
                    " | Sobremesas: " + listaSobremesas +
                    " | Total: R$ " + String.format("%.2f", total) +
                    "\n";
        }

        txtResultado.setText(resultado);
        Toast.makeText(this, resultado, Toast.LENGTH_SHORT).show();
    }

    public ArrayList<String> getSobremesas(){
        CheckBox pudim = findViewById(R.id.checkPudim);
        CheckBox doceLeite = findViewById(R.id.checkDoceLeite);
        CheckBox mousse = findViewById(R.id.checkMousse);

        ArrayList<String> sobremesas = new ArrayList<>();

        if(pudim.isChecked()) sobremesas.add(pudim.getText().toString());
        if(doceLeite.isChecked()) sobremesas.add(doceLeite.getText().toString());
        if(mousse.isChecked()) sobremesas.add(mousse.getText().toString());

        return sobremesas;
    }

    public String getTipoVenda(){
        RadioButton delivery = findViewById(R.id.radioDelivery);

        if(delivery.isChecked()) return "Delivery";
        else return "Retirada";
    }
}