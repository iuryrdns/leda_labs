import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import util.Aluno;

class RoteiroTest {

    @Test
    void testPutEGetAlunoExistente() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        Aluno aluno2 = new Aluno(202, "Maria Santos");
        tabela.put(aluno1.getMatricula(), aluno1);
        tabela.put(aluno2.getMatricula(), aluno2);

        Aluno alunoEncontrado = tabela.get(101);

        assertNotNull(alunoEncontrado, "O aluno deveria ter sido encontrado.");
        assertEquals(aluno1, alunoEncontrado, "O aluno retornado não é o esperado.");
    }

    @Test
    void testGetAlunoInexistente() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        tabela.put(aluno1.getMatricula(), aluno1);

        Aluno alunoEncontrado = tabela.get(999);

        assertNull(alunoEncontrado, "Deveria retornar null para um aluno inexistente.");
    }

    @Test
    void testGetEmTabelaVazia() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno alunoEncontrado = tabela.get(101);
        assertNull(alunoEncontrado, "Deveria retornar null ao buscar em uma tabela vazia.");
    }

    @Test
    void testRemoveAlunoExistente() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        Aluno aluno2 = new Aluno(202, "Maria Santos");
        tabela.put(aluno1.getMatricula(), aluno1);
        tabela.put(aluno2.getMatricula(), aluno2);

        Aluno alunoRemovido = tabela.remove(101);

        assertNotNull(alunoRemovido, "O aluno deveria ter sido removido.");
        assertEquals(aluno1, alunoRemovido, "O aluno removido não é o esperado.");
        assertNull(tabela.get(101), "O aluno não deveria mais existir na tabela após a remoção.");
        assertNotNull(tabela.get(202), "A remoção não deveria afetar outros elementos.");
    }

    @Test
    void testRemoveAlunoInexistente() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        tabela.put(aluno1.getMatricula(), aluno1);

        Aluno alunoRemovido = tabela.remove(999);

        assertNull(alunoRemovido, "Deveria retornar null ao tentar remover um aluno inexistente.");
        assertNotNull(tabela.get(101), "Nenhum aluno deveria ter sido removido.");
    }

    @Test
    void testContainsKey() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        tabela.put(aluno1.getMatricula(), aluno1);

        assertTrue(tabela.containsKey(101));
        assertFalse(tabela.containsKey(999));
    }
    
    @Test
    void testContainsValue() {
        TabelaHashEncadeada tabela = new TabelaHashEncadeada();
        Aluno aluno1 = new Aluno(101, "João Silva");
        tabela.put(aluno1.getMatricula(), aluno1);
        
        Aluno aluno2 = new Aluno(202, "Maria Santos");

        assertTrue(tabela.containsValue(new Aluno(101, "João Silva")));
        assertFalse(tabela.containsValue(aluno2));
    }

    @Test
    void testColisao() {
        TabelaHashEncadeada tabelaPequena = new TabelaHashEncadeada(3);
        Aluno aluno1 = new Aluno(1, "Aluno A");
        Aluno aluno4 = new Aluno(4, "Aluno B (colisor)");
        tabelaPequena.put(1, aluno1);
        tabelaPequena.put(4, aluno4);

        assertEquals(aluno1, tabelaPequena.get(1));
        assertEquals(aluno4, tabelaPequena.get(4));
        
        tabelaPequena.remove(1);
        assertNull(tabelaPequena.get(1));
        assertNotNull(tabelaPequena.get(4));
    }

    @Test
    void testRemoveDeveRetornarNullParaChaveInexistenteEmListaDeColisao() {
        TabelaHashEncadeada tabelaPequena = new TabelaHashEncadeada(3);
        Aluno aluno1 = new Aluno(1, "Aluno A");
        Aluno aluno4 = new Aluno(4, "Aluno B (colisor)");
        tabelaPequena.put(1, aluno1);
        tabelaPequena.put(4, aluno4);

        Aluno resultado = tabelaPequena.remove(7);
        
        assertNull(resultado, "Remover uma chave inexistente de uma lista de colisão deveria retornar null.");
    }
}