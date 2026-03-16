import java.util.Scanner;

public class Aluno {
    String nome;
    int rm;
    double nota1, nota2, media;

    public void leitura(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome:");
        this.nome = sc.next();
        System.out.print("RM:");
        this.rm = sc.nextInt();
        System.out.print("Nota 1:");
        this.nota1 = sc.nextDouble();
        System.out.print("Nota 2:");
        this.nota2 = sc.nextDouble();
        sc.close();
    }
    public void calculaMedia(){
        this.media = (this.nota1 + this.nota2)/2;
    }
    public void mostraAluno(){
        System.out.println("Aluno: "+this.nome+ "\t RM: "+this.rm);
        System.out.println("Média: "+this.media);
    }
}


