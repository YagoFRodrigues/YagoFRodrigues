package MaquinadeTuring;

public class Tape {
    private char[] tape;
    private int head;

    public Tape(String input) {
        // Adiciona espaços em branco antes e depois da palavra
        this.tape = ("_" + input + "_").toCharArray();
        this.head = 1; // começa no primeiro caractere válido
    }

    public char read() {
        return tape[head];
    }

    public void write(char c) {
        tape[head] = c;
    }

    public void moveLeft() {
        if (head > 0) head--;
    }

    public void moveRight() {
        if (head < tape.length - 1) head++;
    }

    public String getContent() {
        return new String(tape);
    }
}