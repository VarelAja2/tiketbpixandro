package com.example.eticketapp.ui.user.tiket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.eticketapp.R
import com.example.eticketapp.data.model.Ticket

class TicketFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_ticket, container, false)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerTicket)

        val dummyData = listOf(
            Ticket("Konser Musik", "12 Mei 2026", "Rp 150.000"),
            Ticket("Bioskop Premiere", "20 Mei 2026", "Rp 50.000"),
            Ticket("Travel Bandung-Jakarta", "25 Mei 2026", "Rp 100.000")
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = TicketAdapter(dummyData)

        return view
    }
}
