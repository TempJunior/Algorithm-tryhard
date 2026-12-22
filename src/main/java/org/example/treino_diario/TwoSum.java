package org.example.treino_diario;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        var nums = new int[]{3,3};
        System.out.println(Arrays.toString(duasContasMap(nums, 6)));
    }

    static int[] duasContas(int[] numeros, int alvo){
        int[] resposta = new int[2];
        for (int i = 0; i < numeros.length; i++){
            for (int j = i + 1; j < numeros.length; j++){
                if (numeros[i] + numeros[j] == alvo){
                    resposta[0] = i;
                    resposta[1] = j;
                    return resposta;
                }
            }
        }
        return resposta;
    }

    static int[] duasContasMap(int[] nums, int target){
        int[] result = new int[2];

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            var falta = target - nums[i];

            if (map.containsKey(falta)){
                result[0] = map.get(falta);
                result[1] = i;

                return result;
            }

            map.put(nums[i], i);
        }

        return result;
    }
}
