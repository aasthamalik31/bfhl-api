package com.aastha.bfhl_api.controller;

import com.aastha.bfhl_api.dto.RequestDTO;
import com.aastha.bfhl_api.dto.ResponseDTO;
import com.aastha.bfhl_api.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @PostMapping("/bfhl")
    public ResponseDTO process(@RequestBody RequestDTO request) {

        return bfhlService.processData(request.getData());
    }
}