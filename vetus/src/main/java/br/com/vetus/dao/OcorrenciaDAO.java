package br.com.vetus.dao;

import br.com.vetus.model.Ocorrencia;
import javax.persistence.EntityManager;
import java.util.List;

public class OcorrenciaDAO extends BaseDAO<Ocorrencia> {
    public OcorrenciaDAO() { super(Ocorrencia.class); }
    
    public List<Ocorrencia> listarPorIdoso(Long idosoId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT o FROM Ocorrencia o WHERE o.idoso.id = :idosoId", Ocorrencia.class)
                    .setParameter("idosoId", idosoId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
