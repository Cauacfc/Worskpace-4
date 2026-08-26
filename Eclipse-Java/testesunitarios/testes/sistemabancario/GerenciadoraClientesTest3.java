package sistemabancario;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThat;

import static org.hamcrest.CoreMatchers.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Classe de teste criada para garantir o funcionamento das principais
 * operações sobre clientes, realizadas pela classe
 * {@link GerenciadoraClientes}
 * 
 * @author Aluno.SantaLuzia
 * @date 26/08/2026
 */
public class GerenciadoraClientesTest3 {
	
	private GerenciadoraClientes gerClientes;
	
	@Test
	public void testPesquisaCliente(){
		//* ======== Montagem do Cenário ======== */
		// criando alguns clientes
		int idCliente01 = 1;
		int idCliente02 = 2;
		Cliente cliente01 = new Cliente(idCliente01, "Jarbas", 45, "jarbas@jarbas.com", 1, true);
		Cliente cliente02 = new Cliente(idCliente02, "Lucas", 18, "lucas@lucas.com", 2, true);
		
		// inserindo os clientes criados na lista de clientes do banco
		List<Cliente> clientesDoBanco = new ArrayList<Cliente>();
		clientesDoBanco.add(cliente01);
		clientesDoBanco.add(cliente02);
		
		gerClientes = new GerenciadoraClientes(clientesDoBanco);
		
		
		//* ======== Execução do Teste ======== */
		Cliente clienteRetorno = gerClientes.pesquisaCliente(1);
		
		//* ======== Avaliação e Análise ======== */
		assertThat(clienteRetorno.getId(), is(1));
		assertThat(clienteRetorno.getNome(), is("Jarbas"));	
	}
	
	
	@Test
	public void testRemoveCliente(){
		//* ======== Montagem do Cenário ======== */
		// criando alguns clientes
		Cliente cliente01 = new Cliente(1, "Jarbas", 45, "jarbas@jarbas.com", 1, true);
		Cliente cliente02 = new Cliente(2, "Lucas", 18, "lucas@lucas.com", 2, true);
		
		// inserindo os clientes criados na lista de clientes do banco
		List<Cliente> clientesDoBanco = new ArrayList<Cliente>();
		clientesDoBanco.add(cliente01);
		clientesDoBanco.add(cliente02);
		
		gerClientes = new GerenciadoraClientes(clientesDoBanco);
		
		
		//* ======== Execução do Teste ======== */
		boolean resultadoRetorno = gerClientes.removeCliente(1);
		
		//* ======== Avaliação e Análise ======== */
		assertThat(resultadoRetorno, is(true));
		assertThat(gerClientes.getClientesDoBanco().size(), is(1));
		assertThat(gerClientes.pesquisaCliente(idCliente02).getId(), is(2));
		assertNull(gerClientes.pesquisaCliente(idCliente01));
		
		
		
	}
	

}
