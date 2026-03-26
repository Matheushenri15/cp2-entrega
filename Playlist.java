import java.util.ArrayList;

// Classe que representa uma playlist (um conjunto de músicas do mesmo gênero).
public class Playlist {

    // Lista de músicas pertencentes à playlist.
    ArrayList<Musicas> musicas = new ArrayList<>();

    // Nome da playlist (gênero).
    String nome;

    // Construtor da playlist.
    Playlist(String nome) {
        this.nome = nome;
    }

    // Método que adiciona uma música na playlist.
    void adicionarMusicas(Musicas m) {
        musicas.add(m);
    }

    // Método que lista todas as músicas da playlist.
    void listarMusicas() {

        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
            return;
        }

        for (Musicas m : musicas) {
            System.out.println("------------------------");
            System.out.println(m);
        }

    }


}