import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator {
    private JPanel CalculatorPanel;

    private JButton ACButton;
    private JButton CommaButton;
    private JButton SumButton;
    private JButton SubstractionButton;
    private JButton MultiplicationButton;
    private JButton DivisionButton;
    private JButton PercentButton;
    private JButton AbsButton;
    private JButton ModuloButton;
    private JButton EqualsButton;

    private JButton ZeroButton;
    private JButton OneButton;
    private JButton TwoButton;
    private JButton ThreeButton;
    private JButton FourButton;
    private JButton FiveButton;
    private JButton SixButton;
    private JButton SevenButton;
    private JButton EightButton;
    private JButton NineButton;

    private JTextField ResultTextField;

    private double firstNumber = 0;
    private double secondNumber = 0;
    private String operator = "";
    private boolean isNewOperation = true;

    public Calculator() {
        ActionListener numberListener = new NumberListener();
        ZeroButton.addActionListener(numberListener);
        OneButton.addActionListener(numberListener);
        TwoButton.addActionListener(numberListener);
        ThreeButton.addActionListener(numberListener);
        FourButton.addActionListener(numberListener);
        FiveButton.addActionListener(numberListener);
        SixButton.addActionListener(numberListener);
        SevenButton.addActionListener(numberListener);
        EightButton.addActionListener(numberListener);
        NineButton.addActionListener(numberListener);

        CommaButton.addActionListener(e -> addDecimalPoint());

        SumButton.addActionListener(e -> setOperator("+"));
        SubstractionButton.addActionListener(e -> setOperator("-"));
        MultiplicationButton.addActionListener(e -> setOperator("*"));
        DivisionButton.addActionListener(e -> setOperator("/"));
        ModuloButton.addActionListener(e -> setOperator("%"));
        PercentButton.addActionListener(e -> applyPercent());
        AbsButton.addActionListener(e -> applyAbs());

        EqualsButton.addActionListener(e -> calculateResult());
        ACButton.addActionListener(e -> clear());
        ResultTextField.setHorizontalAlignment(SwingConstants.RIGHT);
    }

    private class NumberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String value = ((JButton) e.getSource()).getText();
            if (isNewOperation) {
                ResultTextField.setText(value);
                isNewOperation = false;
            } else {
                ResultTextField.setText(ResultTextField.getText() + value);
            }
        }
    }

    private void setOperator(String op) {
        if (!operator.isEmpty()) {
            calculateResult();
        }
        firstNumber = Double.parseDouble(ResultTextField.getText());
        operator = op;
        isNewOperation = true;
    }

    private void addDecimalPoint() {

        if (!ResultTextField.getText().contains(".")) {
            ResultTextField.setText(ResultTextField.getText() + ".");
        }
        isNewOperation = false;
    }

    private void calculateResult() {
        secondNumber = Double.parseDouble(ResultTextField.getText());
        double result = switch (operator) {
            case "+" -> firstNumber + secondNumber;
            case "-" -> firstNumber - secondNumber;
            case "*" -> firstNumber * secondNumber;
            case "/" -> secondNumber != 0 ? firstNumber / secondNumber : 0;
            case "%" -> firstNumber % secondNumber;
            default -> 0;
        };
        ResultTextField.setText(String.valueOf(result));
        firstNumber = result;
        operator = "";
        isNewOperation = true;
    }


    private void applyAbs() {
        ResultTextField.setText(String.valueOf(Math.abs(getCurrentValue())));
        isNewOperation = true;
    }


    private void applyPercent() {
        ResultTextField.setText(String.valueOf(getCurrentValue() / 100));
        isNewOperation = true;
    }


    private double getCurrentValue() {
        return Double.parseDouble(ResultTextField.getText());
    }

    private void clear() {
        ResultTextField.setText("0");
        firstNumber = 0;
        secondNumber = 0;
        operator = "";
        isNewOperation = true;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        Calculator calculator = new Calculator();
        frame.setContentPane(calculator.CalculatorPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
