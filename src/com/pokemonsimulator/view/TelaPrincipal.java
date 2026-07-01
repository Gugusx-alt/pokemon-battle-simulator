package com.pokemonsimulator.view;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Pokémon Battle Simulator");
        setSize(400, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Pokémon Battle Simulator", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(6, 1, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 40, 40, 40));

        JButton btnCadastrarTreinador = new JButton("Cadastrar Treinador");
        JButton btnCadastrarPokemon = new JButton("Cadastrar Pokémon");
        JButton btnMontarTime = new JButton("Montar Time");
        JButton btnGerenciarTimes = new JButton("Gerenciar Times (Move Tutor)");
        JButton btnIniciarBatalha = new JButton("Iniciar Batalha");
        JButton btnRanking = new JButton("Ranking");

        btnCadastrarTreinador.addActionListener(e -> new TelaCadastroTreinador().setVisible(true));
        btnCadastrarPokemon.addActionListener(e -> new TelaCadastroPokemon().setVisible(true));
        btnMontarTime.addActionListener(e -> new TelaMontarTime().setVisible(true));
        btnGerenciarTimes.addActionListener(e -> new TelaGerenciarTimes(this).setVisible(true));
        btnIniciarBatalha.addActionListener(e -> new TelaBatalha().setVisible(true));
        btnRanking.addActionListener(e -> new TelaRanking().setVisible(true));

        painelBotoes.add(btnCadastrarTreinador);
        painelBotoes.add(btnCadastrarPokemon);
        painelBotoes.add(btnMontarTime);
        painelBotoes.add(btnGerenciarTimes);
        painelBotoes.add(btnIniciarBatalha);
        painelBotoes.add(btnRanking);

        add(painelBotoes, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
