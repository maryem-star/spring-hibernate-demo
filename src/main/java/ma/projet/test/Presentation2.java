package ma.projet.test;

import ma.projet.dao.IDao;
import ma.projet.entities.Product;
import ma.projet.util.HibernateConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Presentation2 {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        IDao<Product> productDao = context.getBean(IDao.class);

        // 1. Ajout de produits
        System.out.println("--- Ajout de produits ---");
        productDao.create(new Product("PC Dell", 8000));
        productDao.create(new Product("Clavier Logitech", 300));
        productDao.create(new Product("Souris Razer", 500));

        // 2. Affichage
        System.out.println("--- Liste des produits ---");
        List<Product> products = productDao.findAll();
        for (Product p : products) {
            System.out.println(p.getId() + " : " + p.getName() + " (" + p.getPrice() + " DH)");
        }

        // 3. Recherche et Mise à jour
        if (!products.isEmpty()) {
            Product p = productDao.findById(products.get(0).getId());
            p.setName(p.getName() + " (Updated)");
            productDao.update(p);
            System.out.println("--- Produit mis à jour : " + p.getName());
        }

        // 4. Suppression
        if (products.size() > 1) {
            Product toDelete = products.get(1);
            productDao.delete(toDelete);
            System.out.println("--- Produit supprimé : " + toDelete.getName());
        }

        context.close();
    }
}
