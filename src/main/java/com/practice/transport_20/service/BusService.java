package com.practice.transport_20.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.practice.transport_20.model.BusModel;

@Service
public class BusService {
        private final List<BusModel> buses = new ArrayList<>();
        private Long nextId = 1L;
}
