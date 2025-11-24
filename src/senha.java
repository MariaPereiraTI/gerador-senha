import java.util.Random;

public class senha {
    public static void main(String[] args) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*";
        int tamanho = 8;

        Random random = new Random();
        String senha = "";

        for (int i = 0; i < tamanho; i++){
            int posicao = random.nextInt(caracteres.length());
            char letra = caracteres.charAt(posicao);
            senha = senha + letra;

        }
        System.out.println("senha gerada: " + senha);
    }
}
