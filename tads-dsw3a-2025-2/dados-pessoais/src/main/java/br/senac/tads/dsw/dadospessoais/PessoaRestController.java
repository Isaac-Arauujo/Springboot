package br.senac.tads.dsw.dadospessoais;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.jersey.JerseyProperties.Servlet;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Controller // antigo espera terminar execução e envia resposta
@RestController // todos retornos do metado vao fazer parte do metodo http //usar restcontroller
public class PessoaRestController {

    @Autowired // injeção de dependencia
    private PessoaService service;

    @GetMapping
    public List<Pessoa> findAll() {

        return service.findAll();

    }
    // @RequestParam("username") == @RequestParam (value = "username")

    @GetMapping("/apelido")
    public Pessoa findByUsernameRequestParam(
            @RequestParam(value = "username", defaultValue = "fulano") String u) {

        return service.findByUsername(u);

    }

    @GetMapping("/{username}")
    public Pessoa findByUsername(@PathVariable("username") String u) {
        Pessoa resultado = service.findByUsername(u);
        if (resultado == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa %s não encontrada".formatted(u));
        }
        return resultado;

    }

    public Map<String, Object> ObterTodosHeaders(@RequestParam Map<String, Object> headers) {
        return headers;
    }

    public Map<String, Object> findExemploTudo(@PathVariable("username") String u,
            @RequestParam(value = "extra", defaultValue = "xpto") String extra1,
            @RequestParam(value = "extra2", defaultValue = "false") String extra2,
            @RequestParam("user-agent") String userAgent) {
        Map<String, Object> mapResposta = new HashMap<>();
        mapResposta.put("username", service.findByUsername(u));
        mapResposta.put("extra1", extra1);
        mapResposta.put("extra2", extra2);
        mapResposta.put("user-agent", userAgent);
        return mapResposta;
    }
@PostMapping
    public ResponseEntity<?> addNew(@RequestBody Pessoa pessoa){
        Pessoa p = service.addNew(pessoa);
       URI location = ServletUriComponentsBuilder
       .fromCurrentRequestUri()
       .path("/{username}")
       .buildAndExpand(p.getUsername()).toUri();
       
        return ResponseEntity.created(null).build();
    }

}
