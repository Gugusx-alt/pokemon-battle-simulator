package com.pokemonsimulator.controller;

import com.pokemonsimulator.dao.TreinadorDAO;
import com.pokemonsimulator.dao.TreinadorDAOImpl;
import com.pokemonsimulator.exception.RegraNegocioException;
import com.pokemonsimulator.model.Treinador;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller fica entre a View (Swing) e o DAO (acesso a dados).
 * Aqui é onde fica a validação de regra de negócio e o tratamento
 * de exceções de banco, mantendo a View "burra" (só exibe).
 */
public class TreinadorController {

    private final TreinadorDAO treinadorDAO = new TreinadorDAOImpl();

    public void cadastrar(String nome) throws RegraNegocioException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new RegraNegocioException("Nome do treinador não pode ser vazio.");
        }

        Treinador treinador = new Treinador(nome.trim());

        try {
            treinadorDAO.salvar(treinador);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar treinador.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public List<Treinador> listarTodos() {
        try {
            return treinadorDAO.listar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar treinadores.", "Erro", JOptionPane.ERROR_MESSAGE);
            return List.of();
        }
    }
}
