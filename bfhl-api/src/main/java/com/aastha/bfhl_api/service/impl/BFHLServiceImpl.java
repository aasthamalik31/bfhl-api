package com.aastha.bfhl_api.service.impl;

import com.aastha.bfhl_api.dto.ResponseDTO;
import com.aastha.bfhl_api.service.BFHLService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO processData(List<String> data) {

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;

        StringBuilder letters = new StringBuilder();

        for (String item : data) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);

                sum += num;

                if (num % 2 == 0)
                    even.add(item);
                else
                    odd.add(item);

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                letters.append(item);

            } else {

                special.add(item);
            }
        }

        String concat = alternateCaps(
                letters.reverse().toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        response.setUser_id("aastha_malik_24062026");

        response.setEmail("aastha1756.be23@chitkara.edu.in");

        response.setRoll_number("2310991756");

        response.setOdd_numbers(odd);

        response.setEven_numbers(even);

        response.setAlphabets(alphabets);

        response.setSpecial_characters(special);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(concat);

        return response;
    }

    private String alternateCaps(String str) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            if (i % 2 == 0)
                result.append(
                        Character.toUpperCase(str.charAt(i))
                );
            else
                result.append(
                        Character.toLowerCase(str.charAt(i))
                );
        }

        return result.toString();
    }
}