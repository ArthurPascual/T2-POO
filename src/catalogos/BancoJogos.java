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

        for (Jogo j : jogos) {
            if (j.getCodigo() == jogo.getCodigo()) {
                return false; 
            }
        }

        jogos.add(jogo);
        // ordenar a lista de jogos pelo código do jogo
        jogos.sort((j1, j2) -> Integer.compare(j1.getCodigo(), j2.getCodigo()));
        
        return true;
    }

    //pesquisar jogo por codigo
    public Jogo pesquisarJogo(int codigo) {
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
}