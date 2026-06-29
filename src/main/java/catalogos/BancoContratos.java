package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.Contrato;

public class BancoContratos {
    private List<Contrato> contratos;

    public BancoContratos() {
        this.contratos = new ArrayList<>();
    }

    public boolean cadastrarContrato(Contrato contrato) {
        if (contrato == null) {
            return false;
        }

        // verificar se o ID do contrato já existe na lista
        boolean contratoJaExiste = getContrato(contrato.getId()) != null;
        if (contratoJaExiste) {
            return false;
        }

        if (contrato.getJogo().estaContratado()) {
            return false;
        }

        this.contratos.add(contrato);

        // comparar contratos pelo id, ordem DECRESCENTE
        this.contratos.sort((c1, c2) -> Integer.compare(c2.getId(), c1.getId()));

        return true;
    }

    // remove contrato pelo id
    public boolean removerContrato(int id) {
        for (Contrato c : contratos) {
            if (c.getId() == id) {
                contratos.remove(c);
                return true;
            }
        }
        return false;
    }

    // pesquisar contrato pelo id
    public Contrato getContrato(int id) {
        for (Contrato c : contratos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // retorna lista de contratos cadastrados
    public List<Contrato> getContratos() {
        List<Contrato> contratosAux = new ArrayList<>(this.contratos);
        return contratosAux;
    }
}