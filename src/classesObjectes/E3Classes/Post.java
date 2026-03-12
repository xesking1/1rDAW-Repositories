package classesObjectes.E3Classes;

public class Post {
    String titol;
    String contingut;
    String autor;
    static int totalPosts = 0;

    public Post(String titol, String contingut, String autor) {
        this.titol = titol;
        this.contingut = contingut;
        this.autor = autor;
        totalPosts++;
    }

    public static void mostrarEstadistiques() {
        System.out.println("Total de posts: " + totalPosts);
    }
}
