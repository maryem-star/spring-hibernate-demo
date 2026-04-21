package ma.projet.test;

import ma.projet.util.HibernateConfig;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestHibernate {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        if (sessionFactory != null) {
            System.out.println("SessionFactory initialisée avec succès ! Les tables ont été générées.");
        }
        context.close();
    }
}
