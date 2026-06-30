package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.Jogo;

public class BancoJogos {
    private List<Jogo> jogos;

    public BancoJogos() {
        this.jogos = new ArrayList<>();
    }

    public boolean cadastrarJogo(Jogo jogo) {
        if (jogo == null) {
            return false;
        }

        boolean jogoJaExiste = getJogo(jogo.getCodigo()) != null;
        if (jogoJaExiste) {
            return false;
        }

        jogos.add(jogo);
        // ordenar a lista de jogos pelo código do jogo
        jogos.sort((j1, j2) -> Integer.compare(j1.getCodigo(), j2.getCodigo()));

        return true;
    }

    // pesquisar jogo por codigo
    public Jogo getJogo(int codigo) {
        for (Jogo j : jogos) {
            if (j.getCodigo() == codigo) {
                return j;
            }
        }
        return null;
    }

    public List<Jogo> getJogos() {
        return this.jogos;
    }

    public List<Jogo> getJogosMaiorValorDiario() {
        List<Jogo> jogosMaiorValorDiario = new ArrayList<>();

        if (this.jogos.isEmpty()) {
            return jogosMaiorValorDiario;
        }

        jogosMaiorValorDiario.add(this.jogos.get(0));

        for (Jogo jogo : this.jogos) {
            if (jogo.getCodigo() == jogosMaiorValorDiario.get(0).getCodigo()) {
                continue;
            }

            if (jogo.getValorDiario() > jogosMaiorValorDiario.get(0).getValorDiario()) {
                jogosMaiorValorDiario.clear();
                jogosMaiorValorDiario.add(jogo);
            } else if (jogo.getValorDiario() == jogosMaiorValorDiario.get(0).getValorDiario()) {
                jogosMaiorValorDiario.add(jogo);
            }
        }

        return jogosMaiorValorDiario;
    }
}