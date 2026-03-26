public  class Musicas {
    String titulo;
    String artista;
    int duracao;
    String genero;

    // Construtor da classe.
    Musicas(String titulo, String artista, int duracao, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.genero = genero;
    }

    // Define como o objeto será exibido ao usar System.out.println.
    @Override
    public String toString() {
        return "Título: " + titulo +
                "\nArtista: " + artista +
                "\nDuração: " + formatarDuracao(duracao) +
                "\nGênero: " + genero;
    }
    public static String formatarDuracao(int segundos) {
        int min = segundos / 60;
        int seg = segundos % 60;
        return String.format("%d:%02d", min, seg);
    }

}