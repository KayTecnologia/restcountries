package restcountries.service;

import com.restcountries.entity.Country;
import com.restcountries.repository.CountryRepository;
import com.restcountries.service.CountryService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.Mockito.*;

public class CountryServiceTest {

    @Mock
    private CountryRepository repository;

    @InjectMocks
    private CountryService service;

    @Test
    void shouldCreateCountry() {

        Country country = Country.builder()
                .name("Brazil")
                .capital("Brasilia")
                .continent("South America")
                .population(200000000L)
                .build();

        repository.save(country);

        verify(repository, times(1)).save(country);
    }
}
