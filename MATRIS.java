public class Exer4 {
    public static void main (String[] args) {
        
        double[][] notas = new double[3][2];

        // Aluno 0
        notas[0][0] = 6.0;
        notas[0][1] = 5.5;
        
        // Aluno 1
        notas[1][0] = 9.8;
        notas[1][1] = 8.0; 
        
        // Aluno 2 (inicializado com 0 por padrão, ou você pode atribuir valores)
        notas[2][0] = 7.0;
        notas[2][1] = 4.5;

        for (int i = 0; i < notas.length; i++) {
            double soma = 0;

            // Loop para somar as notas do aluno i
            for (int j = 0; j < notas[i].length; j++) {
                soma += notas[i][j];
            }

            // O PRINT DEVE FICAR AQUI (fora do loop J, dentro do loop I)
            // Assim ele imprime uma vez por aluno, após somar todas as notas dele
            System.out.println("Aluno " + i + ":");
            System.out.println("Soma das notas: " + notas[i][0] + " + " + notas[i][1] + " = " + soma);
            System.out.println("Média: " + (soma / 2));
            System.out.println("-------------------------");
        }
    }
}
