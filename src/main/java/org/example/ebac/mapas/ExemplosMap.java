package org.example.ebac.mapas;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


/**
 * @author TempJunior - 2026
    <br>

 * Permite chaves e valores nullos. Nao existe garantia que os dados ficarao ordenados.
    <br>

 * Para usar uma classe que implementa MAP, quaisquer classes que forem utilizadas como chaves devem implementar os métodos hashCode() e equals() para garantir o correto funcionamento do mapa.
 * **/
public class ExemplosMap {

    public static void main(String[] args) {
        exemploMapIterandoChaveEhValor();
    }

    static void exemploMapSimples() {
        System.out.println(" ************ Exemplo Map Simples ************ ");
        Map<Integer,String> map = new HashMap<>();

        map.put(1, "Kevin");
        map.put(2, "Maria");
        map.put(3, "João");

        System.out.println(map);
        System.out.println(" ");
    }

    static void exemploMapSimplesImprimeValores() {
        System.out.println(" ************ Exemplo Map Simples Imprime Valores ************ ");
        Map<Integer,String> map = new HashMap<>();

        map.put(1, "Kevin");
        map.put(2, "Maria");
        map.put(3, "João");

        for (String value : map.values()) {
            System.out.println(value);
        }
        System.out.println(" ");
    }

    static void exemploMapSimplesImprimeChaves() {
        System.out.println(" ************ Exemplo Map Simples Imprime Chaves ************ ");
        Map<Integer,String> map = new HashMap<>();

        map.put(1, "Kevin");
        map.put(2, "Maria");
        map.put(3, "João");

        for (Integer value : map.keySet()) {
            System.out.println(value);
        }
        System.out.println(" ");
    }

    static void exemploMapIterandoChaveEhValor() {
        System.out.println(" ************ Exemplo Map Simples Imprime Chave e valor ************ ");
        Map<Integer,String> map = new HashMap<>();

        map.put(1, "Kevin");
        map.put(2, "Maria");
        map.put(3, "João");

        Set<Map.Entry<Integer, String>> entrySet = map.entrySet();
        for (Map.Entry<Integer, String> entry : entrySet) {
            System.out.println("Valor da chave: " + entry.getKey() + " - Valor do valor: " + entry.getValue());
        }
        System.out.println(" ");

        System.out.println(" ************ For com stream ************ ");
        map.forEach((key, value) -> System.out.println(key + " - " + value));

    }
}
