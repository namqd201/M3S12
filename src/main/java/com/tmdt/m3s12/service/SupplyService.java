package com.tmdt.m3s12.service;

import com.tmdt.m3s12.dto.request.AmountRequest;
import com.tmdt.m3s12.dto.request.CreateSupplyRequest;
import com.tmdt.m3s12.exception.BadRequestException;
import com.tmdt.m3s12.model.Supply;
import com.tmdt.m3s12.model.Transaction;
import com.tmdt.m3s12.model.TransactionType;
import com.tmdt.m3s12.repository.SupplyRepository;
import com.tmdt.m3s12.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplyService {

    private final SupplyRepository supplyRepository;
    private final TransactionRepository transactionRepository;

    public Supply createSupply(CreateSupplyRequest request) {

        if (request.getName() == null || request.getName().isBlank()) {
            throw new BadRequestException("Tên vật tư không được để trống");
        }

        Supply supply = new Supply();
        supply.setName(request.getName());
        supply.setSpecification(request.getSpecification());
        supply.setProvider(request.getProvider());
        supply.setQuantity(0);
        supply.setIsDeleted(false);

        Supply saved = supplyRepository.save(supply);

        log.info("Đã tạo mới vật tư: {} với ID: {}", saved.getName(), saved.getId());

        return saved;
    }

    public Supply updateSupply(Long id, CreateSupplyRequest request) {

        Supply supply = findActiveSupply(id);

        supply.setName(request.getName());
        supply.setSpecification(request.getSpecification());
        supply.setProvider(request.getProvider());

        return supplyRepository.save(supply);
    }


    public void deleteSupply(Long id) {

        Supply supply = findActiveSupply(id);

        supply.setIsDeleted(true);
        supplyRepository.save(supply);
    }

    public void exportSupply(Long id, AmountRequest request) {

        Supply supply = findActiveSupply(id);

        if (supply.getQuantity() < request.getAmount()) {
            log.error("Thất bại khi xuất kho ID {}: Yêu cầu {}, hiện có {}",
                    id, request.getAmount(), supply.getQuantity());

            throw new BadRequestException("Số lượng tồn kho không đủ để xuất");
        }

        supply.setQuantity(supply.getQuantity() - request.getAmount());
        supplyRepository.save(supply);

        saveTransaction(supply, request.getAmount(), TransactionType.EXPORT);
    }

    public void importSupply(Long id, AmountRequest request) {

        Supply supply = findActiveSupply(id);

        int oldQuantity = supply.getQuantity();
        supply.setQuantity(oldQuantity + request.getAmount());

        supplyRepository.save(supply);

        log.info("Nhập kho ID {}, số lượng +{}, tồn cũ {}",
                id, request.getAmount(), oldQuantity);

        saveTransaction(supply, request.getAmount(), TransactionType.IMPORT);
    }

    private Supply findActiveSupply(Long id) {
        return supplyRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vật tư"));
    }

    private void saveTransaction(Supply supply, int amount, TransactionType type) {

        Transaction transaction = new Transaction();
        transaction.setSupply(supply);
        transaction.setAmount(amount);
        transaction.setType(type);
        transaction.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(transaction);
    }
}
