package com.pokemonsimulator.controller;

import com.pokemonsimulator.dao.BatalhaDAO;
import com.pokemonsimulator.dao.BatalhaDAOImpl;
import com.pokemonsimulator.dao.TreinadorDAO;
import com.pokemonsimulator.dao.TreinadorDAOImpl;
import com.pokemonsimulator.model.Batalha;
import com.pokemonsimulator.model.Treinador;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankingController {

    private final BatalhaDAO batalhaDAO = new BatalhaDAOImpl();
    private final TreinadorDAO treinadorDAO = new TreinadorDAOImpl();

    public List<RankingEntry> gerarRanking() {
        List<RankingEntry> ranking = new ArrayList<>();
        try {
            List<Treinador> treinadores = treinadorDAO.listar();
            for (Treinador t : treinadores) {
                int total = batalhaDAO.contarBatalhas(t.getId());
                int vitorias = batalhaDAO.contarVitorias(t.getId());
                int derrotas = total - vitorias;
                double winRate = total > 0 ? (vitorias * 100.0 / total) : 0.0;
                ranking.add(new RankingEntry(t.getNome(), total, vitorias, derrotas, winRate));
            }
            // CORRIGIDO: getWinRate() em vez de winRate
            ranking.sort(Comparator.comparingDouble(RankingEntry::getWinRate).reversed());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao gerar ranking: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return ranking;
    }

    public List<Batalha> listarHistorico() {
        try {
            return batalhaDAO.listarTodos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao carregar histórico: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return new ArrayList<>();
        }
    }

    public List<Batalha> listarHistoricoPorTreinador(int treinadorId) {
        try {
            return batalhaDAO.listarPorTreinador(treinadorId);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao carregar histórico: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return new ArrayList<>();
        }
    }

    public static class RankingEntry {
        private final String nomeTreinador;
        private final int totalBatalhas;
        private final int vitorias;
        private final int derrotas;
        private final double winRate;

        public RankingEntry(String nomeTreinador, int totalBatalhas, int vitorias, int derrotas, double winRate) {
            this.nomeTreinador = nomeTreinador;
            this.totalBatalhas = totalBatalhas;
            this.vitorias = vitorias;
            this.derrotas = derrotas;
            this.winRate = winRate;
        }

        public String getNomeTreinador() { return nomeTreinador; }
        public int getTotalBatalhas() { return totalBatalhas; }
        public int getVitorias() { return vitorias; }
        public int getDerrotas() { return derrotas; }
        public double getWinRate() { return winRate; }
        public String getWinRateFormatado() { return String.format("%.1f%%", winRate); }
    }
}