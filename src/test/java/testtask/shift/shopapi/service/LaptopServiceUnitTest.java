package testtask.shift.shopapi.service;

import org.junit.jupiter.api.Test;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import testtask.shift.shopapi.repository.LaptopRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class LaptopServiceUnitTest {

    @Test
    void throwsNotFoundWhenLaptopDoesNotExist() {
        LaptopRepository repository = mock(LaptopRepository.class);
        when(repository.findById(42L)).thenReturn(Optional.empty());
        LaptopServiceImpl service = new LaptopServiceImpl(repository);

        ResourceNotFoundException error = assertThrows(
                ResourceNotFoundException.class, () -> service.getLaptop(42L));

        assertEquals("Laptop not found", error.getMessage());
    }
}
