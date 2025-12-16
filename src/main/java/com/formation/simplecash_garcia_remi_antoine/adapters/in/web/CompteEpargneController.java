package com.formation.simplecash_garcia_remi_antoine.adapters.in.web;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneUpdateDto;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.in.CompteEpargneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("CompteEpargne")
@RequiredArgsConstructor
public class CompteEpargneController {
    private final CompteEpargneService compteEpargneService;
    @GetMapping
    public List<CompteEpargneDto> getAllCompteEpargne()
    {
        return compteEpargneService.findAll();
    }
    @GetMapping("{id}")
    public CompteEpargneDto getById(@PathVariable @Valid Long id)
    {
        return compteEpargneService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()).getBody();
    }

    @PostMapping("{ownerId}")
    public CompteEpargneDto save(@PathVariable @Valid Long ownerId, @RequestBody @Valid CompteEpargneCreateDto dto)
    {return compteEpargneService.save(ownerId,dto);}

    @PatchMapping("{id}")
    public ResponseEntity<CompteEpargneDto> update(@PathVariable @Valid Long id,@RequestBody @Valid CompteEpargneUpdateDto dto)
    {
        return compteEpargneService.update(id,dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}/money")
    public ResponseEntity<CompteEpargneDto> updateMoney(@PathVariable @Valid Long id,@RequestBody double money)
    {
        return compteEpargneService.updateMoney(id,money)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable @Valid Long id)
    {
        if(compteEpargneService.delete(id))
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
