package microarch.delivery.core.command.movecourier;

import java.util.UUID;

public record MoveCourierCommand(UUID courierId, Integer x, Integer y) {
}