package br.com.jcsilva.testes;

import br.com.jcsilva.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class StreamTest {

    @Test
    public void deveConterSomenteMulheres() {

        // Lista inicial (inclui homens e mulheres)
        List<String> pessoas = Arrays.asList(
                "Ana-f",
                "Joao-m",
                "Carla-f",
                "Pedro-m",
                "Bianca-f"
        );

        // Chama o método que filtra mulheres
        List<String> mulheres = Main.filtrarMulheres(pessoas);

        // Testa se todas as entradas terminam com "-f"
        Assertions.assertTrue(
                mulheres.stream().allMatch(m -> m.endsWith("-f")),
                "A lista contém alguém que não é mulher!"
        );

        // Testa se a quantidade está correta
        Assertions.assertEquals(3, mulheres.size());
    }
}

