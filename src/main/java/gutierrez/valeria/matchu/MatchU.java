/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gutierrez.valeria.matchu;

import gutierrez.valeria.matchu.util.JPAUtil;
import jakarta.persistence.EntityManager;

/**
 *
 * @author valeria
 */
public class MatchU {

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        em.close();
    }
}
