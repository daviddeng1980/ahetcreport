package com.etc.daily.controller;

import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.common.Result;
import com.etc.daily.dto.ServiceCenterDTO;
import com.etc.daily.service.ServiceCenterService;
import com.etc.daily.vo.ServiceCenterVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/center")
@RequiredArgsConstructor
public class ServiceCenterController {

    private final ServiceCenterService centerService;

    @GetMapping("/page")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<PageResult<ServiceCenterVO>> getCenterPage(PageQuery query,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String city) {
        return Result.success(centerService.getCenterPage(query, keyword, city));
    }

    @GetMapping("/list")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<List<ServiceCenterVO>> getCenterList(
            @RequestParam(required = false) String city) {
        return Result.success(centerService.getCenterList(city));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<ServiceCenterVO> getCenterById(@PathVariable Long id) {
        return Result.success(centerService.getCenterById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public Result<Void> createCenter(@Valid @RequestBody ServiceCenterDTO centerDTO) {
        centerService.createCenter(centerDTO);
        return Result.success();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public Result<Void> updateCenter(@PathVariable Long id, @Valid @RequestBody ServiceCenterDTO centerDTO) {
        centerDTO.setId(id);
        centerService.updateCenter(centerDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public Result<Void> deleteCenter(@PathVariable Long id) {
        centerService.deleteCenter(id);
        return Result.success();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('admin')")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        centerService.updateStatus(id, status);
        return Result.success();
    }
}
