package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.pedido.EntregaRequestDto;
import com.devgroup.bookcycle.dto.pedido.PedidoDTO;
import com.devgroup.bookcycle.dto.pedido.PedidoRequestDTO;
import com.devgroup.bookcycle.dto.pedido.PedidoResponseDTO;
import com.devgroup.bookcycle.model.PedidoModel;
import com.devgroup.bookcycle.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
@CrossOrigin("*")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;

    @PostMapping("/criarPedido")
    public ResponseEntity<PedidoResponseDTO> criarPedido(@RequestBody PedidoRequestDTO dto) {
        PedidoResponseDTO novoPedido = pedidoService.criarPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }
    //buscar pedidos do usuario-----------------------------------------------------------------------------------------
    @GetMapping("/usuario/{id}")
    public ResponseEntity<List<PedidoDTO>> buscarPedidosPorUsuario(@PathVariable Integer id) {
        List<PedidoDTO> pedidos = pedidoService.buscarPedidosDoUsuario(id);
        return ResponseEntity.ok(pedidos);
    }
    //buscar pedidos que contenham livros do usuario--------------------------------------------------------------------
    @GetMapping("/vendas/usuario/{id}")
    public ResponseEntity<List<PedidoDTO>> buscarVendasPorUsuario(@PathVariable Integer id) {
        List<PedidoDTO> pedidos = pedidoService.buscarPedidosDosMeusLivros(id);
        return ResponseEntity.ok(pedidos);
    }
    //cancelar pedido---------------------------------------------------------------------------------------------------
    @PatchMapping("/{idPedido}/usuario/{idUsuario}/cancelar")
    public ResponseEntity<String> cancelarPedido(@PathVariable Integer idPedido, @PathVariable Integer idUsuario) {
        try {
            pedidoService.cancelarPedido(idPedido, idUsuario);
            return ResponseEntity.ok("Pedido cancelado com sucesso.");
        } catch (RuntimeException e) {
            // Retorna erro 400 (Bad Request) com a mensagem da exceção caso algo dê errado
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    //aceitar pedido---------------------------------------------------------------------------------------------------
    @PatchMapping("/{idPedido}/vendedor/{idVendedor}/aceitar")
    public ResponseEntity<String> aceitarPedido(@PathVariable Integer idPedido, @PathVariable Integer idVendedor) {
        try {
            pedidoService.aceitarPedido(idPedido, idVendedor);
            return ResponseEntity.ok("Pedido aceito com sucesso. PAGAMENTO PENDENTE.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    //recusar pedido---------------------------------------------------------------------------------------------------
    @PatchMapping("/{idPedido}/vendedor/{idVendedor}/recusar")
    public ResponseEntity<String> recusarPedido(@PathVariable Integer idPedido, @PathVariable Integer idVendedor) {
        try {
            pedidoService.recusarPedido(idPedido, idVendedor);
            return ResponseEntity.ok("Pedido recusado com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    //buscar pedido por ID----------------------------------------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> buscarPedidoPorId(@PathVariable Integer id) {
        try {
            PedidoDTO pedido = pedidoService.buscarPedidoPorId(id);
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    @PutMapping("/confirmar-entrega")
    public ResponseEntity<?> confirmarEntrega(@RequestBody EntregaRequestDto dto) {
        try {
            String mensagem = pedidoService.confirmarEntrega(dto);
            return ResponseEntity.ok().body(mensagem);
        } catch (IllegalArgumentException e) {
            // Retorna 400 Bad Request se a chave estiver errada
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (RuntimeException e) {
            // Retorna 404 Not Found se o pedido não existir
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro interno no servidor.");
        }
    }
    @PatchMapping("/{idPedido}/usuario/{idUsuario}/expirar")
    public ResponseEntity<String> expirarPedido(@PathVariable Integer idPedido, @PathVariable Integer idUsuario) {
        try {
            pedidoService.expirarPedido(idPedido, idUsuario);
            return ResponseEntity.ok("Pedido expirado com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/{id}/total")
    public ResponseEntity<Double> buscarValorTotalDoPedido(@PathVariable("id") Integer idPedido) {
        try {
            Double valorTotal = pedidoService.calcularValorTotalDoPedido(idPedido);
            return ResponseEntity.ok(valorTotal);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<PedidoModel> marcarComoAvaliado(@PathVariable Integer id) {
        try {
            PedidoModel pedidoAtualizado = pedidoService.atualizarStatusParaAvaliado(id);
            return ResponseEntity.ok(pedidoAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping(value = "/{id}/recibo-entrega", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> obterReciboEntrega(@PathVariable Integer id) {
        try {
            String textoFormatado = pedidoService.gerarReciboEntrega(id);
            return ResponseEntity.ok(textoFormatado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}