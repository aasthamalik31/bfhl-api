package com.aastha.bfhl_api.service;

import com.aastha.bfhl_api.dto.ResponseDTO;
import java.util.List;

public interface BFHLService {

    ResponseDTO processData(List<String> data);
}