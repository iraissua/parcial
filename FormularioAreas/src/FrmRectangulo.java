
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmRectangulo extends JFrame {
    private JTextField txtBase;
    private JTextField txtAltura;
    private JButton btnCalcular;
    private JLabel lblResultado;
    private JPanel panelPrincipal;

    public FrmRectangulo() {
        // --- CONFIGURACIÓN DE LA VENTANA ---
        setTitle("Área de un Rectángulo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- INICIALIZACIÓN DE COMPONENTES ---
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);

        JLabel lblBase = new JLabel("Ingrese la base:");
        lblBase.setBounds(50, 30, 100, 25);
        panelPrincipal.add(lblBase);

        txtBase = new JTextField();
        txtBase.setBounds(160, 30, 150, 25);
        panelPrincipal.add(txtBase);

        JLabel lblAltura = new JLabel("Ingrese la altura:");
        lblAltura.setBounds(50, 70, 100, 25);
        panelPrincipal.add(lblAltura);

        txtAltura = new JTextField();
        txtAltura.setBounds(160, 70, 150, 25);
        panelPrincipal.add(txtAltura);
        
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(140, 120, 100, 30);
        panelPrincipal.add(btnCalcular);
        
        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(50, 170, 300, 25);
        panelPrincipal.add(lblResultado);

        setContentPane(panelPrincipal);

        // --- EVENTOS (LISTENERS) ---
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double base = Double.parseDouble(txtBase.getText());
                    double altura = Double.parseDouble(txtAltura.getText());
                    double area = base * altura;
                    lblResultado.setText("El área es: " + String.format("%.2f", area));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panelPrincipal, "Error: Por favor, ingrese números válidos.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}