package dao.jpa;

import domain.jpa.ClienteJpa;
import generic.jpa.GenericJpaDao;

public class ClienteJpaDao extends GenericJpaDao<ClienteJpa, Long> implements IClienteJpaDao {

	public ClienteJpaDao() {
		super(ClienteJpa.class);
	}

}