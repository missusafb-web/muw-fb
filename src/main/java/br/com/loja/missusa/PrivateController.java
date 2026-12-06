package br.com.loja.missusa;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/private")
public class PrivateController {
    @GetMapping
    public String rotaPrivada(Authentication authentication) {
        return "Acesso liberado " + authentication.getName() + "!";

    }
}
