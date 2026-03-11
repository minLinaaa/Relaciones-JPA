
import com.biblioteca.util.JPAUtil;
import javax.persistence.EntityManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author anapa
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        System.out.println("Conexión con la base de datos exitosa");

        em.getTransaction().commit();

        em.close();
        }
    
}
