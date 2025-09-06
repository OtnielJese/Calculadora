package Calculadora_one;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class CalculadoraGUI extends JFrame {
    private JTextField pantalla;
    private JButton botonSumar;
    private JButton botonRestar;
    private JButton botonIgual;
    private JButton botonLimpiar;

    private double numero1 = 0;
    private String operacion = "";

    public CalculadoraGUI() {
        setTitle("Calculadora Basica");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}


