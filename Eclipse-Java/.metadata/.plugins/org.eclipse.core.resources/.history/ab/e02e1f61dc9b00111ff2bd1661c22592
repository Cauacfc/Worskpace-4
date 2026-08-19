package sistemabancario;

import static org.hamecrest.CoreMatchers.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Classe de teste criada para garantir o funcionamneto das principais 
 * operações sobre clientes,realizadas pela classe
 * {@link GerenciadoraClientes}
 * 
 * @author ferreira.caua
 *@date 19/08/2026
 */
public class GerenciadoraClientesTest1 { 
	
	
	private GerenciadoraClientes gerClientes;
	
	
	@Te
	public void testPesquisaCliente(){
		//*====== Montagem do Cenário ====== */
		Cliente cliente01 = new Cliente(1,"Jarbas", 45,"Jarbas@jarbas.com", 1, true);
		Cliente cliente02 = new Cliente(2,"Lucas", 18, "Lucas@lucas.com", 2, true);
		//inserindo os clientes criados na lista de clientes do banco
		List<Cliente> clientesDoBanco = new ArrayList<Cliente>();
		clientesDoBanco.add(Cliente01);
		clientesDoBanco.add(Cliente02);
		
		gerClientes = new GerenciadoraClientes(clientesDoBanco);
		
		//* ============ Execução do Teste ========= */
		Cliente clienteDoBanco = gerClientes.pesquisaCliente(1);
		
		//* ============= Avaliação e Análise ============= */
		assertThat(clienteRetorno.getId(), is(1));
		assertThat(clienteRetorno.getNome(),is("Jarbas"));
	}

}
