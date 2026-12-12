
package ru.mirea.practice.service.impl;

import ru.mirea.practice.entity.Patch;
import ru.mirea.practice.entity.Ticket;
import ru.mirea.practice.repository.Repository;
import ru.mirea.practice.service.TicketService;

import java.util.Optional;

public class TicketServiceImpl implements TicketService {
    private final Repository<Ticket> ticketRepository;
    private final Repository<Patch> patchRepository;

    public TicketServiceImpl(Repository<Ticket> ticketRepository, Repository<Patch> patchRepository) {
        this.ticketRepository = ticketRepository;
        this.patchRepository = patchRepository;
    }

    @Override
    public Optional<Patch> processTicket(long ticketId, long patchId, String patchVersion) {
        return ticketRepository.findById(ticketId).map(ticket -> {
            Patch patch = new Patch(patchId, patchVersion,
                    "Патч по обращению #" + ticketId, ticketId);
            patchRepository.save(patch);
            ticket.setStatus("in_progress");
            ticketRepository.save(ticket);
            return patch;
        });
    }
}