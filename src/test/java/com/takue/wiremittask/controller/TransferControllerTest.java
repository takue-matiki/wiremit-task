package com.takue.wiremittask.controller;

import com.takue.wiremittask.dto.TransferResponse;
import com.takue.wiremittask.entity.TransferStatus;
import com.takue.wiremittask.service.TransferService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransferController.class)
class TransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransferService transferService;

    // TEST 1: CREATE VALID TRANSFER
    @Test
    void shouldCreateTransferSuccessfully() throws Exception {

        TransferResponse response = new TransferResponse(
                11L,
                1L,
                1L,
                new BigDecimal("100.00"),
                new BigDecimal("3.00"),
                new BigDecimal("103.00"),
                TransferStatus.PENDING,
                OffsetDateTime.now()
        );

        given(transferService.createTransfer(any()))
                .willReturn(response);

        mockMvc.perform(post("/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "customerId": 1,
                            "recipientId": 1,
                            "amount": 100.00
                        }
                        """))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(11))
                .andExpect(jsonPath("$.fee").value(3.00))
                .andExpect(jsonPath("$.total").value(103.00))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    // TEST 2: REJECT INVALID AMOUNT
    @Test
    void shouldRejectInvalidTransferAmount() throws Exception {

        mockMvc.perform(post("/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "customerId": 1,
                            "recipientId": 1,
                            "amount": 5.00
                        }
                        """))

                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").exists());

        verify(transferService, never())
                .createTransfer(any());
    }

    // TEST 3: GET EXISTING TRANSFER
    @Test
    void shouldRetrieveTransferSuccessfully() throws Exception {

        TransferResponse response = new TransferResponse(
                1L,
                1L,
                1L,
                new BigDecimal("50.00"),
                new BigDecimal("2.00"),
                new BigDecimal("52.00"),
                TransferStatus.PENDING,
                OffsetDateTime.now()
        );

        given(transferService.getTransfer(1L))
                .willReturn(response);

        mockMvc.perform(get("/transfers/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.amount").value(50.00))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }
}