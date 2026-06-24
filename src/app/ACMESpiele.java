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
        carregarArquivosIniciais();
    }

    public void carregarArquivosIniciais(){
        //implemenatar a leitura dos arquvivos


        while (!filaContratosTemporaria.isEmpty()) {
            Contrato contratoValido = filaContratosTemporaria.poll();
            bancoContratos.cadastrarContrato(contratoValido);
        }
    }
}
