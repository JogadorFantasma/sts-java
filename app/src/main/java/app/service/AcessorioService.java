package app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.entity.Acessorio;
import app.repository.AcessorioRepository;

@Service
public class AcessorioService {
	
	@Autowired
	private AcessorioRepository acessorioRepository;
	
	
	public String save(Acessorio acessorio) {
	    this.acessorioRepository.save(acessorio);
        return "Acessório salvo com sucesso!";
	}
	
	public String update(Acessorio acessorio, Long id) {
		acessorio.setId(id);
		this.acessorioRepository.save(acessorio);
		return "Acessório atualizado com sucesso!";
	}
	
	public String deleteById(Long id) {
		this.acessorioRepository.deleteById(id);
		return "Acessório deletado com sucesso!";
	}
	
	public List<Acessorio> findAll(){
		List<Acessorio> lista= this.acessorioRepository.findAll();
		return lista;
	}
	
	public Acessorio findById(Long id) {
		Optional<Acessorio> acessorio = this.acessorioRepository.findById(id);
		if(acessorio.isPresent())
			return acessorio.get();
		else
			return null;
	}
}
