package org.example;

public class EmprestarLivroComando implements Comando {

    private Livro livro;

    public EmprestarLivroComando(Livro livro) {
        this.livro = livro;
    }

    @Override
    public void executar() {
        this.livro.emprestar();
    }

    @Override
    public void desfazer() {
        this.livro.devolver();
    }
}
