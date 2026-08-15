//Swing = componentes visuais (botões, campos, janelas)
import javax.swing.*;
//AWT = layout e organização visual
import java.awt.*;
//ActionEvent = tipo de evento gerado quando o usuário interage com um componente (ex: clicar em botão)
import java.awt.event.ActionEvent;
//ActionListener = detector de eventos
import java.awt.event.ActionListener;

public class Calculadora extends JFrame {
    // Declara os campos de texto para entrada dos números
    private JTextField campoA;
    private JTextField campoB;
    // Campo de texto para exibir o resultado (apenas leitura)
    private JTextField campoResultado;
    
    // Declara os botões para cada operação matemática
    private JButton botaoSomar;
    private JButton botaoSubtrair;
    private JButton botaoMultiplicar;
    private JButton botaoDividir;

    public Calculadora() {
        // Define o título da janela
        setTitle("Calculadora");
        // Define o que acontece quando fecha a janela (encerra o programa)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Define o tamanho da janela em pixels (largura x altura)
        setSize(350, 280);
        // Centraliza a janela na tela
        setLocationRelativeTo(null);
        // Define o layout em grid com 6 linhas e 2 colunas, com espaçamento de 10px
        setLayout(new GridLayout(6, 2, 10, 10));

        // Adiciona rótulo "Número 1:" na primeira linha
        add(new JLabel("Número 1:"));
        // Cria o campo de texto para o primeiro número
        campoA = new JTextField();
        add(campoA);

        // Adiciona rótulo "Número 2:" na segunda linha
        add(new JLabel("Número 2:"));
        // Cria o campo de texto para o segundo número
        campoB = new JTextField();
        add(campoB);

        // Cria o botão "Somar"
        botaoSomar = new JButton("Somar");
        add(botaoSomar);

        // Cria o botão "Subtrair"
        botaoSubtrair = new JButton("Subtrair");
        add(botaoSubtrair);

        // Cria o botão "Multiplicar"
        botaoMultiplicar = new JButton("Multiplicar");
        add(botaoMultiplicar);

        // Cria o botão "Dividir"
        botaoDividir = new JButton("Dividir");
        add(botaoDividir);

        // Adiciona rótulo "Resultado:" na penúltima linha
        add(new JLabel("Resultado:"));
        // Cria o campo de texto para exibir o resultado
        campoResultado = new JTextField();
        // setEditable(false) torna o campo somente leitura (não pode ser editado pelo usuário)
        campoResultado.setEditable(false);
        add(campoResultado);

        // Adiciona um ouvinte de ação ao botão Somar para detectar quando é clicado
        botaoSomar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Tenta executar a operação (tratamento de erros com try-catch)
                try {
                    // Converte o texto do campoA para número double
                    double a = Double.parseDouble(campoA.getText());
                    // Converte o texto do campoB para número double
                    double b = Double.parseDouble(campoB.getText());
                    // Realiza a adição dos dois números
                    double resultado = a + b;
                    // Exibe o resultado no campo de resultado (converte para String)
                    campoResultado.setText(String.valueOf(resultado));
                } catch (NumberFormatException ex) {
                    // Se o usuário digitar algo que não é número, exibe mensagem de erro
                    JOptionPane.showMessageDialog(Calculadora.this,
                            "Digite apenas números válidos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adiciona um ouvinte de ação ao botão Subtrair
        botaoSubtrair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Obtém o primeiro número
                    double a = Double.parseDouble(campoA.getText());
                    // Obtém o segundo número
                    double b = Double.parseDouble(campoB.getText());
                    // Realiza a subtração (a - b)
                    double resultado = a - b;
                    // Exibe o resultado
                    campoResultado.setText(String.valueOf(resultado));
                } catch (NumberFormatException ex) {
                    // Exibe erro se houver valores inválidos
                    JOptionPane.showMessageDialog(Calculadora.this,
                            "Digite apenas números válidos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adiciona um ouvinte de ação ao botão Multiplicar
        botaoMultiplicar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Obtém o primeiro número
                    double a = Double.parseDouble(campoA.getText());
                    // Obtém o segundo número
                    double b = Double.parseDouble(campoB.getText());
                    // Realiza a multiplicação (a * b)
                    double resultado = a * b;
                    // Exibe o resultado
                    campoResultado.setText(String.valueOf(resultado));
                } catch (NumberFormatException ex) {
                    // Exibe erro se houver valores inválidos
                    JOptionPane.showMessageDialog(Calculadora.this,
                            "Digite apenas números válidos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adiciona um ouvinte de ação ao botão Dividir
        botaoDividir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Obtém o primeiro número (dividendo)
                    double a = Double.parseDouble(campoA.getText());
                    // Obtém o segundo número (divisor)
                    double b = Double.parseDouble(campoB.getText());
                    // Verifica se o divisor é zero (não é permitido dividir por zero)
                    if (b == 0) {
                        // Se for zero, exibe mensagem de erro específica
                        JOptionPane.showMessageDialog(Calculadora.this,
                                "Não é possível dividir por zero!",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Se não for zero, realiza a divisão (a / b)
                        double resultado = a / b;
                        // Exibe o resultado
                        campoResultado.setText(String.valueOf(resultado));
                    }
                } catch (NumberFormatException ex) {
                    // Exibe erro se houver valores inválidos
                    JOptionPane.showMessageDialog(Calculadora.this,
                            "Digite apenas números válidos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        // SwingUtilities.invokeLater() garante que a interface gráfica seja criada na thread correta
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Cria uma nova instância da calculadora
                Calculadora janela = new Calculadora();
                // Exibe a janela na tela
                janela.setVisible(true);
            }
        });
    }
}