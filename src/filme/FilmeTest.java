package filme;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FilmeTest {

	@Test
	void testGettersESetters() {
        Filme filme = new Filme("Matrix", 120);

        // Testa os valores iniciais do construtor
        assertEquals("Matrix", filme.getTitulo());
        assertEquals(120, filme.getDuracaoEmMinutos());

        // Modifica com setters
        filme.setTitulo("Interestelar");
        filme.setDuracaoEmMinutos(169);

        // Verifica se os valores foram atualizados corretamente
        assertEquals("Interestelar", filme.getTitulo());
        assertEquals(169, filme.getDuracaoEmMinutos());
    }

    @Test
    void testExibirDuracaoEmHoras() {
        Filme filme = new Filme("Avatar", 185);

        // Captura o texto impresso no console
        ByteArrayOutputStream saidaCapturada = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(saidaCapturada));

        // Executa o método
        filme.exibirDuracaoEmHoras();

        // Restaura o System.out original
        System.setOut(originalOut);

        // Verifica se a mensagem contém o resultado esperado
        String saida = saidaCapturada.toString();
        assertEquals(true, saida.contains("O filme Avatar possui 3 horas e 5 minutos de duração."));
    }

    @Test
    void testExibirDuracaoEmHorasExato() {
        Filme filme = new Filme("O Rei Leão", 120);

        ByteArrayOutputStream saidaCapturada = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(saidaCapturada));

        filme.exibirDuracaoEmHoras();

        System.setOut(originalOut);

        String saida = saidaCapturada.toString();
        assertEquals(true, saida.contains("O filme O Rei Leão possui 2 horas e 0 minutos de duração."));
    }

}
