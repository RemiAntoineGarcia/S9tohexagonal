package com.formation.simplecash_garcia_remi_antoine.adapters.in.web;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteCourantUpdateDto;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.in.CompteCourantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("CompteCourant")
@RequiredArgsConstructor
public class CompteCourantController {
    private final CompteCourantService compteCourantService;
    @GetMapping
    public List<CompteCourantDto> getAllCompteCourant()
    {
        return compteCourantService.findAll();
    }
    @GetMapping("{id}")
    public CompteCourantDto getById(@PathVariable @Valid Long id)
    {
        return compteCourantService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()).getBody();
    }

    @PostMapping("{ownerId}")
    public CompteCourantDto save(@PathVariable @Valid Long ownerId, @RequestBody @Valid CompteCourantCreateDto dto)
    {return compteCourantService.save(ownerId,dto);}

    @PatchMapping("{id}")
    public ResponseEntity<CompteCourantDto> update(@PathVariable @Valid Long id,@RequestBody @Valid CompteCourantUpdateDto dto)
    {
        return compteCourantService.update(id,dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}/money")
    public ResponseEntity<CompteCourantDto> updateMoney(@PathVariable @Valid Long id,@RequestBody double money)
    {
        return compteCourantService.updateMoney(id,money)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable @Valid Long id)
    {
        if(compteCourantService.delete(id))
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
