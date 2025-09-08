    package com.quarto.mode.controller;

    import com.quarto.mode.domain.cliente.Cliente;
    import com.quarto.mode.domain.cliente.ClienteMapper;
    import com.quarto.mode.domain.cliente.ClienteRepository;
    import com.quarto.mode.domain.cliente.ClienteService;
    import com.quarto.mode.domain.cliente.dto.ClienteRequestDTO;
    import com.quarto.mode.domain.cliente.dto.ClienteResponseDTO;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.net.URI;
    import java.util.List;

    @RestController
    public class ClienteController {

        @Autowired
        ClienteService clienteService;

        @PostMapping
        public ResponseEntity<ClienteResponseDTO> cadastrarCliente(@RequestBody @Valid ClienteRequestDTO dto){

            var body = clienteService.cadastrarCliente(dto);

            return ResponseEntity.created(URI.create("/clientes/" + body.id())).body(body);
        }

        @GetMapping
        public ResponseEntity<List<ClienteResponseDTO>> listar(){

            List<ClienteResponseDTO> clientes = clienteService.listarCliente();

            return ResponseEntity.ok(clientes);
        }

        @GetMapping("/{id}")
        public ResponseEntity<ClienteResponseDTO> listarPorId(@PathVariable Long id){

            var cliente = clienteService.buscarClienteId(id);

            return ResponseEntity.ok(cliente);
        }

        @PutMapping("/{id}")
        public ResponseEntity<ClienteResponseDTO> editar(@PathVariable Long id, @RequestBody @Valid ClienteRequestDTO dto){
            var body = clienteService.editarCliente(id, dto);

            return ResponseEntity.created(URI.create("/clientes/" + body.id())).body(body);
        }

        @DeleteMapping("/{id}")
        public void deletar(@PathVariable Long id){
            clienteService.deletarCliente(id);
        }

    }
