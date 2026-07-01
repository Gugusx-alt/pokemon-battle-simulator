package com.pokemonsimulator.view;

import com.pokemonsimulator.controller.BatalhaController;
import com.pokemonsimulator.controller.TimeController;
import com.pokemonsimulator.controller.TreinadorController;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Batalha;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.Time;
import com.pokemonsimulator.model.Treinador;
import com.pokemonsimulator.model.TipoPokemon;
import com.pokemonsimulator.util.TypeEffectiveness;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class TelaBatalha extends JFrame {

    private final TreinadorController treinadorController = new TreinadorController();
    private final TimeController timeController = new TimeController();
    private final BatalhaController batalhaController = new BatalhaController();

    private Map<Integer, Treinador> mapaTreinadores;
    private JComboBox<String> comboTreinador1;
    private JComboBox<String> comboTreinador2;
    private JComboBox<Time> comboTime1;
    private JComboBox<Time> comboTime2;
    private JButton btnIniciar;

    private JPanel painelBatalha;
    private JLabel lblSprite1;
    private JLabel lblSprite2;
    private JLabel lblInfo1;
    private JLabel lblInfo2;
    private JProgressBar barHp1;
    private JProgressBar barHp2;
    private JButton[] btnAtaques = new JButton[4];
    private JTextArea txtLog;
    private JLabel lblTurno;
    private JLabel lblVencedor;

    private Batalha batalhaAtual;
    private Time time1;
    private Time time2;
    private Pokemon ativo1;
    private Pokemon ativo2;
    private int turno;
    private boolean batalhaEmAndamento;
    private boolean vezJogador1;

    // Cores estilo Game Boy
    private static final Color GB_GREEN_DARK = new Color(15, 56, 15);
    private static final Color GB_GREEN_MEDIUM = new Color(48, 98, 48);
    private static final Color GB_GREEN_LIGHT = new Color(139, 172, 15);
    private static final Color GB_GREEN_PALE = new Color(155, 188, 15);

    public TelaBatalha() {
        setTitle("Pokemon Battle Simulator - Game Boy Edition");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel painelNorte = new JPanel(new BorderLayout());
        painelNorte.add(criarPainelSelecao(), BorderLayout.CENTER);
        add(painelNorte, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, criarPainelBatalhaGB(), criarPainelLog());
        split.setDividerLocation(520);
        add(split, BorderLayout.CENTER);

        atualizarListaTreinadores();
    }

    private JPanel criarPainelSelecao() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Selecao de Treinadores e Times"));
        painel.setBackground(GB_GREEN_PALE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        painel.add(new JLabel("Treinador 1:"), gbc);
        gbc.gridx = 1;
        comboTreinador1 = new JComboBox<>();
        comboTreinador1.setPreferredSize(new Dimension(200, 25));
        comboTreinador1.addActionListener(e -> atualizarTimesCombo(comboTreinador1, comboTime1));
        painel.add(comboTreinador1, gbc);

        gbc.gridx = 2;
        painel.add(new JLabel("Time 1:"), gbc);
        gbc.gridx = 3;
        comboTime1 = new JComboBox<>();
        comboTime1.setPreferredSize(new Dimension(200, 25));
        painel.add(comboTime1, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        painel.add(new JLabel("Treinador 2:"), gbc);
        gbc.gridx = 1;
        comboTreinador2 = new JComboBox<>();
        comboTreinador2.setPreferredSize(new Dimension(200, 25));
        comboTreinador2.addActionListener(e -> atualizarTimesCombo(comboTreinador2, comboTime2));
        painel.add(comboTreinador2, gbc);

        gbc.gridx = 2;
        painel.add(new JLabel("Time 2:"), gbc);
        gbc.gridx = 3;
        comboTime2 = new JComboBox<>();
        comboTime2.setPreferredSize(new Dimension(200, 25));
        painel.add(comboTime2, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        btnIniciar = new JButton("INICIAR BATALHA");
        btnIniciar.setFont(new Font("Courier New", Font.BOLD, 16));
        btnIniciar.setBackground(GB_GREEN_DARK);
        btnIniciar.setForeground(GB_GREEN_PALE);
        btnIniciar.setFocusPainted(false);
        btnIniciar.addActionListener(e -> iniciarBatalha());
        painel.add(btnIniciar, gbc);

        return painel;
    }

    private JPanel criarPainelBatalhaGB() {
        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelPrincipal.setBackground(GB_GREEN_PALE);

        // Painel superior - campo de batalha estilo Game Boy
        JPanel campoBatalha = new JPanel(null);
        campoBatalha.setPreferredSize(new Dimension(500, 280));
        campoBatalha.setBackground(GB_GREEN_LIGHT);
        campoBatalha.setBorder(BorderFactory.createLineBorder(GB_GREEN_DARK, 4));

        // Pokemon 2 (oponente - emoji no topo direito)
        lblSprite2 = new JLabel("?", SwingConstants.CENTER);
        lblSprite2.setBounds(320, 20, 120, 120);
        lblSprite2.setFont(new Font("Segoe UI Emoji", Font.BOLD, 64));
        lblSprite2.setForeground(GB_GREEN_DARK);
        campoBatalha.add(lblSprite2);

        // Info Pokemon 2 (topo esquerdo)
        lblInfo2 = new JLabel("???");
        lblInfo2.setFont(new Font("Courier New", Font.BOLD, 12));
        lblInfo2.setForeground(GB_GREEN_DARK);
        lblInfo2.setBounds(20, 20, 280, 60);
        campoBatalha.add(lblInfo2);

        // Barra HP 2
        barHp2 = new JProgressBar(0, 100);
        barHp2.setStringPainted(true);
        barHp2.setForeground(GB_GREEN_DARK);
        barHp2.setBackground(GB_GREEN_MEDIUM);
        barHp2.setBounds(20, 80, 200, 20);
        campoBatalha.add(barHp2);

        // Pokemon 1 (jogador - emoji embaixo esquerdo)
        lblSprite1 = new JLabel("?", SwingConstants.CENTER);
        lblSprite1.setBounds(80, 140, 160, 160);
        lblSprite1.setFont(new Font("Segoe UI Emoji", Font.BOLD, 80));
        lblSprite1.setForeground(GB_GREEN_DARK);
        campoBatalha.add(lblSprite1);

        // Info Pokemon 1 (embaixo direito)
        lblInfo1 = new JLabel("???");
        lblInfo1.setFont(new Font("Courier New", Font.BOLD, 12));
        lblInfo1.setForeground(GB_GREEN_DARK);
        lblInfo1.setBounds(260, 160, 220, 60);
        campoBatalha.add(lblInfo1);

        // Barra HP 1
        barHp1 = new JProgressBar(0, 100);
        barHp1.setStringPainted(true);
        barHp1.setForeground(GB_GREEN_DARK);
        barHp1.setBackground(GB_GREEN_MEDIUM);
        barHp1.setBounds(260, 220, 200, 20);
        campoBatalha.add(barHp1);

        painelPrincipal.add(campoBatalha, BorderLayout.NORTH);

        // Painel inferior - ataques estilo Game Boy
        JPanel painelAtaques = new JPanel(new GridLayout(2, 2, 8, 8));
        painelAtaques.setBackground(GB_GREEN_PALE);
        painelAtaques.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 3),
            "ATAQUES", TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Courier New", Font.BOLD, 14), GB_GREEN_DARK));

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            btnAtaques[i] = new JButton("---");
            btnAtaques[i].setFont(new Font("Courier New", Font.BOLD, 12));
            btnAtaques[i].setEnabled(false);
            btnAtaques[i].setBackground(GB_GREEN_LIGHT);
            btnAtaques[i].setForeground(GB_GREEN_DARK);
            btnAtaques[i].setBorder(BorderFactory.createLineBorder(GB_GREEN_DARK, 2));
            btnAtaques[i].addActionListener(e -> executarTurno(idx));
            painelAtaques.add(btnAtaques[i]);
        }

        painelPrincipal.add(painelAtaques, BorderLayout.CENTER);
        painelPrincipal.setVisible(false);
        painelBatalha = painelPrincipal;

        return painelPrincipal;
    }

    private JPanel criarPainelLog() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(GB_GREEN_DARK, 2),
            "Log de Batalha", TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Courier New", Font.BOLD, 14), GB_GREEN_DARK));
        painel.setPreferredSize(new Dimension(350, 0));
        painel.setBackground(GB_GREEN_PALE);

        lblTurno = new JLabel("Turno: -", SwingConstants.CENTER);
        lblTurno.setFont(new Font("Courier New", Font.BOLD, 14));
        lblTurno.setForeground(GB_GREEN_DARK);
        painel.add(lblTurno, BorderLayout.NORTH);

        txtLog = new JTextArea();
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Courier New", Font.PLAIN, 12));
        txtLog.setLineWrap(true);
        txtLog.setWrapStyleWord(true);
        txtLog.setBackground(GB_GREEN_LIGHT);
        txtLog.setForeground(GB_GREEN_DARK);
        txtLog.setCaretColor(GB_GREEN_DARK);
        JScrollPane scroll = new JScrollPane(txtLog);
        scroll.setBorder(BorderFactory.createLineBorder(GB_GREEN_DARK, 2));
        painel.add(scroll, BorderLayout.CENTER);

        lblVencedor = new JLabel("", SwingConstants.CENTER);
        lblVencedor.setFont(new Font("Courier New", Font.BOLD, 16));
        lblVencedor.setForeground(GB_GREEN_DARK);
        painel.add(lblVencedor, BorderLayout.SOUTH);

        return painel;
    }

    private void atualizarListaTreinadores() {
        List<Treinador> treinadores = treinadorController.listarTodos();
        mapaTreinadores = new HashMap<>();

        comboTreinador1.removeAllItems();
        comboTreinador2.removeAllItems();

        for (Treinador t : treinadores) {
            mapaTreinadores.put(t.getId(), t);
            String item = t.getNome() + " (ID: " + t.getId() + ")";
            comboTreinador1.addItem(item);
            comboTreinador2.addItem(item);
        }
    }

    private void atualizarTimesCombo(JComboBox<String> comboTreinador, JComboBox<Time> comboTime) {
        comboTime.removeAllItems();
        String selecionado = (String) comboTreinador.getSelectedItem();
        if (selecionado != null) {
            int id = extrairId(selecionado);
            List<Time> times = timeController.listarPorTreinador(id);
            for (Time time : times) {
                comboTime.addItem(time);
            }
        }
    }

    private int extrairId(String texto) {
        int start = texto.lastIndexOf("ID: ") + 4;
        int end = texto.lastIndexOf(")");
        return Integer.parseInt(texto.substring(start, end));
    }

    private void iniciarBatalha() {
        String t1Str = (String) comboTreinador1.getSelectedItem();
        String t2Str = (String) comboTreinador2.getSelectedItem();
        Time time1Sel = (Time) comboTime1.getSelectedItem();
        Time time2Sel = (Time) comboTime2.getSelectedItem();

        if (t1Str == null || t2Str == null || time1Sel == null || time2Sel == null) {
            JOptionPane.showMessageDialog(this, "Selecione ambos treinadores e times!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id1 = extrairId(t1Str);
        int id2 = extrairId(t2Str);

        if (id1 == id2) {
            JOptionPane.showMessageDialog(this, "Os treinadores devem ser diferentes!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Treinador t1 = mapaTreinadores.get(id1);
        Treinador t2 = mapaTreinadores.get(id2);

        this.time1 = timeController.buscarPorId(time1Sel.getId());
        this.time2 = timeController.buscarPorId(time2Sel.getId());

        if (time1 == null || time2 == null || time1.getPokemons().isEmpty() || time2.getPokemons().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ambos times precisam ter Pokemon!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Verificar se os pokemons tem ataques
        for (Pokemon p : time1.getPokemons()) {
            if (p.getAtaques().isEmpty()) {
                JOptionPane.showMessageDialog(this, p.getNome() + " nao tem ataques! Use o Move Tutor primeiro.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        for (Pokemon p : time2.getPokemons()) {
            if (p.getAtaques().isEmpty()) {
                JOptionPane.showMessageDialog(this, p.getNome() + " nao tem ataques! Use o Move Tutor primeiro.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        for (Pokemon p : time1.getPokemons()) p.restaurarHp();
        for (Pokemon p : time2.getPokemons()) p.restaurarHp();

        batalhaAtual = new Batalha(t1, t2, time1, time2);
        ativo1 = time1.getProximoPokemonDisponivel();
        ativo2 = time2.getProximoPokemonDisponivel();
        turno = 1;
        batalhaEmAndamento = true;
        vezJogador1 = true;

        txtLog.setText("=== BATALHA INICIADA ===\n");
        lblVencedor.setText("");
        painelBatalha.setVisible(true);
        btnIniciar.setEnabled(false);

        atualizarInterface();
        adicionarLog(String.format("%s envia %s!", t1.getNome(), ativo1.getNome()));
        adicionarLog(String.format("%s envia %s!", t2.getNome(), ativo2.getNome()));
        adicionarLog("Jogador 1, escolha seu ataque!");
    }

    private void executarTurno(int ataqueIdx) {
        if (!batalhaEmAndamento) return;

        Pokemon atacante, defensor;
        Time timeAtacante, timeDefensor;

        if (vezJogador1) {
            atacante = ativo1;
            defensor = ativo2;
            timeAtacante = time1;
            timeDefensor = time2;
        } else {
            atacante = ativo2;
            defensor = ativo1;
            timeAtacante = time2;
            timeDefensor = time1;
        }

        if (atacante == null || defensor == null) return;
        if (ataqueIdx >= atacante.getAtaques().size()) return;

        Ataque ataque = atacante.getAtaques().get(ataqueIdx);
        if (!ataque.temPp()) {
            adicionarLog("Sem PP para " + ataque.getNome() + "!");
            return;
        }

        // Verificar precisao
        if (Math.random() * 100 > ataque.getPrecisao()) {
            adicionarLog(String.format("%s usou %s... mas errou!", atacante.getNome(), ataque.getNome()));
        } else {
            int dano = atacante.atacar(defensor, ataque);
            double efetividade = TypeEffectiveness.calcularMultiplicador(
                ataque.getTipo(), defensor.getTipo(), defensor.getTipo2()
            );
            String efetividadeTexto = TypeEffectiveness.getEffectivenessText(efetividade);

            adicionarLog(String.format("%s usou %s!", atacante.getNome(), ataque.getNome()));
            adicionarLog(String.format("Dano: %d %s", dano, efetividadeTexto));
        }

        // Verificar se defensor foi derrotado
        if (defensor.estaDerrotado()) {
            adicionarLog(String.format("%s foi derrotado!", defensor.getNome()));

            if (vezJogador1) {
                ativo2 = timeDefensor.getProximoPokemonDisponivel();
                if (ativo2 != null) {
                    adicionarLog(String.format("%s envia %s!", batalhaAtual.getTreinador2().getNome(), ativo2.getNome()));
                }
            } else {
                ativo1 = timeDefensor.getProximoPokemonDisponivel();
                if (ativo1 != null) {
                    adicionarLog(String.format("%s envia %s!", batalhaAtual.getTreinador1().getNome(), ativo1.getNome()));
                }
            }
        }

        // Alternar vez
        vezJogador1 = !vezJogador1;
        turno++;
        atualizarInterface();
        verificarFimBatalha();

        if (batalhaEmAndamento) {
            if (vezJogador1) {
                adicionarLog("Vez do Jogador 1!");
            } else {
                adicionarLog("Vez do Jogador 2!");
            }
        }
    }

    private void atualizarInterface() {
        // Atualizar Pokemon 1
        if (ativo1 != null) {
            lblSprite1.setText(ativo1.getSprite());
            lblInfo1.setText(String.format("<html><b>%s</b><br>Tipo: %s<br>HP: %d/%d</html>", 
                ativo1.getNome(), ativo1.getTipoFormatado(), ativo1.getHpAtual(), ativo1.getHpMaximo()));
            int pct1 = (int) ((ativo1.getHpAtual() * 100.0) / ativo1.getHpMaximo());
            barHp1.setValue(Math.max(0, pct1));
            barHp1.setString(ativo1.getHpAtual() + "/" + ativo1.getHpMaximo());
        } else {
            lblSprite1.setText("X");
            lblInfo1.setText("DERROTADO");
            barHp1.setValue(0);
            barHp1.setString("0/0");
        }

        // Atualizar Pokemon 2
        if (ativo2 != null) {
            lblSprite2.setText(ativo2.getSprite());
            lblInfo2.setText(String.format("<html><b>%s</b><br>Tipo: %s<br>HP: %d/%d</html>", 
                ativo2.getNome(), ativo2.getTipoFormatado(), ativo2.getHpAtual(), ativo2.getHpMaximo()));
            int pct2 = (int) ((ativo2.getHpAtual() * 100.0) / ativo2.getHpMaximo());
            barHp2.setValue(Math.max(0, pct2));
            barHp2.setString(ativo2.getHpAtual() + "/" + ativo2.getHpMaximo());
        } else {
            lblSprite2.setText("X");
            lblInfo2.setText("DERROTADO");
            barHp2.setValue(0);
            barHp2.setString("0/0");
        }

        // Atualizar botoes de ataque - mostra ataques do jogador da vez
        Pokemon ativoDaVez = vezJogador1 ? ativo1 : ativo2;
        if (ativoDaVez != null && batalhaEmAndamento) {
            List<Ataque> ataques = ativoDaVez.getAtaques();
            for (int i = 0; i < 4; i++) {
                if (i < ataques.size()) {
                    Ataque a = ataques.get(i);
                    btnAtaques[i].setText(String.format("<html>%s<br>PP:%d/%d</html>", a.getNome(), a.getPpAtual(), a.getPp()));
                    btnAtaques[i].setEnabled(a.temPp());
                    btnAtaques[i].setBackground(getColorByType(a.getTipo()));
                    btnAtaques[i].setForeground(Color.WHITE);
                } else {
                    btnAtaques[i].setText("---");
                    btnAtaques[i].setEnabled(false);
                    btnAtaques[i].setBackground(GB_GREEN_LIGHT);
                    btnAtaques[i].setForeground(GB_GREEN_DARK);
                }
            }
        } else {
            for (JButton btn : btnAtaques) {
                btn.setEnabled(false);
                btn.setText("---");
                btn.setBackground(GB_GREEN_LIGHT);
                btn.setForeground(GB_GREEN_DARK);
            }
        }

        lblTurno.setText("Turno: " + turno + " | Vez: Jogador " + (vezJogador1 ? "1" : "2"));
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

    private void verificarFimBatalha() {
        if (ativo1 == null || time1.todosDerrotados()) {
            finalizarBatalha(batalhaAtual.getTreinador2());
        } else if (ativo2 == null || time2.todosDerrotados()) {
            finalizarBatalha(batalhaAtual.getTreinador1());
        }
    }

    private void finalizarBatalha(Treinador vencedor) {
        batalhaEmAndamento = false;
        batalhaAtual.setVencedorId(vencedor.getId());

        adicionarLog("\n=== FIM DE BATALHA ===");
        adicionarLog("Vencedor: " + vencedor.getNome());
        lblVencedor.setText("VENCEDOR: " + vencedor.getNome());

        for (JButton btn : btnAtaques) btn.setEnabled(false);
        btnIniciar.setEnabled(true);
        btnIniciar.setText("NOVA BATALHA");

        try {
            batalhaController.salvar(batalhaAtual);
            adicionarLog("Batalha salva no historico!");
        } catch (Exception e) {
            adicionarLog("Erro ao salvar: " + e.getMessage());
        }
    }

    private void adicionarLog(String msg) {
        txtLog.append(msg + "\n");
        txtLog.setCaretPosition(txtLog.getDocument().getLength());
    }
}
