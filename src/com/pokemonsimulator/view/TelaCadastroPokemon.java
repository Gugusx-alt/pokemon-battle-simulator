package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.PokemonController;
import com.pokemonsimulator.exception.RegraNegocioException;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.TipoPokemon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaCadastroPokemon extends JFrame {

    private final PokemonController controller = new PokemonController();

    private JTextField campoNome;
    private JComboBox<TipoPokemon> comboTipo;
    private JTextField campoHp;
    private JTextField campoAtaque;
    private JTextField campoDefesa;
    private JTextField campoVelocidade;

    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaCadastroPokemon() {
        setTitle("Cadastrar Pokemon");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(criarPainelFormulario(), BorderLayout.NORTH);
        add(criarPainelTabela(), BorderLayout.CENTER);

        carregarTabela();
    }

    private JPanel criarPainelFormulario() {
        JPanel painel = new JPanel(new GridLayout(7, 2, 5, 5));
        painel.setBorder(BorderFactory.createTitledBorder("Novo Pokemon"));

        campoNome = new JTextField();
        comboTipo = new JComboBox<>(TipoPokemon.values());
        campoHp = new JTextField();
        campoAtaque = new JTextField();
        campoDefesa = new JTextField();
        campoVelocidade = new JTextField();

        painel.add(new JLabel("Nome:"));
        painel.add(campoNome);
        painel.add(new JLabel("Tipo:"));
        painel.add(comboTipo);
        painel.add(new JLabel("HP:"));
        painel.add(campoHp);
        painel.add(new JLabel("Ataque:"));
        painel.add(campoAtaque);
        painel.add(new JLabel("Defesa:"));
        painel.add(campoDefesa);
        painel.add(new JLabel("Velocidade:"));
        painel.add(campoVelocidade);

        JButton btnSalvar = new JButton("Salvar Pokemon");
        btnSalvar.addActionListener(e -> salvar());

        JPanel painelExterno = new JPanel(new BorderLayout());
        painelExterno.add(painel, BorderLayout.CENTER);
        painelExterno.add(btnSalvar, BorderLayout.SOUTH);
        return painelExterno;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createTitledBorder("Pokemon cadastrados"));

        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Tipo", "HP", "Ataque", "Defesa", "Velocidade", "Ataques"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);

        JButton btnExcluir = new JButton("Excluir selecionado");
        btnExcluir.addActionListener(e -> excluirSelecionado());

        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(btnExcluir, BorderLayout.SOUTH);
        return painel;
    }

    private void salvar() {
        try {
            String nome = campoNome.getText();
            TipoPokemon tipo = (TipoPokemon) comboTipo.getSelectedItem();
            int hp = parseInteiro(campoHp.getText(), "HP");
            int ataque = parseInteiro(campoAtaque.getText(), "Ataque");
            int defesa = parseInteiro(campoDefesa.getText(), "Defesa");
            int velocidade = parseInteiro(campoVelocidade.getText(), "Velocidade");

            // Criar Pokemon temporario para o Move Tutor
            Pokemon pokemonTemp = new com.pokemonsimulator.model.PokemonGenerico(nome, tipo, hp, ataque, defesa, velocidade);

            // Abrir Move Tutor
            TelaMoveTutor moveTutor = new TelaMoveTutor(this, pokemonTemp);
            moveTutor.setVisible(true);

            if (!moveTutor.isConfirmado()) {
                JOptionPane.showMessageDialog(this, "Cadastro cancelado. Selecione 4 ataques para continuar.");
                return;
            }

            List<Ataque> ataques = moveTutor.getAtaquesSelecionados();

            controller.cadastrar(nome, tipo, hp, ataque, defesa, velocidade, ataques);

            JOptionPane.showMessageDialog(this, "Pokemon cadastrado com sucesso!");
            limparFormulario();
            carregarTabela();
        } catch (RegraNegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private int parseInteiro(String texto, String campo) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Campo \"" + campo + "\" deve ser um numero inteiro valido.");
        }
    }

    private void excluirSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um Pokemon na tabela primeiro.");
            return;
        }

        int id = (int) modeloTabela.getValueAt(linha, 0);
        String nome = (String) modeloTabela.getValueAt(linha, 1);

        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Excluir " + nome + "?", "Confirmar exclusao", JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            controller.excluir(id);
            carregarTabela();
        }
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Pokemon> pokemons = controller.listarTodos();
        for (Pokemon p : pokemons) {
            String ataquesStr = p.getAtaques().isEmpty() ? "Nenhum" : 
                p.getAtaques().get(0).getNome() + " +" + (p.getAtaques().size() - 1) + "";

            modeloTabela.addRow(new Object[]{
                    p.getId(), p.getNome(), p.getTipo(), p.getHpMaximo(), 
                    p.getAtaque(), p.getDefesa(), p.getVelocidade(), ataquesStr
            });
        }
    }

    private void limparFormulario() {
        campoNome.setText("");
        campoHp.setText("");
        campoAtaque.setText("");
        campoDefesa.setText("");
        campoVelocidade.setText("");
    }
}