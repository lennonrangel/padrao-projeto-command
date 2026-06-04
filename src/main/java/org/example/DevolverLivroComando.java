package org.example;

public class DevolverLivroComando implements Comando {

    private Livro livro;

    public DevolverLivroComando(Livro livro) {
        this.livro = livro;
    }

    @Override
    public void executar() {
        this.livro.devolver();
    }

    @Override
    public void desfazer() {
        this.livro.emprestar();
    }
}
