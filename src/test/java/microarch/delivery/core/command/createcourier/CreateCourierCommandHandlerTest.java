package microarch.delivery.core.command.createcourier;

import microarch.delivery.core.domain.model.*;
import microarch.delivery.core.domain.model.aggregate.*;
import microarch.delivery.core.ports.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class CreateCourierCommandHandlerTest {
    @Mock private CourierRepository courierRepository;
    @InjectMocks
    private CreateCourierCommandHandler handler;

    @Test
    void shouldCreateCourierAndReturnId() {
        var command = mock(CreateCourierCommand.class);
        when(command.name()).thenReturn("Alex");

        var id = handler.handle(command);

        var captor = ArgumentCaptor.forClass(Courier.class);
        verify(courierRepository).add(captor.capture());
        var courier = captor.getValue();
        assertThat(id).isNotNull().isEqualTo(courier.getId());
        assertThat(courier.getName()).isEqualTo("Alex");
        assertThat(courier.getLocation()).isEqualTo(Location.create(1, 1));
        assertThat(courier.getAssignments()).isEmpty();
    }

    @Test
    void shouldRejectBlankName() {
        var command = mock(CreateCourierCommand.class);
        when(command.name()).thenReturn(" ");

        assertThatThrownBy(() -> handler.handle(command))
                .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(courierRepository);
    }
}
