package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BibliotecarioTest {

    Bibliotecario bibliotecario;
    Livro livro;

    @BeforeEach
    void setUp() {
        bibliotecario = new Bibliotecario();
        livro = new Livro("Dom Casmurro");
    }

    @Test
    void deveEmprestarLivro() {
        Comando emprestar = new EmprestarLivroComando(livro);
        bibliotecario.executarComando(emprestar);

        assertFalse(livro.isDisponivel());
    }

    @Test
    void deveDevolverLivro() {
        // Primeiro empresta, depois devolve
        bibliotecario.executarComando(new EmprestarLivroComando(livro));
        bibliotecario.executarComando(new DevolverLivroComando(livro));

        assertTrue(livro.isDisponivel());
    }

    @Test
    void deveDesfazerEmprestimo() {
        bibliotecario.executarComando(new EmprestarLivroComando(livro));
        bibliotecario.desfazerUltimoComando();

        assertTrue(livro.isDisponivel());
    }

    @Test
    void deveDesfazerDevolucao() {
        // Livro começa disponível; empresta; devolve; desfaz devolução
        bibliotecario.executarComando(new EmprestarLivroComando(livro));
        bibliotecario.executarComando(new DevolverLivroComando(livro));
        bibliotecario.desfazerUltimoComando();

        assertFalse(livro.isDisponivel());
    }
}
