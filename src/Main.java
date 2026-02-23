public class Main {
    public static void main(String[] args) {


        String nomeTarefa = "Estudar Java";
        int prazoDias = 7;
        boolean concluida = false;

        System.out.println("Tarefa: " + nomeTarefa);
        System.out.println("Prazo: " + prazoDias + " dias");
        System.out.println("Já terminou? " + concluida);

        if (prazoDias <=3 ){
            System.out.println("tarefa urgente!");
        } else {
            System.out.println("Status : Prazo tranquilo.");
        }
        System.out.println("--- Cronograma de estudos ---");
        for (int i = 1; i <=5; i++) {
            System.out.println("Dias " + i + ": estudar um pouco mais de Java");

        }
    }
}