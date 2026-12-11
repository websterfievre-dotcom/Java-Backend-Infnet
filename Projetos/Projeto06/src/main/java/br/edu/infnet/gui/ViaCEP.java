package br.edu.infnet.gui;

import br.edu.infnet.domain.Endereco;
import br.edu.infnet.infra.CepBroker;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ViaCEP extends JFrame {
    private JPanel contentPane;
    private JLabel lblCep;
    private JTextField txtCep;
    private JLabel lblLogradouro;
    private JLabel lblComplemento;
    private JTextField txtLogradouro;
    private JTextField txtComplemento;
    private JLabel lblBairro;
    private JTextField txtBairro;
    private JLabel lblUf;
    private JTextField txtUf;
    private JButton btnBusca;

    public ViaCEP() {
        setTitle("ViaCEP - Obter Endereço");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setSize(400, 200);
        btnBusca.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    CepBroker broker = new CepBroker();
                    Endereco endereco = broker.obterEndereco(txtCep.getText());
                    txtBairro.setText(endereco.getBairro());
                    txtComplemento.setText(endereco.getComplemento());
                    txtLogradouro.setText(endereco.getLogradouro());
                    txtUf.setText(endereco.getUf());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(contentPane, ex.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new ViaCEP();
    }
}
