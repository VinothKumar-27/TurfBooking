package turfbooking;

import turfbooking.Slot;
import turfbooking.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {

    @Autowired
    private SlotRepository slotRepository;

    // GET ALL
    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }

    // POST
    public Slot addSlot(Slot slot) {
        return slotRepository.save(slot);
    }

    // PUT
    public Slot updateSlot(Long id, Slot updatedSlot) {

        Slot slot = slotRepository.findById(id).orElse(null);

        if (slot != null) {
            slot.setCustomerName(updatedSlot.getCustomerName());
            slot.setDate(updatedSlot.getDate());
            slot.setTime(updatedSlot.getTime());
            slot.setPrice(updatedSlot.getPrice());

            return slotRepository.save(slot);
        }

        return null;
    }

    // DELETE
    public void deleteSlot(Long id) {
        slotRepository.deleteById(id);
    }
}