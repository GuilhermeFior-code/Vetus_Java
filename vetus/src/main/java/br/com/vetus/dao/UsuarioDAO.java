package br.com.vetus.dao;

import br.com.vetus.model.Usuario;
import javax.persistence.EntityManager;

public class UsuarioDAO extends BaseDAO<Usuario> {
    public UsuarioDAO() { super(Usuario.class); }
    
    public Usuario buscarPorEmail(String email) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT u FROM Usuario u WHERE u.email = :email", Usuario.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}
