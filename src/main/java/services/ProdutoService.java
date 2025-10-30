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

	@Override
	public Boolean cadastrar(Produto entity) throws TipoChaveNaoEncontradaException, DAOException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void excluir(String valor) throws DAOException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void alterar(Produto entity) throws TipoChaveNaoEncontradaException, DAOException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Produto consultar(String valor) throws DAOException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Collection<Produto> buscarTodos() throws DAOException {
		// TODO Auto-generated method stub
		return null;
	}

}
