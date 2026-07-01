package com.pokemonsimulator.view;

import com.pokemonsimulator.dao.AtaqueDAO;
import com.pokemonsimulator.dao.AtaqueDAOImpl;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.TipoPokemon;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TelaMoveTutor extends JDialog {

    // Cores estilo Game Boy
    private static final Color GB_GREEN_DARK = new Color(15, 56, 15);
    private static final Color GB_GREEN_MEDIUM = new Color(48, 98, 48);
    private static final Color GB_GREEN_LIGHT = new Color(139, 172, 15);
    private static final Color GB_GREEN_PALE = new Color(155, 188, 15);

    private final AtaqueDAO ataqueDAO = new AtaqueDAOImpl();
    private final Pokemon pokemon;
    private final List<Ataque> ataquesDisponiveis = new ArrayList<>();
    private final List<JCheckBox> checkBoxes = new ArrayList<>();
    private final List<Ataque> ataquesSelecionados = new ArrayList<>();

    private boolean confirmado = false;
    private JPanel painelListaAtaques;
    private JButton btnConfirmar;
    private JLabel lblSprite;

    // Construtor que aceita JDialog (para TelaGerenciarTimes)
    public TelaMoveTutor(JDialog parent, Pokemon pokemon) {
        super(parent, "Move Tutor - " + pokemon.getNome(), true);
        this.pokemon = pokemon;
        initUI();
    }

    // Construtor que aceita JFrame (para compatibilidade retroativa)
    public TelaMoveTutor(JFrame parent, Pokemon pokemon) {
        super(parent, "Move Tutor - " + pokemon.getNome(), true);
        this.pokemon = pokemon;
        initUI();
    }

    private void initUI() {
        setSize(550, 700);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(GB_GREEN_PALE);

        add(criarPainelInfo(), BorderLayout.NORTH);
        add(criarPainelAtaques(), BorderLayout.CENTER);
        add(criarPainelBotoes(), BorderLayout.SOUTH);

        carregarAtaques();
    }

    private JPanel criarPainelInfo() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        painel.setBackground(GB_GREEN_LIGHT);

        // Sprite do Pokemon (emoji como fallback)
        lblSprite = new JLabel(pokemon.getSprite(), SwingConstants.CENTER);
        lblSprite.setPreferredSize(new Dimension(120, 120));
        lblSprite.setFont(new Font("Segoe UI Emoji", Font.BOLD, 64));
        lblSprite.setForeground(GB_GREEN_DARK);
        painel.add(lblSprite, BorderLayout.WEST);

        // Info do Pokemon
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        infoPanel.setBackground(GB_GREEN_LIGHT);

        JLabel lblPokemon = new JLabel(
            String.format("<html><center><b>%s</b><br>Tipo: %s</center></html>", 
                pokemon.getNome(), pokemon.getTipoFormatado()), 
            SwingConstants.CENTER);
        lblPokemon.setFont(new Font("Courier New", Font.BOLD, 16));
        lblPokemon.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblPokemon);

        JLabel lblRegra = new JLabel(
            String.format("<html><center>Pode aprender ataques do tipo:<br>%s + NORMAL</center></html>", 
                pokemon.getTipoFormatado()), 
            SwingConstants.CENTER);
        lblRegra.setFont(new Font("Courier New", Font.ITALIC, 12));
        lblRegra.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblRegra);

        JLabel lblInstrucao = new JLabel(
            "Selecione exatamente 4 ataques", 
            SwingConstants.CENTER);
        lblInstrucao.setFont(new Font("Courier New", Font.BOLD, 14));
        lblInstrucao.setForeground(GB_GREEN_DARK);
        infoPanel.add(lblInstrucao);

        painel.add(infoPanel, BorderLayout.CENTER);

        return painel;
    }

    private JScrollPane criarPainelAtaques() {
        painelListaAtaques = new JPanel();
        painelListaAtaques.setLayout(new BoxLayout(painelListaAtaques, BoxLayout.Y_AXIS));
        painelListaAtaques.setBackground(GB_GREEN_PALE);
        painelListaAtaques.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JScrollPane scroll = new JScrollPane(painelListaAtaques);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 2),
            "Ataques Disponiveis", TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Courier New", Font.BOLD, 14), GB_GREEN_DARK));
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(GB_GREEN_PALE);

        return scroll;
    }

    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painel.setBackground(GB_GREEN_PALE);

        btnConfirmar = new JButton("Confirmar (0/4)");
        btnConfirmar.setFont(new Font("Courier New", Font.BOLD, 14));
        btnConfirmar.setBackground(GB_GREEN_MEDIUM);
        btnConfirmar.setForeground(GB_GREEN_PALE);
        btnConfirmar.setBorder(BorderFactory.createLineBorder(GB_GREEN_DARK, 2));
        btnConfirmar.setEnabled(false);
        btnConfirmar.addActionListener(e -> confirmar());

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Courier New", Font.BOLD, 14));
        btnCancelar.setBackground(GB_GREEN_MEDIUM);
        btnCancelar.setForeground(GB_GREEN_PALE);
        btnCancelar.setBorder(BorderFactory.createLineBorder(GB_GREEN_DARK, 2));
        btnCancelar.addActionListener(e -> dispose());

        painel.add(btnConfirmar);
        painel.add(btnCancelar);

        return painel;
    }

    private void carregarAtaques() {
        try {
            // Carregar ataques do tipo1, tipo2 e NORMAL
            List<Ataque> ataques = ataqueDAO.listarCompativeis(pokemon.getTipo());
            ataquesDisponiveis.addAll(ataques);

            // Se tiver tipo2, carregar ataques desse tipo tambem
            if (pokemon.getTipo2() != null) {
                List<Ataque> ataquesTipo2 = ataqueDAO.listarCompativeis(pokemon.getTipo2());
                for (Ataque a : ataquesTipo2) {
                    // Evitar duplicatas
                    boolean jaExiste = ataquesDisponiveis.stream()
                        .anyMatch(existente -> existente.getNome().equals(a.getNome()));
                    if (!jaExiste) {
                        ataquesDisponiveis.add(a);
                    }
                }
            }

            // Carregar ataques NORMAL tambem
            List<Ataque> ataquesNormal = ataqueDAO.listarCompativeis(TipoPokemon.NORMAL);
            for (Ataque a : ataquesNormal) {
                boolean jaExiste = ataquesDisponiveis.stream()
                    .anyMatch(existente -> existente.getNome().equals(a.getNome()));
                if (!jaExiste) {
                    ataquesDisponiveis.add(a);
                }
            }

            for (Ataque a : ataquesDisponiveis) {
                JPanel painelAtaque = criarPainelAtaque(a);
                painelListaAtaques.add(painelAtaque);
                painelListaAtaques.add(Box.createRigidArea(new Dimension(0, 5)));
            }

            painelListaAtaques.revalidate();
            painelListaAtaques.repaint();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar ataques: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel criarPainelAtaque(Ataque a) {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(getColorByType(a.getTipo()), 2),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        painel.setBackground(new Color(245, 245, 245));
        painel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JCheckBox check = new JCheckBox(String.format(
            "<html><b>%s</b> [%s] | Poder: %d | Prec: %d%% | PP: %d | <i>%s</i></html>", 
            a.getNome(), a.getTipo(), a.getPoder(), a.getPrecisao(), a.getPp(), a.getCategoria()));
        check.setFont(new Font("Courier New", Font.PLAIN, 11));
        check.setBackground(new Color(245, 245, 245));
        check.setForeground(GB_GREEN_DARK);
        check.addActionListener(e -> atualizarSelecao());

        checkBoxes.add(check);
        painel.add(check, BorderLayout.CENTER);

        return painel;
    }

    private void atualizarSelecao() {
        ataquesSelecionados.clear();
        for (int i = 0; i < checkBoxes.size(); i++) {
            if (checkBoxes.get(i).isSelected()) {
                ataquesSelecionados.add(ataquesDisponiveis.get(i));
            }
        }

        int count = ataquesSelecionados.size();
        btnConfirmar.setText("Confirmar (" + count + "/4)");
        btnConfirmar.setEnabled(count == 4);

        if (count == 4) {
            btnConfirmar.setBackground(GB_GREEN_DARK);
        } else if (count > 4) {
            btnConfirmar.setBackground(new Color(180, 50, 50));
            btnConfirmar.setEnabled(false);
        } else {
            btnConfirmar.setBackground(GB_GREEN_MEDIUM);
        }

        if (count > 4) {
            JOptionPane.showMessageDialog(this, 
                "Voce so pode selecionar 4 ataques! Desmarque um antes de continuar.", 
                "Limite excedido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void confirmar() {
        if (ataquesSelecionados.size() != 4) {
            JOptionPane.showMessageDialog(this, 
                "Selecione exatamente 4 ataques!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        confirmado = true;
        dispose();
    }

    public List<Ataque> getAtaquesSelecionados() {
        return confirmado ? new ArrayList<>(ataquesSelecionados) : new ArrayList<>();
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    private Color getColorByType(TipoPokemon tipo) {
        switch (tipo) {
            case FOGO: return new Color(255, 87, 34);
            case AGUA: return new Color(33, 150, 243);
            case ELETRICO: return new Color(255, 193, 7);
            case PLANTA: return new Color(76, 175, 80);
            case GELO: return new Color(3, 169, 244);
            case LUTADOR: return new Color(121, 85, 72);
            case VENENO: return new Color(156, 39, 176);
            case TERRESTRE: return new Color(121, 85, 72);
            case VOADOR: return new Color(156, 39, 176);
            case PSIQUICO: return new Color(233, 30, 99);
            case INSETO: return new Color(139, 195, 74);
            case PEDRA: return new Color(121, 85, 72);
            case FANTASMA: return new Color(103, 58, 183);
            case DRAGAO: return new Color(63, 81, 181);
            case NOTURNO: return new Color(66, 66, 66);
            case METAL: return new Color(96, 125, 139);
            case FADA: return new Color(236, 64, 122);
            default: return GB_GREEN_DARK;
        }
    }
}
