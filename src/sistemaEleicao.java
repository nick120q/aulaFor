import java.util.Scanner;

public class sistemaEleicao {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int voto, candidato1, candidato2,pessoasVotacao;
        candidato1 = 0;
        candidato2 = 0;
        IO.println("QUANTAS PESSOAS IRÃO VOTAR???????????????");
        pessoasVotacao = sc.nextInt();
        for (int i = 1; i <= pessoasVotacao; i++){
            IO.println("========== MEGA VOTACAO(DO NICK'S BURGER) :) ============\n" +
                    "VOTE:\n" +
                    "1- Manoel Gomes\n" +
                    "2- Lobão");
            voto = sc.nextInt();
            if(voto == 1){
                candidato1++;
            }else{
                candidato2++;
            }
        }
        IO.println("========== VOTAÇAO FINAL ;) ===========");
        IO.println("Manoel Gomes: "+ candidato1);
        IO.println("Lobão: "+ candidato2);
        IO.println("========== VENCEDOR =========");
        if (candidato1 > candidato2){
            IO.println("MANOEL GOMES!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }else if (candidato2 > candidato1){
            IO.println("LOBÃO!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }else{
            IO.println("EMPATOU A VOTAÇÃO :(");
        }
    }
}
