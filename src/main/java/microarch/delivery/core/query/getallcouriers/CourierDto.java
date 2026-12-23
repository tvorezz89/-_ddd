package microarch.delivery.core.query.getallcouriers;

import java.util.UUID;

public record CourierDto(UUID id, String name, int locationX, int locationY) {
}
