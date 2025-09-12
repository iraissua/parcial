
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmCuadrado extends JFrame {
    private JTextField txtLado;
    private JButton btnCalcular;
    private JLabel lblResultado;
    private JPanel panelPrincipal;

    public FrmCuadrado() {
        // --- CONFIGURACIÓN DE LA VENTANA ---
        setTitle("Área de un Cuadrado");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- INICIALIZACIÓN DE COMPONENTES ---
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);

        JLabel lblLado = new JLabel("Ingrese el lado:");
        lblLado.setBounds(50, 30, 100, 25);
        panelPrincipal.add(lblLado);
        
        txtLado = new JTextField();
        txtLado.setBounds(160, 30, 150, 25);
        panelPrincipal.add(txtLado);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(140, 80, 100, 30);
        panelPrincipal.add(btnCalcular);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(50, 130, 300, 25);
        panelPrincipal.add(lblResultado);

        setContentPane(panelPrincipal);

        // --- EVENTOS (LISTENERS) ---
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double lado = Double.parseDouble(txtLado.getText());
                    double area = lado * lado;
                    lblResultado.setText("El área es: " + String.format("%.2f", area));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panelPrincipal, "Error: Por favor, ingrese un número válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}