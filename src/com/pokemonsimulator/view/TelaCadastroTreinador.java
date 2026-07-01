package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.TreinadorController;
import com.pokemonsimulator.exception.RegraNegocioException;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroTreinador extends JFrame {

    private final TreinadorController controller = new TreinadorController();
    private JTextField campoNome;

    public TelaCadastroTreinador() {
        setTitle("Cadastrar Treinador");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JPanel painelNome = new JPanel();
        painelNome.add(new JLabel("Nome do treinador:"));
        campoNome = new JTextField(20);
        painelNome.add(campoNome);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());

        add(new JLabel(" ")); 
        add(painelNome);
        add(btnSalvar);
    }

    private void salvar() {
        try {
            controller.cadastrar(campoNome.getText());
            JOptionPane.showMessageDialog(this, "Treinador cadastrado com sucesso!");
            campoNome.setText("");
        } catch (RegraNegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
}
