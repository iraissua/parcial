
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmCirculo extends JFrame {
    private JTextField txtRadio;
    private JButton btnCalcular;
    private JLabel lblResultado;
    private JPanel panelPrincipal;

    public FrmCirculo() {
        // --- CONFIGURACIÓN DE LA VENTANA ---
        setTitle("Área de un Círculo");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // --- INICIALIZACIÓN DE COMPONENTES ---
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        
        JLabel lblRadio = new JLabel("Ingrese el radio:");
        lblRadio.setBounds(50, 30, 100, 25);
        panelPrincipal.add(lblRadio);
        
        txtRadio = new JTextField();
        txtRadio.setBounds(160, 30, 150, 25);
        panelPrincipal.add(txtRadio);
        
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
                    double radio = Double.parseDouble(txtRadio.getText());
                    double area = Math.PI * Math.pow(radio, 2);
                    lblResultado.setText("El área es: " + String.format("%.2f", area));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panelPrincipal, "Error: Por favor, ingrese un número válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}