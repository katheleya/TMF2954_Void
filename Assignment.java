import javax.swing.*; //"*" means import all the swing GUI classess at once
import java.awt.*; //"*" means import all the layout classess

public class Assignment extends JFrame {

    private final SecretPass sp = new SecretPass();

    private final JTextField inputField = new JTextField(20);
    private final JLabel echoLabel   = new JLabel("-");
    private final JLabel lengthLabel = new JLabel("-");
    private final JLabel outputLabel = new JLabel("-");

    public Assignment() {
        super("SecretPass Encoder");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // top: input + button
        JPanel top = new JPanel(new FlowLayout());
        JButton encodeBtn = new JButton("Encode");
        top.add(new JLabel("Enter string:"));
        top.add(inputField);
        top.add(encodeBtn);

        // middle: results
        JPanel results = new JPanel(new GridLayout(3, 2, 5, 5));
        results.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        results.add(new JLabel("Input:"));          results.add(echoLabel);
        results.add(new JLabel("Length (no ws):")); results.add(lengthLabel);
        results.add(new JLabel("SecretPass:"));     results.add(outputLabel);

        add(top, BorderLayout.NORTH);
        add(results, BorderLayout.CENTER);

        encodeBtn.addActionListener(e -> encode());
        inputField.addActionListener(e -> encode());   // Enter key also works

        pack();
        setLocationRelativeTo(null);
    }

    private void encode() {
        String in = inputField.getText();

        if (!sp.checkStringValidity(in)) {
            JOptionPane.showMessageDialog(this,
                    "Only lowercase letters, digits 0-9 and spaces are allowed.\nPlease try again.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            inputField.setText("");     // prompt for a new input
            inputField.requestFocus();
            return;
        }

        int len = sp.getStringLen(in);
        String out = sp.shiftChar(in, len);

        echoLabel.setText(in);
        lengthLabel.setText(String.valueOf(len));
        outputLabel.setText("\"" + out + "\"");   // quotes make leading/trailing spaces visible
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Assignment().setVisible(true));
    }
}