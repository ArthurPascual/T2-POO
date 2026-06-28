package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.FormaPagamento;

public class BancoFormaPagamento {
    private List<FormaPagamento> formasPagamento;

    public BancoFormaPagamento() {
        this.formasPagamento = new ArrayList<>();
    }

    public boolean cadastrarFormaPagamento(FormaPagamento formaPagamento) {
        if (formaPagamento == null) {
            return false;
        }

        // validar se o código já existe na coleção de formas de pagamento
        boolean codigoJaExiste = pesquisarFormaPagamento(formaPagamento.getCod()) != null;
        if (codigoJaExiste) {
            return false;
        }

        this.formasPagamento.add(formaPagamento);
        // ordenar a lista de formas de pagamento pelo código
        this.formasPagamento.sort((fp1, fp2) -> Integer.compare(fp1.getCod(), fp2.getCod()));

        return true;
    }

    // pesquisar forma de pagamento por código
    public FormaPagamento pesquisarFormaPagamento(int cod) {
        for (FormaPagamento fp : formasPagamento) {
            if (fp.getCod() == cod) {
                return fp;
            }
        }
        return null;
    }

    // retornar lista de formas de pagamento cadastradas
    public List<FormaPagamento> getFormasPagamento() {
        return this.formasPagamento;
    }
}
