    package com.quarto.mode.presentation.controller;

    import com.quarto.mode.application.service.ClienteService;
    import com.quarto.mode.domain.dto.cliente.ClienteRequestDTO;
    import com.quarto.mode.domain.dto.cliente.ClienteResponseDTO;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.net.URI;
    import java.util.List;

    @RestController
    @RequestMapping("/clientes")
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
            var atualizado = clienteService.editarCliente(id, dto);

            return ResponseEntity.ok(atualizado);
        }

        //Deletar
        @DeleteMapping("/{id}")
        public void deletar(@PathVariable Long id){
            clienteService.deletarCliente(id);
        }

    }
