package app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.entity.Carro;
import app.repository.CarroRepository;

@Service
public class CarroService {
	
	@Autowired
	private CarroRepository carroRepository;
	
	
	public String save(Carro carro) {
	    this.carroRepository.save(carro);
        return "Carro salvo com sucesso!";
	}
	
	public String update(Carro carro, Long id) {
		carro.setId(id);
		this.carroRepository.save(carro);
		return "Carro atualizado com sucesso!";
	}
	
	public String deleteById(Long id) {
		this.carroRepository.deleteById(id);
		return "Carro deletado com sucesso!";
	}
	
	public List<Carro> findAll(){
		List<Carro> lista = this.carroRepository.findAll();
		return lista;
	}
	
	public Carro findById(Long id) {
		Optional<Carro> carro = this.carroRepository.findById(id);
		if(carro.isPresent())
			return carro.get();
		else
			return null;
	}
}
