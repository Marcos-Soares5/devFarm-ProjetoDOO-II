/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.utils;

import br.udesc.doo2.model.ModelInsumo;
import java.util.Comparator;

/**
 *
 * @author Pablo Floriano
 */
public class ComparadorInsumoDescricao implements Comparator<ModelInsumo> {

    @Override
    public int compare(ModelInsumo a, ModelInsumo b) {
        return a.getDescricao().compareToIgnoreCase(b.getDescricao());
    }
}
