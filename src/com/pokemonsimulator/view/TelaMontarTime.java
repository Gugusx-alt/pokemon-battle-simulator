package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.PokemonController;
import com.pokemonsimulator.controller.TimeController;
import com.pokemonsimulator.controller.TreinadorController;
import com.pokemonsimulator.exception.RegraNegocioException;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.Treinador;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaMontarTime extends JFrame {

    private final TreinadorController treinadorController = new TreinadorController();
    private final PokemonController pokemonController = new PokemonController();
    private final TimeController timeController = new TimeController();

    private JComboBox<Treinador> comboTreinador;
    private JTextField campoNomeTime;
    private JList<Pokemon> listaPokemons;

    public TelaMontarTime() {
        setTitle("Montar Time");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(criarPainelTopo(), BorderLayout.NORTH);
        add(criarPainelLista(), BorderLayout.CENTER);
        add(criarPainelBotao(), BorderLayout.SOUTH);

        carregarTreinadores();
        carregarPokemons();
    }

    private JPanel criarPainelTopo() {
        JPanel painel = new JPanel(new GridLayout(2, 2, 5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        comboTreinador = new JComboBox<>();
        campoNomeTime = new JTextField();

        painel.add(new JLabel("Treinador:"));
        painel.add(comboTreinador);
        painel.add(new JLabel("Nome do time:"));
        painel.add(campoNomeTime);

        return painel;
    }

    private JPanel criarPainelLista() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createTitledBorder("Selecione de 1 a 6 Pokémon (Ctrl+clique para múltiplos)"));

        listaPokemons = new JList<>();
        listaPokemons.setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        painel.add(new JScrollPane(listaPokemons), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelBotao() {
        JPanel painel = new JPanel();
        JButton btnSalvar = new JButton("Salvar Time");
        btnSalvar.addActionListener(e -> salvar());
        painel.add(btnSalvar);
        return painel;
    }

    private void carregarTreinadores() {
        List<Treinador> treinadores = treinadorController.listarTodos();
        DefaultComboBoxModel<Treinador> modelo = new DefaultComboBoxModel<>();
        for (Treinador t : treinadores) {
            modelo.addElement(t);
        }
        comboTreinador.setModel(modelo);
    }

    private void carregarPokemons() {
        List<Pokemon> pokemons = pokemonController.listarTodos();
        DefaultListModel<Pokemon> modelo = new DefaultListModel<>();
        for (Pokemon p : pokemons) {
            modelo.addElement(p);
        }
        listaPokemons.setModel(modelo);
    }

    private void salvar() {
        Treinador treinador = (Treinador) comboTreinador.getSelectedItem();
        if (treinador == null) {
            JOptionPane.showMessageDialog(this, "Cadastre um treinador antes de montar um time.");
            return;
        }

        List<Pokemon> selecionados = listaPokemons.getSelectedValuesList();

        try {
            timeController.criarTime(treinador.getId(), campoNomeTime.getText(), selecionados);
            JOptionPane.showMessageDialog(this, "Time salvo com sucesso!");
            campoNomeTime.setText("");
            listaPokemons.clearSelection();
        } catch (RegraNegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
}