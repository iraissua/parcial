

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmMenu extends JFrame {
    private JComboBox<String> cmbOpciones;
    private JButton btnAceptar;
    private JPanel panelPrincipal;

    public FrmMenu() {
        // --- CONFIGURACIÓN DE LA VENTANA ---
        setTitle("Calculadora de Áreas");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en la pantalla
        
        // --- INICIALIZACIÓN DE COMPONENTES ---
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        
        JLabel lblTitulo = new JLabel("Seleccione la figura para calcular el área:");
        lblTitulo.setBounds(50, 20, 300, 25);
        panelPrincipal.add(lblTitulo);
        
        cmbOpciones = new JComboBox<>();
        cmbOpciones.setBounds(50, 50, 200, 25);
        panelPrincipal.add(cmbOpciones);
        
        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(260, 50, 90, 25);
        panelPrincipal.add(btnAceptar);
        
        setContentPane(panelPrincipal);

        // --- DATOS A MOSTRAR ---
        String[] opciones = {"Círculo", "Cuadrado", "Rectángulo", "Triángulo"};
        for (String opcion : opciones) {
            cmbOpciones.addItem(opcion);
        }

        // --- EVENTOS (LISTENERS) ---
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String seleccion = (String) cmbOpciones.getSelectedItem();
                abrirFormulario(seleccion);
            }
        });
    }

    private void abrirFormulario(String seleccion) {
        // Se abre el formulario correspondiente a la selección
        switch (seleccion) {
            case "Círculo":
                new FrmCirculo().setVisible(true);
                break;
            case "Cuadrado":
                new FrmCuadrado().setVisible(true);
                break;
            case "Rectángulo":
                new FrmRectangulo().setVisible(true);
                break;
            case "Triángulo":
                new FrmTriangulo().setVisible(true);
                break;
        }
        this.dispose(); // Cierra la ventana del menú
    }
}