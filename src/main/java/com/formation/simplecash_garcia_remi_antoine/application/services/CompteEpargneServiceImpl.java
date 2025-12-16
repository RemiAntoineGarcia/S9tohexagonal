package com.formation.simplecash_garcia_remi_antoine.application.services;

import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneCreateDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneDto;
import com.formation.simplecash_garcia_remi_antoine.dto.CompteEpargneUpdateDto;
import com.formation.simplecash_garcia_remi_antoine.domain.model.Client;
import com.formation.simplecash_garcia_remi_antoine.domain.model.CompteEpargneEntity;
import com.formation.simplecash_garcia_remi_antoine.mapper.CompteEpargneMapper;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.out.ClientRepository;
import com.formation.simplecash_garcia_remi_antoine.domain.ports.out.CompteEpargneRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompteEpargneServiceImpl implements com.formation.simplecash_garcia_remi_antoine.domain.ports.in.CompteEpargneService {
    private final CompteEpargneRepository repository;
    private final CompteEpargneMapper mapper;
    private final ClientRepository clientRepository;

    @PostConstruct
    private void initDb() {
        // No initial data for CompteEpargne
    }
    @Override
    public List<CompteEpargneDto> findAll()
    {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Optional<CompteEpargneDto> getById(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public CompteEpargneDto save(long ownerId, CompteEpargneCreateDto dto) {
        Optional<Client> client = clientRepository.findById(ownerId);
        if ((client.isEmpty()) || (client.get().getEpargneCompte() == -1))
        {return null;}

        CompteEpargneEntity entity = mapper.ToEntity(dto);
        entity = repository.save(entity);
        client.get().setEpargneCompte(entity.getId());
        return mapper.toDto(entity);
    }

    @Override
    public Optional<CompteEpargneDto> update(Long id, CompteEpargneUpdateDto dto) {
        return repository.findById(id).map(
                existingCompteEpargne ->{ mapper.updateEntity(existingCompteEpargne, dto);
                return mapper.toDto(repository.save(existingCompteEpargne));}
        );
    }

    @Override
    public Optional<CompteEpargneDto> updateMoney(Long id, double money) {
        return repository.findById(id).map(
                existingCompteEpargne ->
                {
                    existingCompteEpargne.setSolde(existingCompteEpargne.getSolde() + (long)money);
                    return mapper.toDto(repository.save(existingCompteEpargne));
                }

        );
    }

    @Override
    public Boolean delete(Long id) {
        return repository.findById(id).map(existingCompteEpargne -> {repository.delete(existingCompteEpargne);
            return true;
        }).orElse(false);

    }

}
