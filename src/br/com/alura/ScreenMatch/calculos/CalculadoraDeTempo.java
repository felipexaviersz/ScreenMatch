package br.com.alura.ScreenMatch.calculos;
import br.com.alura.ScreenMatch.modelos.Titulo;


public class CalculadoraDeTempo {
    int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

    public void inclui(Titulo titulo){
        tempoTotal += titulo.getDuracaoEmMinutos();
    }

}
