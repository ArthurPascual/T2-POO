package app;

import dados.*;
import catalogos.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ACMESpiele {
    private BancoClientes bancoClientes;
    private BancoJogos bancoJogos;
    private BancoContratos bancoContratos;

    private Queue<Contrato> filaContratosTemporaria;

    public ACMESpiele() {
        this.bancoClientes = new BancoClientes();
        this.bancoJogos = new BancoJogos();
        this.bancoContratos = new BancoContratos();
        this.filaContratosTemporaria = new LinkedList<>();
    }

    public void inicializar(){
        try{
            carregarArquivosIniciais();
            System.out.println("Carga de dados iniciais executada com sucesso!");
        }catch(Exception e){
            System.out.println("Erro crítico ao carregar dados iniciais: ");
        }
    }

    public void carregarArquivosIniciais(){
        //implemenatar a leitura dos arquvivos


        while (!filaContratosTemporaria.isEmpty()) {
            Contrato contratoValido = filaContratosTemporaria.poll();
            bancoContratos.cadastrarContrato(contratoValido);
        }
    }


    public BancoClientes getBancoClientes() {
        return this.bancoClientes;
    }

    public BancoJogos getBancoJogos() {
        return this.bancoJogos;
    }

    public BancoContratos getBancoContratos() {
        return this.bancoContratos;
    }



}
