package tn.esprit.spring.TPCafeAlaaTahri.mapper;

import org.mapstruct.Mapper;
import tn.esprit.spring.TPCafeAlaaTahri.dto.AdresseResponse;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;

@Mapper(componentModel = "spring")
public interface AdresseMapper {
    static Adresse toEntity(AdresseResponse response) {
    }

    static AdresseResponse toDto(Adresse adresse);

    Adresse todentity(AdresseResponse adresseResponse);
}