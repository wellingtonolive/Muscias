package br.com.alura.musicas.principal;

import br.com.alura.musicas.modelos.MinhasPreferidas;
import br.com.alura.musicas.modelos.Musica;
import br.com.alura.musicas.modelos.Podcast;

public class Principal {

    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("Forever");
        minhaMusica.setCantor("Kiss");


        for (int i = 0; i < 1000; i++) {
            minhaMusica.reproduz();
        }

        for (int i = 0; i < 50; i++) {
            minhaMusica.curte();
        }

        Podcast meuPodCast = new Podcast();
        meuPodCast.setTitulo("PodePah");
        meuPodCast.setApresentador("Igão");

        for (int i = 0; i < 5000; i++) {
            meuPodCast.reproduz();
        }

        for (int i = 0; i < 1000; i++) {
            meuPodCast.curte();
        }

        MinhasPreferidas minhasPreferidas = new MinhasPreferidas();
        minhasPreferidas.inclui(minhaMusica);
        minhasPreferidas.inclui(meuPodCast);
    }
}
