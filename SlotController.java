package turfbooking;

import turfbooking.Slot;
import turfbooking.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/slots")
@CrossOrigin("*")
public class SlotController {

    @Autowired
    private SlotService slotService;

    // GET
    @GetMapping
    public List<Slot> getSlots() {
        return slotService.getAllSlots();
    }

    // POST
    @PostMapping
    public Slot addSlot(@RequestBody Slot slot) {
        return slotService.addSlot(slot);
    }

    // PUT
    @PutMapping("/{id}")
    public Slot updateSlot(@PathVariable Long id,
                           @RequestBody Slot slot) {

        return slotService.updateSlot(id, slot);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteSlot(@PathVariable Long id) {
        slotService.deleteSlot(id);
    }
}