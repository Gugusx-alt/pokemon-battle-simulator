package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.RankingController;
import com.pokemonsimulator.model.Batalha;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class TelaRanking extends JFrame {

    private final RankingController controller = new RankingController();
    private final JTabbedPane abas = new JTabbedPane();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TelaRanking() {
        setTitle("Ranking e Histórico de Batalhas");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        abas.addTab("Ranking", criarPainelRanking());
        abas.addTab("Histórico Geral", criarPainelHistorico(controller.listarHistorico()));
        add(abas);
    }

    private JPanel criarPainelRanking() {
        JPanel painel = new JPanel(new BorderLayout());
        
        String[] colunas = {"Posição", "Treinador", "Batalhas", "Vitórias", "Derrotas", "Win Rate"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        var ranking = controller.gerarRanking();
        int pos = 1;
        for (var entry : ranking) {
            model.addRow(new Object[]{
                pos++,
                entry.getNomeTreinador(),
                entry.getTotalBatalhas(),
                entry.getVitorias(),
                entry.getDerrotas(),
                entry.getWinRateFormatado()
            });
        }

        JTable tabela = new JTable(model);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Botão para ver histórico do treinador selecionado
        JButton btnVerHistorico = new JButton("Ver Histórico do Selecionado");
        btnVerHistorico.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row >= 0) {
                String nome = (String) model.getValueAt(row, 1);
                // Aqui você buscaria o ID pelo nome - simplificando
                JOptionPane.showMessageDialog(this, 
                    "Funcionalidade: filtrar histórico por treinador \"" + nome + "\"");
            }
        });

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(btnVerHistorico);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelHistorico(java.util.List<Batalha> batalhas) {
        JPanel painel = new JPanel(new BorderLayout());

        String[] colunas = {"Data", "Treinador 1", "Treinador 2", "Resultado"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        for (Batalha b : batalhas) {
            model.addRow(new Object[]{
                b.getDataBatalha().format(fmt),
                b.getTreinador1Nome(),
                b.getTreinador2Nome(),
                b.getResultado()
            });
        }

        JTable tabela = new JTable(model);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        return painel;
    }
}