package com.miiList.order.api.contract;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.miiList.order.api.dto.OrderRequest;
import com.miiList.order.api.dto.OrderResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;


@Tag(name = "Orders", description = "API to manage products orders")
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public interface IOrderApi {

    @Operation(summary = "Gets order list")
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Orders listed successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = OrderResponse.class)
            )
        )
    })
    @GetMapping
    List<OrderResponse> orders();

    @Operation(summary = "Remove order")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Order removed"),
        @ApiResponse(responseCode = "404", description = "Order not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteOrder(
        @Parameter(description = "Order ID")
        @PathVariable Long id
    );

    @Operation(summary = "Add new order")
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Order created",
            content = @Content(schema = @Schema(implementation = OrderResponse.class))
        ),
        @ApiResponse(responseCode = "400", description = "Invalid data", content = @Content)
    })
    @PostMapping
    ResponseEntity<OrderResponse> addOrder(
        @Valid @RequestBody OrderRequest order
    );
}