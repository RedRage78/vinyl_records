package edu.cscc.controller;//project package link

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import edu.cscc.model.Records;
import edu.cscc.repository.RecordsRepository;//link to repository that links to the Records class
import jakarta.validation.Valid;


@Controller
public class RecordsController {
	
	@Autowired
	private RecordsRepository recordsRepository;
	
	@GetMapping("/records")
	public String getProfiles(Model model) {
		long count = recordsRepository.count();
		model.addAttribute("records", recordsRepository.findAll());
		model.addAttribute("count", count);
		

		return "records";
	}
	
	@GetMapping("/records/{id}")
	public String getProfile(@PathVariable long id, Model model) {
		var record = recordsRepository.findById(id).orElse(null);
		if(record == null) {
			return "record-not-found";
		}
		model.addAttribute("record", record);
		
		return "record";
	}
	
	@GetMapping("/add-record")
	public String showAddRecordForm(Model model) {
	    model.addAttribute("record", new Records());
	    return "add-record";   
	}

	@PostMapping("/add-record")
	public String postRecord(@Valid @ModelAttribute("record") Records record, BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "add-record";
		}
	    Records saved = recordsRepository.save(record);
	    return "redirect:/records/" + saved.getId();
	}



}
