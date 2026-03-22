package com.ueg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ueg.exception.ResourceNotFoundException;
import com.ueg.model.Automovel;
import com.ueg.repository.AutomovelRepository;

@RequestMapping("/cautomovel")
@RestController
@CrossOrigin(origins="*")
public class AutomovelController {

	@Autowired
	private AutomovelRepository arep;

	@GetMapping("/automovel")
	public List<Automovel> listar() {
		return this.arep.findAll(Sort.by(Sort.Direction.DESC, "codigo"));
	}

	@GetMapping("/automovel/{id}")
	public ResponseEntity<Automovel> consultar(@PathVariable Long id) {
		Automovel automovel = this.arep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Automóvel não encontrado: " + id));
		return ResponseEntity.ok(automovel);
	}

	@PostMapping("/automovel")
	public Automovel inserir(@RequestBody Automovel automovel) {
		return this.arep.save(automovel);
	}

	@DeleteMapping("/automovel/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		Automovel automovel = this.arep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Automóvel não encontrado: " + id));

		this.arep.delete(automovel);
		return ResponseEntity.noContent().build();
	}
}