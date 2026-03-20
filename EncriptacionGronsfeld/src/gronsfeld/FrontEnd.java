package gronsfeld;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.ColorUIResource;

public class FrontEnd extends JFrame implements ActionListener, FocusListener{
    //region Componentes
    public static ArrayList<String> Errores = new ArrayList<>();

//    String nameFont = "Sans Serif";
    String nameFont = "Segoe UI";
    String modos[] = {"Cifrar","Descifrar"};
    String txtPorDefecto[] = {"Ingrese la frase de entrada . . .","Resultado . . .","Ingrese una clave numérica (ej: 13901) . . ."};
    
    Font fTitulo = new Font(nameFont,Font.BOLD,20);
    Font fPanelTitulo = new Font(nameFont,Font.BOLD,16);
    Font fSubTitulo = new Font(nameFont,Font.BOLD,14);
    Font text = new Font(nameFont,Font.PLAIN,14);

    Color cFrameBackground = new Color(25,25,25);
    Color cPanelBackground = new Color(45,45,45);
    Color cSubTitle = new Color(220,220,220);
    Color cTextUnfocused = new Color(180,180,180);
    Color cText = new Color(255,255,255);
    Color cBotonBackground = new Color(25,25,155);

    GridBagLayout GBL = new GridBagLayout();
    GridBagConstraints GBC = new GridBagConstraints();

    JPanel pEntrada = new JPanel();
    JPanel pSalida = new JPanel();
    JPanel pNombres = new JPanel();
    
    TitledBorder tbEntrada = new TitledBorder("  ENTRADA  ");
    TitledBorder tbSalida = new TitledBorder("  SALIDA  ");
    TitledBorder tbNombres = new TitledBorder("  REALIZADO POR  ");
    
    JLabel lTitulo = new JLabel("ENCRIPTACIÓN DE GRONSFELD");
    JLabel lMensajeOriginal = new JLabel("Mensaje Original");
    JLabel lClave = new JLabel("Clave");
    JLabel lOwner = new JLabel("Zqmbv");
    JLabel lModos = new JLabel("Modo");

    JTextArea taResultado = new JTextArea(txtPorDefecto[1]);

    JScrollPane spResultado = new JScrollPane(taResultado);
    
    JComboBox<String> cmbModos = new JComboBox<>(modos);
    
    JTextField tfMensajeOriginal = new JTextField(txtPorDefecto[0]);
    JTextField tfClave = new JTextField(txtPorDefecto[2]);

    JButton bEjecutar = new JButton("Ejecutar");
    
