package microarch.delivery.core.query.getnotcompletedorders;

import java.util.UUID;

public record OrderDto(UUID id, int locationX, int locationY) {
}