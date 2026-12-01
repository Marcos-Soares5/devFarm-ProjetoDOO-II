# devFarm-ProjetoDOO-II

## Banco de dados (JPA + Hibernate + SQLite)

Seguindo o PDF `JDBC_e_JPA` e o exemplo `AulaJPA`:

- `devFarm/pom.xml`: dependências hibernate-core, sqlite-jdbc, jakarta.persistence-api e hibernate-community-dialects (dialeto do SQLite).
- `src/main/resources/META-INF/persistence.xml`: unidade de persistência `devfarm`, banco no arquivo `devfarm.db` (criado sozinho na pasta `devFarm` na primeira execução; tabelas criadas por `hbm2ddl.auto=update`).
- `utils/JPAUtil`: cria a EntityManagerFactory e entrega um EntityManager por operação.
- `model/*`: `@Entity`, `@Id`, `@Enumerated`, `@OneToMany`, `@ManyToOne`. Código antigo mantido em comentário ("ANTES") e o novo marcado com "NOVO (JPA)".
- `dao/DAOPadrao`, `dao/JPAInsumoDAO`, `dao/JPAOrdemCompraDAO`: substituem os DAOs em memória (`ListInsumoDAO` e `ListOrdemCompraDAO`, mantidos comentados).
- Para recomeçar o banco do zero, feche o programa e apague `devFarm/devfarm.db`.
