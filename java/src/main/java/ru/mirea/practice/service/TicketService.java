
package ru.mirea.practice.service;

import ru.mirea.practice.entity.Patch;
import java.util.Optional;

public interface TicketService {
    Optional<Patch> processTicket(long ticketId, long patchId, String patchVersion);
}