    //region Constructor
    public FrontEnd(){
        setPosition();
        setComponentConfiguration();
        setFont();
        setTheme();

        setTitle("Método de Encriptación de Gronsfeld - Seguridad Informática");
        setVisible(true);
        setSize(600,550);
        setMinimumSize(new Dimension(450,525));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    //region Posición
    public void setPosition(){
        setLayout(GBL);
        GBC.fill = GridBagConstraints.BOTH;
        
        GBC.insets = new Insets(5, 20, 10, 20);
        GBC.weightx = 1; GBC.weighty = 0;
        GBC.gridx = 0; GBC.gridy = 1; add(pEntrada, GBC);

        GBC.insets = new Insets(10, 20, 10, 20);
        GBC.weightx = 1; GBC.weighty = 1;
        GBC.gridx = 0; GBC.gridy = 3; add(pSalida, GBC);
        
        GBC.insets = new Insets(10, 20, 20, 20);
        GBC.weightx = 1; GBC.weighty = 0;
        GBC.gridx = 0; GBC.gridy = 4; add(pNombres, GBC);
        
        GBC.insets = new Insets(10, 20, 10, 20);
        GBC.gridx = 0; GBC.gridy = 2; add(bEjecutar, GBC);

        GBC.insets = new Insets(15, 10, 10, 10);
        GBC.weightx = 0; 
        GBC.gridx = 0; GBC.gridy = 0; GBC.gridwidth = 2; add(lTitulo, GBC);
        GBC.gridwidth = 1;

        pEntrada.setLayout(GBL);
        GBC.anchor = GridBagConstraints.CENTER;

        GBC.insets = new Insets(5, 10, 2, 5);
        GBC.weightx = 1;
        GBC.gridx = 0; GBC.gridy = 2; pEntrada.add(lClave, GBC);

        GBC.insets = new Insets(5, 5, 2, 10);
        GBC.weightx = 0; 
        GBC.gridx = 1; GBC.gridy = 2; pEntrada.add(lModos, GBC);

        GBC.insets = new Insets(2, 10, 10, 5);
        GBC.weightx = 1; 
        GBC.gridx = 0; GBC.gridy = 3; pEntrada.add(tfClave, GBC);

        GBC.insets = new Insets(1, 5, 10, 10);
        GBC.weightx = 0; 
        GBC.gridx = 1; GBC.gridy = 3; pEntrada.add(cmbModos, GBC);

        GBC.insets = new Insets(0, 10, 2, 10);
        GBC.gridwidth = 3;
        GBC.gridx = 0; GBC.gridy = 0;  pEntrada.add(lMensajeOriginal, GBC);

        GBC.insets = new Insets(2, 10, 5, 10);
        GBC.weightx = 1; GBC.weighty = 0;
        GBC.gridx = 0; GBC.gridy = 1; pEntrada.add(tfMensajeOriginal, GBC);
        GBC.gridwidth = 1;

        pSalida.setLayout(GBL);

        GBC.insets = new Insets(5, 10, 10, 10);
        GBC.weightx = 1; GBC.weighty = 1;
        GBC.gridx = 0; GBC.gridy = 1; pSalida.add(spResultado, GBC);
        
        pNombres.setLayout(GBL);
        GBC.anchor = GridBagConstraints.EAST;
        GBC.insets = new Insets(0, 0, 5, 10);
        GBC.weighty = 0;
        GBC.gridx = 0; GBC.gridy = 0; pNombres.add(lOwner, GBC);    
    }

    //region Configuracion
    public void setComponentConfiguration(){
        pEntrada.setBorder(tbEntrada);
        pSalida.setBorder(tbSalida);
        pNombres.setBorder(tbNombres);
        taResultado.setEditable(false);

        lTitulo.setHorizontalAlignment(JLabel.CENTER);
        lOwner.setHorizontalAlignment(JLabel.RIGHT);
        tbEntrada.setTitleJustification(TitledBorder.CENTER);
        tbSalida.setTitleJustification(TitledBorder.CENTER);
        tbNombres.setTitleJustification(TitledBorder.CENTER);

        tfMensajeOriginal.setBorder(BorderFactory.createCompoundBorder(tfMensajeOriginal.getBorder(),BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        tfClave.setBorder(BorderFactory.createCompoundBorder(tfClave.getBorder(),BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        taResultado.setBorder(BorderFactory.createCompoundBorder(taResultado.getBorder(),BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        
        bEjecutar.addActionListener(this);
        tfMensajeOriginal.addFocusListener(this);
        taResultado.addFocusListener(this);
        tfClave.addFocusListener(this);
    }

    // region Tipografía
    public void setFont(){
        lTitulo.setFont(fTitulo);
        
        tbEntrada.setTitleFont(fPanelTitulo);
        tbSalida.setTitleFont(fPanelTitulo);
        tbNombres.setTitleFont(fPanelTitulo);
        
        lMensajeOriginal.setFont(fSubTitulo);
        tfMensajeOriginal.setFont(text);

        lClave.setFont(fSubTitulo);
        tfClave.setFont(text);

        lModos.setFont(fSubTitulo);
        cmbModos.setFont(text);
       
        bEjecutar.setFont(fSubTitulo);

        taResultado.setFont(text);
        lOwner.setFont(fSubTitulo);

        UIManager.put("Button.font",fSubTitulo);
        UIManager.put("OptionPane.messageFont",text);
    }

    // region Tema 
    public void setTheme(){
        getContentPane().setBackground(cFrameBackground);
        lTitulo.setForeground(cText);

        pEntrada.setOpaque(true);
        pEntrada.setBackground(cPanelBackground);
        tbEntrada.setTitleColor(cText);
        
        lMensajeOriginal.setForeground(cSubTitle);
        tfMensajeOriginal.setForeground(cTextUnfocused); 
        tfMensajeOriginal.setBackground(cPanelBackground); 
        tfMensajeOriginal.setCaretColor(cText);

        lClave.setForeground(cSubTitle);
        tfClave.setForeground(cTextUnfocused);
        tfClave.setBackground(cPanelBackground);
        tfClave.setCaretColor(cText);

        lModos.setForeground(cSubTitle);
        cmbModos.setOpaque(false);
        cmbModos.setBackground(cPanelBackground);
        cmbModos.setForeground(cText);

        bEjecutar.setBackground(cBotonBackground);
        bEjecutar.setForeground(cText);

        pSalida.setOpaque(true);
        pSalida.setBackground(cPanelBackground);
        tbSalida.setTitleColor(cText);

        taResultado.setBackground(cPanelBackground);
        taResultado.setForeground(cTextUnfocused);

        tbNombres.setTitleColor(cSubTitle);
        pNombres.setOpaque(true);
        pNombres.setBackground(cPanelBackground);

        lOwner.setForeground(cSubTitle);   
        
        UIManager.put("OptionPane.background", new ColorUIResource(cFrameBackground));
        UIManager.put("Panel.background", new ColorUIResource(cFrameBackground));
        UIManager.put("Button.background",cBotonBackground);
        UIManager.put("Button.foreground",cText);
        UIManager.put("OptionPane.messageForeground",cText);
    }

    //region Eventos
    @Override
    public void actionPerformed(ActionEvent ae) {
        Errores = new ArrayList<>();

        String mensajeOriginal = tfMensajeOriginal.getText().trim();
        if(tfMensajeOriginal.getForeground()==cTextUnfocused) mensajeOriginal = "";
        
        String clave = tfClave.getText().trim();
        if(tfClave.getForeground()==cTextUnfocused) clave = "";

        BackEnd CG = new BackEnd(mensajeOriginal,clave);
        if(!Errores.isEmpty()){
            JOptionPane.showMessageDialog(this, Errores.get(0), "ERROR", JOptionPane.ERROR_MESSAGE);
            taResultado.setText(txtPorDefecto[1]);
            taResultado.setForeground(cTextUnfocused);
            return;
        }
        
        taResultado.setForeground(cText);
        if(cmbModos.getSelectedItem().toString().equals(modos[0])) { 
            taResultado.setText("Frase Codificada:         "+CG.getEncode(false)+"\n"+
                                "Frase Sin Codificar:      "+mensajeOriginal+"\n"+
                                "Clave de Cifrado:        "+clave);
            JOptionPane.showMessageDialog(this, "Frase cifrada correctamente.", "ÉXITO", JOptionPane.INFORMATION_MESSAGE);
        }
        else if(cmbModos.getSelectedItem().toString().equals(modos[1])) {
            taResultado.setText("Frase Decodificada:     "+CG.getEncode(true)+"\n"+
                                "Frase Sin Decodificar:  "+mensajeOriginal+"\n"+
                                "Clave de Descifrado:   "+clave);
            JOptionPane.showMessageDialog(this, "Frase descifrada correctamente.", "ÉXITO", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @Override
    public void focusGained(FocusEvent fe) {
        if(fe.getComponent()==tfMensajeOriginal && tfMensajeOriginal.getText().equals(txtPorDefecto[0])){
            tfMensajeOriginal.setText("");
            tfMensajeOriginal.setForeground(cText);
        }
        if(fe.getComponent()==tfClave && tfClave.getText().equals(txtPorDefecto[2])){
            tfClave.setText("");
            tfClave.setForeground(cText);
        }
    }

    @Override
    public void focusLost(FocusEvent fe) {
        if(fe.getComponent()==tfMensajeOriginal && tfMensajeOriginal.getText().equals("")){
            tfMensajeOriginal.setText(txtPorDefecto[0]);
            tfMensajeOriginal.setForeground(cTextUnfocused);
        }
        if(fe.getComponent()==tfClave && tfClave.getText().equals("")){
            tfClave.setText(txtPorDefecto[2]);
            tfClave.setForeground(cTextUnfocused);
        }
    }
}