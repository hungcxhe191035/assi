package org.ats.dao;

import org.ats.entities.Job;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class JobDaoImpl implements JobDao {

    private final SessionFactory sessionFactory;

    @Autowired
    public JobDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Job createJob(Job job) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(job);
        return job;
    }

    @Override
    public boolean isExisted(String title) {
        Session session = sessionFactory.getCurrentSession();
        Long count = session.createQuery("SELECT COUNT(j) FROM Job j WHERE j.title = :param", Long.class)
                .setParameter("param", title)
                .uniqueResult();
        return count != null && count > 0;
    }

    @Override
    public List<Job> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("FROM Job j ORDER BY j.id DESC", Job.class).getResultList();
    }
}
