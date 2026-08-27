
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
 
    private void elegirDirectorio(){
        JFileChooser ch = new JFileChooser();
        ch.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        ch.setDialogTitle("Seleccione el directorio raiz");
        int opcion = ch.showOpenDialog(this);
        if(opcion == JFileChooser.APPROVE_OPTION){
            txtRuta.setText(ch.getSelectedFile().getAbsolutePath());
        }
    }
    
    private File obtenerDirectorioValidado() {
        String ruta = txtRuta.getText();
        File dir = Analizador.validarDir(ruta);
        if (dir == null) {
            JOptionPane.showMessageDialog(this,"La ruta ingresada no existe o no corresponde a un directorio valido.","Ruta invalida",JOptionPane.ERROR_MESSAGE);
        }
        return dir;
    }
 
    private void ejecutarConteo() {
        File raiz = obtenerDirectorioValidado();
        if (raiz == null) {
            return;
        }
        int[] conteo = analizador.contearPorExtension(raiz);
 
        StringBuilder sb = new StringBuilder();
        sb.append("=== Conteo de archivos por tipo ===\n");
        sb.append("Directorio analizado: ").append(raiz.getAbsolutePath()).append("\n\n");
        sb.append("TXT   : ").append(conteo[Analizador.TXT]).append(" archivos\n");
        sb.append("JAVA  : ").append(conteo[Analizador.JAVA]).append(" archivos\n");
        sb.append("PDF   : ").append(conteo[Analizador.PDF]).append(" archivos\n");
        sb.append("OTROS : ").append(conteo[Analizador.OTROS]).append(" archivos\n");
        txtResultado.setText(sb.toString());
    }
    
    private void ejecutarBusqueda() {
        File raiz = obtenerDirectorioValidado();
        if (raiz == null) {
            return;
        }
        String texto = txtBusqueda.getText();
        if (texto == null || texto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Debe ingresar un texto de busqueda.","Texto vacio",JOptionPane.WARNING_MESSAGE);
            return;
        }
        int[] cantEncontrados = new int[1];
        String resultados = analizador.buscarNombre(raiz, texto.trim(), cantEncontrados);
        StringBuilder sb = new StringBuilder();
        sb.append("=== Busqueda: \"").append(texto.trim()).append("\" ===\n\n");
        if (cantEncontrados[0] == 0) {
            sb.append("No se encontraron archivos que coincidan con los criterios.\n");
        } else {
            sb.append(resultados);
            sb.append("\nTotal encontrados: ").append(cantEncontrados[0]);
        }
        txtResultado.setText(sb.toString());
    }
    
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
        btnExaminar.addActionListener(e -> elegirDirectorio());
        btnContar.addActionListener(e -> ejecutarConteo());
        btnBuscar.addActionListener(e -> ejecutarBusqueda());
        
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
