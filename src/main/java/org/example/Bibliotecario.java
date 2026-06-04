package org.example;

import java.util.ArrayList;
import java.util.List;

public class Bibliotecario {

    private List<Comando> historico = new ArrayList<>();

    public void executarComando(Comando comando) {
        this.historico.add(comando);
        comando.executar();
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            Comando ultimo = this.historico.remove(this.historico.size() - 1);
            ultimo.desfazer();
        }
    }
}
