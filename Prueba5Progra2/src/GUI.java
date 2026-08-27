
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author oscar
 */
public class GUI extends JFrame {
    private final JTextField txtRuta = new JTextField(28);
    private final JTextField txtBusqueda = new JTextField(28);
    private final JTextArea txtResultado = new JTextArea();
    private final JButton btnExaminar = new JButton("Examinar...");
    private final JButton btnContar = new JButton("Contar archivos por tipo");
    private final JButton btnBuscar = new JButton("Buscar por nombre");
    
    private final Analizador analizador = new Analizador();
 
    private void construirInterfaz() {
        setLayout(new BorderLayout(10, 10));
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(new EmptyBorder(10, 10, 0, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
 
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panelFormulario.add(new JLabel("Directorio raiz:"), gbc);
 
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1;
        panelFormulario.add(txtRuta, gbc);
 
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        panelFormulario.add(btnExaminar, gbc);
 
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelFormulario.add(new JLabel("Texto de busqueda:"), gbc);
 
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1; gbc.gridwidth = 2;
        panelFormulario.add(txtBusqueda, gbc);
        gbc.gridwidth = 1;
 
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        panelBotones.add(btnContar);
        panelBotones.add(btnBuscar);
 
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelFormulario, BorderLayout.NORTH);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);
 
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));
 
        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }
    
    public GUI() {
        super("Analizador de Sistema de Archivos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        construirInterfaz();
        setSize(700, 520);
        setMinimumSize(new Dimension(560, 420));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
