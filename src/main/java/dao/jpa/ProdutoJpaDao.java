package dao.jpa;

import domain.jpa.ProdutoJpa;
import generic.jpa.GenericJpaDao;

public class ProdutoJpaDao extends GenericJpaDao<ProdutoJpa, Long> implements IProdutoJpaDao{


	public ProdutoJpaDao() {
		super(ProdutoJpa.class);
	}

}
