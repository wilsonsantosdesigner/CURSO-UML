package com.cursouml;

import com.cursouml.model.*;
import com.cursouml.model.enums.EstadoPagamento;
import com.cursouml.model.enums.TipoCliente;
import com.cursouml.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.text.SimpleDateFormat;
import java.util.Arrays;

@SpringBootApplication
public class Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Autowired
    CategoriaRepository categoriaRepository;

    @Autowired
    ProdutoRepository produtoRepository;

    @Autowired
    EstadoRepository estadoRepository;

    @Autowired
    CidadeRepository cidadeRepository;

    @Autowired
    EnderecoRepository enderecoRepository;

    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    PedidoRepository pedidoRepository;

    @Autowired
    PagamentoRepository pagamentoRepository;

    @Autowired
    ItemPedidoRepository itemPedidoRepository;

    @Override
    public void run(String... args) throws Exception {

        Categoria cat1 = new Categoria(1L, "Categoria 1");
        //categoriaRepository.save(cat1);

        Produto prod1 = new Produto(1L, "Produto 1", 12.50);
        prod1.getCategorias().add(cat1);
        //produtoRepository.save(prod1);

        Estado est1 = new Estado(1L, "Estado 1");

        Cidade cid1 = new Cidade(1L, "Cidade 1", est1);
        //cidadeRepository.save(cid1);

        est1.getCidades().add(cid1);
        //estadoRepository.save(est1);

        Cliente cli1 = new Cliente(1L, "Cliente 1", "email@email.com", "00000000000", TipoCliente.PESSOA_FISICA);
        cli1.getTelefones().add("5445545254");
        //clienteRepository.save(cli1);

        Endereco end1 = new Endereco(
                5L,
                "Endereco 1",
                "01",
                "complemento 1",
                "bairro 1",
                "cep 1",
                cli1,
                cid1
        );
        //enderecoRepository.save(endereco1);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm");
        Pedido ped1 = new Pedido(3L, sdf.parse("30/09/2017 10:32"), cli1, end1);
        Pedido ped2 = new Pedido(null, sdf.parse("05/02/2018 09:15"), cli1, end1);

        Pagamento pagt1 = new PagamentoComCartao(null, EstadoPagamento.QUITADO, ped1, 6);
        ped1.setPagamento(pagt1);

        Pagamento pagt2 = new PagamentoComBoleto(null, EstadoPagamento.PENDENTE, ped2,
                sdf.parse("20/10/2017 00:00"), null);
        ped2.setPagamento(pagt2);


        cli1.getPedidos().addAll(Arrays.asList(ped1, ped2));

        //pedidoRepository.save(ped1);
        //pedidoRepository.save(ped2);

        //pagamentoRepository.save(pagt1);
        //pagamentoRepository.save(pagt2);

        ItemPedido ip1 = new ItemPedido(prod1, ped1, 10.0, 10, 2000.0);

        ped1.getItens().add(ip1);
        //itemPedidoRepository.save(ip1);
    }

}
