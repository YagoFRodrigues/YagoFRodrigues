package MaquinadeTuring;

public class TuringMachine {

    public boolean recognize(String input) {
        Tape tape = new Tape(input);

        int countA = 0, countB = 0, countC = 0;
        int i = 0;

        // Contar 'a's
        while (i < input.length() && input.charAt(i) == 'a') {
            countA++;
            i++;
        }

        // Contar 'b's
        while (i < input.length() && input.charAt(i) == 'b') {
            countB++;
            i++;
        }

        // Contar 'c's
        while (i < input.length() && input.charAt(i) == 'c') {
            countC++;
            i++;
        }

        // Se ainda sobrar caractere diferente, rejeita
        if (i != input.length()) return false;

        // Verifica a proporção n : 2n : 3n
        return (countA > 0 && countB == 2 * countA && countC == 3 * countA);
    }

    public long measureTime(String input) {
        long start = System.nanoTime();
        recognize(input);
        long end = System.nanoTime();
        return (end - start);
    }
}