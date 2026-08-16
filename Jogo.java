import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Jogo extends JFrame {
    // Tamanho do labirinto em linhas e colunas
    private final int LINHAS = 11;
    private final int COLUNAS = 11;

    // Tamanho de cada célula desenhada na tela
    private final int TAMANHO_CELULA = 45;

    // Posição inicial do jogador
    private final int[] POSICAO_INICIAL = {1, 1};

    // Posição da saída do labirinto
    private final int[] POSICAO_SAIDA = {9, 9};

    // Mapa do labirinto
    // 0 = caminho livre
    // 1 = parede
    private final int[][] labirinto = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 0, 1, 0, 1, 1, 0, 1},
        {1, 0, 1, 0, 0, 0, 0, 1, 0, 0, 1},
        {1, 0, 1, 0, 1, 1, 1, 1, 0, 1, 1},
        {1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 0, 1, 0, 1, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 1, 0, 1, 1, 1},
        {1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };

    // Coordenadas da posição atual do jogador
    private int jogadorX;
    private int jogadorY;

    // Label que mostra mensagens para o jogador
    private final JLabel labelStatus = new JLabel("Use as setas ou W/A/S/D para mover.");

    // Painel que desenha o labirinto e o jogador
    private final PainelLabirinto painelLabirinto = new PainelLabirinto();

    public Jogo() {
        // Configuração da janela principal
        setTitle("Labirinto do Tesouro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 620);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Configurações visuais do texto de status
        labelStatus.setHorizontalAlignment(SwingConstants.CENTER);
        labelStatus.setForeground(new Color(30, 60, 120));
        labelStatus.setFont(new Font("Arial", Font.BOLD, 16));
        labelStatus.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Adiciona o painel do jogo e a mensagem ao frame
        add(painelLabirinto, BorderLayout.CENTER);
        add(labelStatus, BorderLayout.SOUTH);

        // Quase sempre deve-se usar o teclado para movimento
        addKeyListener(new TecladoListener());
        setFocusable(true);

        // Reinicia a partida e deixa o jogo pronto para começar
        reiniciarJogo();
    }

    // Método para resetar a posição do jogador e textos
    private void reiniciarJogo() {
        jogadorX = POSICAO_INICIAL[1];
        jogadorY = POSICAO_INICIAL[0];
        labelStatus.setText("Use as setas ou W/A/S/D para mover.");
        painelLabirinto.repaint();
    }

    // Método responsável por mover o jogador
    private void mover(int dx, int dy) {
        // Calcula a nova posição
        int novaX = jogadorX + dx;
        int novaY = jogadorY + dy;

        // Verifica se a nova posição está dentro do labirinto
        if (novaY >= 0 && novaY < LINHAS && novaX >= 0 && novaX < COLUNAS) {
            // Verifica se a célula da nova posição é livre
            if (labirinto[novaY][novaX] == 0) {
                jogadorX = novaX;
                jogadorY = novaY;

                // Se o jogador chegou na saída, mostra vitória
                if (jogadorY == POSICAO_SAIDA[0] && jogadorX == POSICAO_SAIDA[1]) {
                    labelStatus.setText("Você venceu! Parabéns!");
                    JOptionPane.showMessageDialog(this, "Você encontrou a saída!", "Vitória", JOptionPane.INFORMATION_MESSAGE);
                    reiniciarJogo();
                } else {
                    labelStatus.setText("Continue em frente...");
                }

                painelLabirinto.repaint();
            }
        }
    }

    // Classe interna para desenhar tudo no painel
    private class PainelLabirinto extends JPanel {
        public PainelLabirinto() {
            setBackground(new Color(245, 245, 245));
            setPreferredSize(new Dimension(COLUNAS * TAMANHO_CELULA, LINHAS * TAMANHO_CELULA));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Desenha cada célula do labirinto
            for (int linha = 0; linha < LINHAS; linha++) {
                for (int coluna = 0; coluna < COLUNAS; coluna++) {
                    int x = coluna * TAMANHO_CELULA;
                    int y = linha * TAMANHO_CELULA;

                    // Pinta paredes em cinza escuro
                    if (labirinto[linha][coluna] == 1) {
                        g.setColor(new Color(50, 60, 80));
                        g.fillRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA);
                    } else {
                        // Pinta caminhos em branco/claros
                        g.setColor(new Color(240, 240, 240));
                        g.fillRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA);
                    }

                    // Desenha linha de borda para separar as células
                    g.setColor(new Color(180, 180, 180));
                    g.drawRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA);
                }
            }

            // Desenha a saída do labirinto em verde
            int saidaX = POSICAO_SAIDA[1] * TAMANHO_CELULA;
            int saidaY = POSICAO_SAIDA[0] * TAMANHO_CELULA;
            g.setColor(new Color(30, 180, 90));
            g.fillOval(saidaX + 10, saidaY + 10, TAMANHO_CELULA - 20, TAMANHO_CELULA - 20);

            // Desenha o jogador em azul
            int jogadorPixelX = jogadorX * TAMANHO_CELULA;
            int jogadorPixelY = jogadorY * TAMANHO_CELULA;
            g.setColor(new Color(60, 120, 255));
            g.fillOval(jogadorPixelX + 7, jogadorPixelY + 7, TAMANHO_CELULA - 14, TAMANHO_CELULA - 14);
        }
    }

    // Classe para escutar o teclado
    private class TecladoListener extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int codigo = e.getKeyCode();

            // Movimentação com setas do teclado
            if (codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {
                mover(0, -1);
            } else if (codigo == KeyEvent.VK_DOWN || codigo == KeyEvent.VK_S) {
                mover(0, 1);
            } else if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
                mover(-1, 0);
            } else if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
                mover(1, 0);
            }
        }
    }

    public static void main(String[] args) {
        // Swing deve ser iniciado na thread correta
        SwingUtilities.invokeLater(() -> {
            Jogo jogo = new Jogo();
            jogo.setVisible(true);
        });
    }
}
