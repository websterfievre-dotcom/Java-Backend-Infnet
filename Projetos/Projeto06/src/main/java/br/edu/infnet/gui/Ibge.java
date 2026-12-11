package br.edu.infnet.gui;

import javax.swing.*;

public class Ibge extends JFrame {
    private JPanel pnlMain;
    private JLabel lblUf;
    private JComboBox lstUfs;
    private JLabel lblMunicipios;
    private JList list1;

    public Ibge() {
        setTitle("UFs e Municípios");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setContentPane(pnlMain);
        setVisible(true);
        lstUfs.addItem("Rio de Janeiro");
        lstUfs.addItem("São Paulo");
        lstUfs.addItem("Paraná");
    }

    public static void main(String[] args) {
        new Ibge();
    }
}
