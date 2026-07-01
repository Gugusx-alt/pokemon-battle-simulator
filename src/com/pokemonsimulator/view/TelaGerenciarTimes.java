package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.TimeController;
import com.pokemonsimulator.controller.TreinadorController;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.Time;
import com.pokemonsimulator.model.Treinador;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaGerenciarTimes extends JDialog {

    // Cores Game Boy
    private static final Color GB_GREEN_DARK = new Color(15, 56, 15);
    private static final Color GB_GREEN_MEDIUM = new Color(48, 98, 48);
    private static final Color GB_GREEN_LIGHT = new Color(139, 172, 15);
    private static final Color GB_GREEN_PALE = new Color(155, 188, 15);

    private final TimeController timeController = new TimeController();
    private final TreinadorController treinadorController = new TreinadorController();

    private JComboBox<String> comboTimes;
    private JPanel painelPokemons;
    private Time timeSelecionado;
    private JLabel lblStatus;

    public TelaGerenciarTimes(JFrame parent) {
        super(parent, "Gerenciar Times - Move Tutor", true);
        setSize(700, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(GB_GREEN_PALE);

        add(criarPainelSelecao(), BorderLayout.NORTH);
        add(criarPainelPokemons(), BorderLayout.CENTER);
        add(criarPainelStatus(), BorderLayout.SOUTH);

        carregarTimes();
    }

    private JPanel criarPainelSelecao() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        painel.setBackground(GB_GREEN_LIGHT);

        JLabel lblTitulo = new JLabel("SELECIONE UM TIME", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 18));
        lblTitulo.setForeground(GB_GREEN_DARK);
        painel.add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCombo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        painelCombo.setBackground(GB_GREEN_LIGHT);

        comboTimes = new JComboBox<>();
        comboTimes.setPreferredSize(new Dimension(400, 30));
        comboTimes.setFont(new Font("Courier New", Font.BOLD, 14));
        comboTimes.setBackground(GB_GREEN_PALE);
        comboTimes.setForeground(GB_GREEN_DARK);
        comboTimes.addActionListener(e -> selecionarTime());

        painelCombo.add(new JLabel("Time:"));
        painelCombo.add(comboTimes);
        painel.add(painelCombo, BorderLayout.CENTER);

        return painel;
    }

    private JScrollPane criarPainelPokemons() {
        painelPokemons = new JPanel();
        painelPokemons.setLayout(new BoxLayout(painelPokemons, BoxLayout.Y_AXIS));
        painelPokemons.setBackground(GB_GREEN_PALE);
        painelPokemons.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(painelPokemons);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 2),
            "Pokemons do Time", TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Courier New", Font.BOLD, 14), GB_GREEN_DARK));
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.getViewport().setBackground(GB_GREEN_PALE);

        return scroll;
    }

    private JPanel criarPainelStatus() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(GB_GREEN_LIGHT);
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblStatus = new JLabel("Selecione um time para gerenciar os ataques", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Courier New", Font.BOLD, 12));
        lblStatus.setForeground(GB_GREEN_DARK);
        painel.add(lblStatus, BorderLayout.CENTER);

        JButton btnFechar = new JButton("Fechar");
        btnFechar.setFont(new Font("Courier New", Font.BOLD, 14));
        btnFechar.setBackground(GB_GREEN_DARK);
        btnFechar.setForeground(GB_GREEN_PALE);
        btnFechar.addActionListener(e -> dispose());
        painel.add(btnFechar, BorderLayout.EAST);

        return painel;
    }

    private void carregarTimes() {
        comboTimes.removeAllItems();
        comboTimes.addItem("-- Selecione um time --");

        List<Treinador> treinadores = treinadorController.listarTodos();
        for (Treinador t : treinadores) {
            List<Time> times = timeController.listarPorTreinador(t.getId());
            for (Time time : times) {
                String item = time.getNomeTime() + " (Treinador: " + t.getNome() + ", ID: " + time.getId() + ")";
                comboTimes.addItem(item);
            }
        }
    }

    private void selecionarTime() {
        String selecionado = (String) comboTimes.getSelectedItem();
        if (selecionado == null || selecionado.startsWith("--")) {
            painelPokemons.removeAll();
            painelPokemons.revalidate();
            painelPokemons.repaint();
            lblStatus.setText("Selecione um time para gerenciar os ataques");
            return;
        }

        // Extrair ID do time
        int timeId = extrairId(selecionado);

        timeSelecionado = timeController.buscarPorId(timeId);
        if (timeSelecionado != null) {
            mostrarPokemonsDoTime();
            lblStatus.setText("Time: " + timeSelecionado.getNomeTime() + " | Clique em 'Editar Ataques' para modificar os moves");
        }
    }

    private int extrairId(String texto) {
        int start = texto.lastIndexOf("ID: ") + 4;
        int end = texto.lastIndexOf(")");
        return Integer.parseInt(texto.substring(start, end));
    }

    private void mostrarPokemonsDoTime() {
        painelPokemons.removeAll();

        if (timeSelecionado == null || timeSelecionado.getPokemons().isEmpty()) {
            JLabel lblVazio = new JLabel("Nenhum Pokemon neste time", SwingConstants.CENTER);
            lblVazio.setFont(new Font("Courier New", Font.BOLD, 14));
            lblVazio.setForeground(GB_GREEN_DARK);
            painelPokemons.add(lblVazio);
        } else {
            for (Pokemon p : timeSelecionado.getPokemons()) {
                JPanel painelPokemon = criarPainelPokemon(p);
                painelPokemons.add(painelPokemon);
                painelPokemons.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        painelPokemons.revalidate();
        painelPokemons.repaint();
    }

    private JPanel criarPainelPokemon(Pokemon p) {
        JPanel painel = new JPanel(new BorderLayout(10, 5));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        painel.setBackground(GB_GREEN_LIGHT);
        painel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

        // Sprite (emoji como fallback)
        JLabel lblSprite = new JLabel(p.getSprite(), SwingConstants.CENTER);
        lblSprite.setPreferredSize(new Dimension(100, 100));
        lblSprite.setFont(new Font("Segoe UI Emoji", Font.BOLD, 48));
        lblSprite.setForeground(GB_GREEN_DARK);
        painel.add(lblSprite, BorderLayout.WEST);

        // Info
        JPanel infoPanel = new JPanel(new GridLayout(4, 1, 2, 2));
        infoPanel.setBackground(GB_GREEN_LIGHT);

        JLabel lblNome = new JLabel(String.format("<html><b>#%d %s</b></html>", p.getPokedexNumber(), p.getNome()));
        lblNome.setFont(new Font("Courier New", Font.BOLD, 14));
        lblNome.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblNome);

        JLabel lblTipo = new JLabel("Tipo: " + p.getTipoFormatado());
        lblTipo.setFont(new Font("Courier New", Font.PLAIN, 12));
        lblTipo.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblTipo);

        JLabel lblStats = new JLabel(String.format("HP:%d ATK:%d DEF:%d SPD:%d", 
            p.getHpMaximo(), p.getAtaque(), p.getDefesa(), p.getVelocidade()));
        lblStats.setFont(new Font("Courier New", Font.PLAIN, 11));
        lblStats.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblStats);

        // Ataques atuais
        StringBuilder ataquesStr = new StringBuilder("Moves: ");
        if (p.getAtaques().isEmpty()) {
            ataquesStr.append("Nenhum (use Move Tutor)");
        } else {
            for (int i = 0; i < p.getAtaques().size(); i++) {
                if (i > 0) ataquesStr.append(", ");
                ataquesStr.append(p.getAtaques().get(i).getNome());
            }
        }
        JLabel lblAtaques = new JLabel(ataquesStr.toString());
        lblAtaques.setFont(new Font("Courier New", Font.ITALIC, 11));
        lblAtaques.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblAtaques);

        painel.add(infoPanel, BorderLayout.CENTER);

        // Botao Editar Ataques
        JButton btnEditar = new JButton("Editar Ataques");
        btnEditar.setFont(new Font("Courier New", Font.BOLD, 12));
        btnEditar.setBackground(GB_GREEN_DARK);
        btnEditar.setForeground(GB_GREEN_PALE);
        btnEditar.setBorder(BorderFactory.createLineBorder(GB_GREEN_MEDIUM, 2));
        btnEditar.addActionListener(e -> abrirMoveTutor(p));
        painel.add(btnEditar, BorderLayout.EAST);

        return painel;
    }

    private void abrirMoveTutor(Pokemon pokemon) {
        TelaMoveTutor moveTutor = new TelaMoveTutor(this, pokemon);
        moveTutor.setVisible(true);

        if (moveTutor.isConfirmado()) {
            List<Ataque> novosAtaques = moveTutor.getAtaquesSelecionados();

            // Atualizar os ataques do Pokemon no banco
            try {
                timeController.atualizarAtaquesDoPokemon(pokemon.getId(), novosAtaques);

                // Atualizar o Pokemon na memoria
                pokemon.getAtaques().clear();
                for (Ataque a : novosAtaques) {
                    pokemon.adicionarAtaque(a);
                }

                lblStatus.setText("Ataques de " + pokemon.getNome() + " atualizados com sucesso!");
                lblStatus.setForeground(GB_GREEN_DARK);

                // Recarregar a lista
                mostrarPokemonsDoTime();

            } catch (SQLException e) {
                lblStatus.setText("Erro ao salvar ataques: " + e.getMessage());
                lblStatus.setForeground(Color.RED);
            }
        }
    }
}
