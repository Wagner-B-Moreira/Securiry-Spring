package security.miniprojeto.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controllers {

    @GetMapping("/public")
    public  String publico() {

        return "Endpont publico nao precisa esatr logado ";

    }

    @GetMapping("/protegido")

    public String protegido() {

        return "Endponit protegido voce esat autenticado";
    }

}
