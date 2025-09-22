package pe.com.busapi.restcontroller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.busapi.dto.BusDTO;
import pe.com.busapi.service.BusService;

import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusRestController {

    private final BusService service;

    public BusRestController(BusService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<BusDTO>> findAll(@PageableDefault(page = 0,size = 5) Pageable pageable) {
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

}
