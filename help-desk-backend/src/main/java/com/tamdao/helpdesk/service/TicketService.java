package com.tamdao.helpdesk.service;

import com.tamdao.helpdesk.entity.Ticket;
import com.tamdao.helpdesk.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    @Transactional
    public Ticket createTicket(Ticket ticket) {
        ticket.setId(null);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket updateTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElse(null);
    }

    public Ticket getTicketByEmailId(String username) {
        return ticketRepository.findByEmail(username)
                .orElse(null);
    }
}
