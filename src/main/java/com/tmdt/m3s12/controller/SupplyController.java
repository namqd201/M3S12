package com.tmdt.m3s12.controller;

import com.tmdt.m3s12.dto.request.AmountRequest;
import com.tmdt.m3s12.dto.request.CreateSupplyRequest;
import com.tmdt.m3s12.dto.response.ApiResponse;
import com.tmdt.m3s12.model.Supply;
import com.tmdt.m3s12.service.SupplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/supplies")
@RequiredArgsConstructor
public class SupplyController {

    private final SupplyService supplyService;

    @PostMapping
    public ResponseEntity<ApiResponse<Supply>> create(@RequestBody CreateSupplyRequest request) {
        return ResponseEntity.status(201)
                .body(new ApiResponse<>("Created", supplyService.createSupply(request)));
    }

    @PutMapping("/{id}")
    public ApiResponse<Supply> update(@PathVariable Long id,
                                      @RequestBody CreateSupplyRequest request) {
        return new ApiResponse<>("Updated", supplyService.updateSupply(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        supplyService.deleteSupply(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/export")
    public ApiResponse<Void> export(@PathVariable Long id,
                                    @RequestBody AmountRequest request) {
        supplyService.exportSupply(id, request);
        return new ApiResponse<>("Export success", null);
    }

    @PatchMapping("/{id}/import")
    public ApiResponse<Void> importSupply(@PathVariable Long id,
                                          @RequestBody AmountRequest request) {
        supplyService.importSupply(id, request);
        return new ApiResponse<>("Import success", null);
    }
}
