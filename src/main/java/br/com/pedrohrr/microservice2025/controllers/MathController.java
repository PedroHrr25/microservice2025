package br.com.pedrohrr.microservice2025.controllers;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/math")
@RestController
public class MathController {

    @RequestMapping("/sum/{NumberOne}/{NumberTwo}")
    public Double sum(
            @PathVariable("NumberOne") String numberOne,
            @PathVariable("NumberTwo") String numberTwo) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new Exception("Please set a numeric value!");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
            }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null) {
            return false;
        }
        String number = strNumber.replaceAll(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

    private Double convertToDouble(String strNumber) {
        if (strNumber == null || strNumber.isEmpty()) throw new IllegalArgumentException();
        String number = strNumber.replaceAll(",", ".");
            return Double.parseDouble(number);
        }
}


