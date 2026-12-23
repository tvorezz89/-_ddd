package microarch.delivery.core.command.completeorder;

import java.util.UUID;

public record CompleteOrderCommand(UUID courierId, UUID orderId) {
}