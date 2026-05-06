import java.util.Scanner;

public class mediaTurma {
    static void main() {
        int nota, somaNotas;
        somaNotas = 0;
        Scanner sc = new Scanner(System.in);
        for(int i = 1; i <= 5; i++){
            IO.print("Escreva sua nota: ");
            nota = sc.nextInt();
            somaNotas = nota + somaNotas;
        }
        IO.println("Média das notas: "+ somaNotas/5);
    }
}
