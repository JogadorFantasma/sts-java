package app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.entity.Acessorio;
import app.entity.Marca;
import app.repository.AcessorioRepository;
import app.repository.MarcaRepository;

@Service
public class MarcaService {
	
	@Autowired
	private MarcaRepository marcaRepository;
	
	
	public String save(Marca marca) {
	    this.marcaRepository.save(marca);
        return "Marca salva com sucesso!";
	}
	
	public String update(Marca marca, Long id) {
		marca.setId(id);
		this.marcaRepository.save(marca);
		return "Marca atualizada com sucesso!";
	}
	
	public String deleteById(Long id) {
		this.marcaRepository.deleteById(id);
		return "Marca deletada com sucesso!";
	}
	
	public List<Marca> findAll(){
		List<Marca> lista= this.marcaRepository.findAll();
		return lista;
	}
	
	public Marca findById(Long id) {
		Optional<Marca> marca = this.marcaRepository.findById(id);
		if(marca.isPresent())
			return marca.get();
		else
			return null;
	}
}
