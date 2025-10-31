package services;

import java.util.Collection;

import dao.IProdutoDAO;
import domain.Produto;
import exceptions.DAOException;
import exceptions.TipoChaveNaoEncontradaException;
import generic.services.GenericService;

public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

	

}
