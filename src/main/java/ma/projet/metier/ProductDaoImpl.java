package ma.projet.metier;

import ma.projet.dao.IDao;
import ma.projet.entities.Product;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProductDaoImpl implements IDao<Product> {
    
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void create(Product o) {
        sessionFactory.getCurrentSession().save(o);
    }

    @Override
    public void update(Product o) {
        sessionFactory.getCurrentSession().update(o);
    }

    @Override
    public void delete(Product o) {
        sessionFactory.getCurrentSession().delete(o);
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Product", Product.class).list();
    }
}
