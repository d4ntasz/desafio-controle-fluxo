import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        imprimirCandidatos();
/*analisarCandidato(1900.0);
        analisarCandidato(2200.0);
        analisarCandidato(2000.0);*/
    }

    static void imprimirCandidatos () {
        String [] candidatos = {"Felipe", "Marcia", "Julia", "Paulo", "Augusto"};
        System.out.println("Imprimir a listagem com indice");

        for (int indice = 0; indice < candidatos.length; indice++) {
            System.out.println("O candidato de n° " + (indice + 1) + " é " + candidatos[indice]);
        }

        System.out.println("===========================================");

        for (String candidato: candidatos) {

        System.out.println("O candidato selecionado foi " + candidato);
        }
    }
    static void selecaoCandidatos() {
        String [] candidatos = {"Felipe", "Marcia", "Julia", "Paulo", "Augusto", "Monica", "Fabricio", "Mirela", "Daniela", "Jorge"};

        int candidatosSelecionados = 0;
        int candidatosAtual = 0;
        double salarioBase = 2000.0;
        while (candidatosSelecionados < 5 && candidatosAtual < candidatos.length) {
            String candidato = candidatos[candidatosAtual];
            double salarioPretendido = valorPretendido();

            System.out.printf("O candidato %s solicitou este valor de salário %s \n", candidato, salarioPretendido);
            if (salarioBase >= salarioPretendido) {
                System.out.printf("O candidato %s foi selecionado para a vaga \n", candidato);
                candidatosSelecionados++;
            }

            candidatosAtual++;
            
        }
    }

    static double valorPretendido () {
        return ThreadLocalRandom.current().nextDouble(1800, 2200);
    }

    static void analisarCandidato (double salarioPretendido)  {
        double salarioBase = 2000.0;
        if (salarioBase > salarioPretendido) {
                    System.out.println("Ligar para o candidato");
        }
        else if (salarioBase==salarioPretendido) {
            System.out.println("Ligar para o candidato com contra proposta");
            
        }
        else {
            System.out.println("Aguardando resultado dos demais candidatos");
        }
    }
}