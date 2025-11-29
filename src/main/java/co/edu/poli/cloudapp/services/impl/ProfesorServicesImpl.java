package co.edu.poli.cloudapp.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.poli.cloudapp.dto.ProfesorDTO;
import co.edu.poli.cloudapp.entities.Profesor;
import co.edu.poli.cloudapp.repositries.IProfesorRepository;
import co.edu.poli.cloudapp.services.IProfesorService;

@Service
@Transactional
public class ProfesorServicesImpl implements IProfesorService {
     @Autowired
    private final  IProfesorRepository repoProfesor;
    
    private final  ModelMapper modelMapper;

    public ProfesorServicesImpl(IProfesorRepository repository, ModelMapper modelMapper) {
        this.repoProfesor = repository;
        this.modelMapper = modelMapper;
    }

    @Override
    public ProfesorDTO create(ProfesorDTO profesorDTO) {
        Profesor entidad = modelMapper.map(profesorDTO, Profesor.class);
        Profesor saved = repoProfesor.save(entidad);
        return modelMapper.map(saved, ProfesorDTO.class);
    }

    @Override
    public ProfesorDTO update(Long id, ProfesorDTO estudianteDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public ProfesorDTO findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<ProfesorDTO> findAll() {
       return repoProfesor.findAll().stream()
       .map(e -> modelMapper.map(e, ProfesorDTO.class))
       .collect(Collectors.toList());
    }
}
