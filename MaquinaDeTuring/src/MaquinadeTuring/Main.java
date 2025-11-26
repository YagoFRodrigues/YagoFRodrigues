package MaquinadeTuring;

public class Main {
    public static void main(String[] args) {
        TuringMachine tm = new TuringMachine();
        int maxN = 5000;

        double[] x = new double[maxN];
        double[] y = new double[maxN];

        for (int n = 1; n <= maxN; n++) {
            StringBuilder sb = new StringBuilder();
            sb.append("a".repeat(n));
            sb.append("b".repeat(2 * n));
            sb.append("c".repeat(3 * n));
            String input = sb.toString();

            long time = tm.measureTime(input);
            x[n - 1] = n;
            y[n - 1] = time;
        }

        // Exibe gráfico
        javax.swing.SwingUtilities.invokeLater(() -> {
            ComplexityGraph ex = new ComplexityGraph("Complexidade da Máquina de Turing", x, y);
            ex.setSize(800, 600);
            ex.setLocationRelativeTo(null);
            ex.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            ex.setVisible(true);
        });
    }
}