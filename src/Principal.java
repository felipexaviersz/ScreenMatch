import br.com.alura.ScreenMatch.calculos.CalculadoraDeTempo;
import br.com.alura.ScreenMatch.modelos.Filme;
import br.com.alura.ScreenMatch.modelos.Serie;

public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("Carros");
        meuFilme.setAnoDeLancamento(2011);
        meuFilme.setDuracaoEmMinutos(180);
        meuFilme.exibeFichaTecnica();

        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(10);


        System.out.println("O total de avaliações é: " + meuFilme.getTotalAvaliacoes());
        System.out.println(meuFilme.mediaAvaliacoes());

        Serie arrow = new Serie();
        arrow.setNome("Arrow");
        arrow.setAnoDeLancamento(2018);
        arrow.setTemporadas(7);
        arrow.setEpisodios(18);
        arrow.setMinutosPorEpisodios(22);
        arrow.exibeFichaTecnica();

        CalculadoraDeTempo totalDeMinutos = new CalculadoraDeTempo();
        totalDeMinutos.inclui(meuFilme);
        totalDeMinutos.inclui(arrow);
        System.out.println(totalDeMinutos.getTempoTotal());





    }
}