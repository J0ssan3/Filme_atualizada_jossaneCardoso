package filme;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Filme {

	String titulo;
	int duracaoEmMinutos;
	
	public Filme(String titulo, int duracaoEmMinutos) {
		this.titulo = titulo;
		this.duracaoEmMinutos = duracaoEmMinutos;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public int getDuracaoEmMinutos() {
		return duracaoEmMinutos;
	}
	
	public void setDuracaoEmMinutos(int duracaoEmMinutos) {
		this.duracaoEmMinutos = duracaoEmMinutos;
	}
	
	public void exibirDuracaoEmHoras() {
        int horas = duracaoEmMinutos / 60;
        int minutos = duracaoEmMinutos % 60;
        System.out.println("O filme " + titulo + " possui " + horas + " horas e " + minutos + " minutos de duração.");
    }

}
