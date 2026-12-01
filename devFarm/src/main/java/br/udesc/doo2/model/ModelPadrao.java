/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

// NOVO (JPA)
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 *
 * @author Pablo Floriano
 */
// NOVO (JPA): @MappedSuperclass faz as classes filhas (ex.: ModelInsumo) herdarem o campo "codigo"
// como coluna da própria tabela. ModelPadrao em si não vira tabela.
@MappedSuperclass
public class ModelPadrao {

    // NOVO (JPA): "codigo" passa a ser a chave primária (@Id), gerada automaticamente pelo banco
    // (IDENTITY = auto incremento, igual ao slide "Classe Entidade JPA" do PDF).
    // Antes: era apenas "protected int codigo;" preenchido por um contador estático em cada model.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int codigo;

    public int getCodigo() {
        return codigo;
    }
}
