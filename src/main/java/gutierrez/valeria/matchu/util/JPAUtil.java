/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.matchu.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author valeria
 */
public class JPAUtil {
    private static final String PERSISTENCE_UNIT = "MatchPU";
    private static EntityManagerFactory emf;
    
    private JPAUtil(){
        
    }
    
    public static EntityManager getEntityManager(){
        if(emf == null || !emf.isOpen()){
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        return emf.createEntityManager();
    }
    
    public static void close(){
        if(emf != null && emf.isOpen()){
            emf.close();
        }
    }
}
