package br.com.senac.imc.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/imc")
public class ImcController {

    @GetMapping("/calcular")
    public ResponseEntity<String> calcular(@RequestParam double peso,
                                                 @RequestParam double altura){
        double imc = peso / (altura * altura);
        String classificacao = "";

        if (imc < 18.5){
            classificacao = "Abaixo do peso";
        } else if (imc >= 18.5 && imc <= 25) {
            classificacao = "Peso normal";
        } else if (imc >= 25 && imc <= 29.9 ) {
            classificacao = "Sobrepeso";
        } else if (imc >= 30 && imc <= 34.9) {
            classificacao = "Obesidade Grau I";
        } else if (imc >= 35 && imc <= 39.9) {
            classificacao = "Obesidade Grau II (Severa)";
        }else if (imc >= 40){
            classificacao = "Obesidade Grau III (Mórbida)";
        }
        return ResponseEntity.ok("imc: " + imc + " classificção: " + classificacao );

    }
}
