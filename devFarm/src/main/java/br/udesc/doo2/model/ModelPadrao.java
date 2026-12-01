package br.udesc.doo2.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * @author Pablo Floriano
 */
@MappedSuperclass
public class ModelPadrao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int codigo;

    public int getCodigo() {
        return codigo;
    }
}
