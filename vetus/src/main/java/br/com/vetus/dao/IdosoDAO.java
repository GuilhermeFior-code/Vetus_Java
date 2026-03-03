package br.com.vetus.dao;

import br.com.vetus.model.Idoso;
import javax.persistence.EntityManager;
import java.util.List;

public class IdosoDAO extends BaseDAO<Idoso> {
    public IdosoDAO() { super(Idoso.class); }
    
    public List<Idoso> buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT i FROM Idoso i WHERE LOWER(i.nome) LIKE LOWER(:nome)", Idoso.class)
                    .setParameter("nome", "%" + nome + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
