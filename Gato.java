package com.mycompany.gato;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

public class Gato extends JFrame implements ActionListener {

    JButton botones[] = new JButton[9];
    JButton btnReiniciar;
    boolean turnoX = true;
    Font fuente = new Font("Arial", Font.BOLD, 60);
    JPanel pJuego, pOpciones;
    String letra;

    public Gato() {
        setTitle("Gato");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pJuego = new JPanel();
        pJuego.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < botones.length; i++) {
            botones[i] = new JButton("");
            botones[i].setFont(fuente);
            botones[i].addActionListener(this);
            pJuego.add(botones[i]);
        }

        add(pJuego, BorderLayout.CENTER);

        btnReiniciar = new JButton("Reiniciar Juego");
        pOpciones = new JPanel();

        btnReiniciar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ex) {
                for (int i = 0; i < botones.length; i++) {
                    botones[i].setText("");
                    botones[i].setEnabled(true);
                }
                turnoX = true;
            }
        });

        pOpciones.add(btnReiniciar);
        add(pOpciones, BorderLayout.SOUTH);
    }

    public static void main(String a[]) {
        Gato g01 = new Gato();
        g01.setVisible(true);
    }

    public void actionPerformed(ActionEvent btnApretado) {

        if (turnoX) {
            letra = "X";
            turnoX = false;
        } else {
            letra = "O";
            turnoX = true;
        }

        for (int i = 0; i < botones.length; i++) {
            if (btnApretado.getSource() == botones[i]) {
                botones[i].setText(letra);
                botones[i].setEnabled(false);
                validarGanador();
            }
        }
    }

    public void validarGanador() {

        int[][] combinaciones = {
            {0,1,2}, {3,4,5}, {6,7,8},   // filas
            {0,3,6}, {1,4,7}, {2,5,8},   // columnas
            {0,4,8}, {2,4,6}             // diagonales
        };

        for (int i = 0; i < combinaciones.length; i++) {

            String b1 = botones[combinaciones[i][0]].getText();
            String b2 = botones[combinaciones[i][1]].getText();
            String b3 = botones[combinaciones[i][2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {

                JOptionPane.showMessageDialog(this,
                        "Ganó el jugador " + b1);

                for (int j = 0; j < botones.length; j++) {
                    botones[j].setEnabled(false);
                }
                return;
            }
        }

        // Validar empate
        boolean empate = true;
        for (int i = 0; i < botones.length; i++) {
            if (botones[i].getText().equals("")) {
                empate = false;
            }
        }

        if (empate) {
            JOptionPane.showMessageDialog(this, "¡Es un empate!");
        }
    }
}