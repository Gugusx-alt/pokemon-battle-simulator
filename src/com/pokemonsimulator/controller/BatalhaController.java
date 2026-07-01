package com.pokemonsimulator.controller;

import com.pokemonsimulator.dao.BatalhaDAO;
import com.pokemonsimulator.dao.BatalhaDAOImpl;
import com.pokemonsimulator.model.Batalha;

import javax.swing.*;
import java.sql.SQLException;

public class BatalhaController {

    private final BatalhaDAO batalhaDAO = new BatalhaDAOImpl();

    public void salvar(Batalha batalha) {
        try {
            batalhaDAO.salvar(batalha);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao salvar batalha: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException(e);
        }
    }
}