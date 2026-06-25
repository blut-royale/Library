package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.example.JpaUtil;
import org.example.Users;

public class UsersRepository extends JpaRepository<Users, Long>{

    public UsersRepository(Class<Users> entityClass) {
        super(entityClass);
    }
    public Users findByUsername(String username) {

        try (EntityManager em = JpaUtil.getEntityManager()) {
            Query query = em.createQuery(
                    "FROM Users where username=:username",
                    Users.class
            );
            query.setParameter("username", username);
            return (Users) query.getResultList().getFirst();
        }
    }
}
