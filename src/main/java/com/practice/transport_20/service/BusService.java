package com.practice.transport_20.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.practice.transport_20.model.BusModel;

@Service
public class BusService {

        private final List<BusModel> buses = new ArrayList<>();

        // List<BusModel>: এটি একটি লিস্ট (List), যা একাধিক BusModel অবজেক্ট ধারণ করতে
        // পারে।

        // new ArrayList<>(): এটি একটি অ্যারে লিস্ট তৈরি করছে যেখানে আপনি আপনার বাসের
        // ডেটাগুলো add() করতে পারবেন।

        // final কীওয়ার্ড: final ব্যবহার করার ফলে buses ভেরিয়েবলটির রেফারেন্স পরিবর্তন
        // করা যাবে না। অর্থাৎ, আপনি চাইলে লিস্টের ভেতর ডেটা যোগ বা বিয়োগ করতে পারবেন
        // (add বা remove), কিন্তু আপনি সম্পূর্ণ লিস্টটিকে অন্য কোনো নতুন ArrayList-এর
        // সাথে রি-অ্যাসাইন করতে পারবেন না।

        // এটি একটি ইন-মেমোরি (In-memory) স্টোরেজ। প্রজেক্টের শুরুতে বা ছোট প্রোটোটাইপ
        // হিসেবে এটি ব্যবহার করা সহজ। তবে বাস্তব অ্যাপ্লিকেশনে আমরা SQL বা MongoDB
        // ব্যবহার করি।

        private Long nextId = 1L;
        // কাজ: এটি একটি কাউন্টার হিসেবে কাজ করছে।

        // কেন প্রয়োজন: যখনই আপনি নতুন কোনো বাস লিস্টে যোগ করবেন, তখন তাকে একটি ইউনিক
        // আইডি (Unique ID) দেওয়ার প্রয়োজন হয়।

        // 1L: এখানে L মানে হলো এটি একটি Long টাইপের ডাটা। যখনই নতুন একটি বাস সেভ করবেন,
        // আপনি nextId এর মান ১ বাড়িয়ে দেবেন (যেমন: nextId++), যাতে পরবর্তী বাসটির আইডি
        // ২ হয়।

        // GET ALL BUSES =================
        public List<BusModel> getAllBuses() {
                return buses;
        }
        
        // getAllBuses(): কোনো লজিক ছাড়াই পুরো লিস্ট রিটার্ন করে।

        // GET BUS BY ID =================
        public BusModel getBusById(Long id) {
                for (BusModel bus : buses) {
                        if (bus.getId().equals(id)) {
                                return bus;
                        }
                }
                return null;
        }
        // getBusById(...): একটি লুপ চালিয়ে চেক করছে বাসের আইডি আমাদের দেওয়া আইডির সাথে
        // মিলে কি না।

        // GET BUS BY BUS NUMBER =================
        public BusModel getBusByBusNumber(String busNumber) {
                for (BusModel bus : buses) {
                        if (bus.getBusNumber().equalsIgnoreCase(busNumber)) {
                                return bus;
                        }
                }
                return null;
        }
        // getBusByBusNumber(...): equalsIgnoreCase ব্যবহার করা হয়েছে যাতে ছোট বা বড়
        // হাতের অক্ষরের পার্থক্য থাকলেও বাস খুঁজে পাওয়া

        // GET BUSES BY ROUTE NAME =================
        public List<BusModel> getBusesByRouteName(String routeName) {
                List<BusModel> matchedBuses = new ArrayList<>();
                for (BusModel bus : buses) {
                        if (bus.getRouteName().equalsIgnoreCase(routeName)) {
                                matchedBuses.add(bus);
                        }
                }
                return matchedBuses;
        }

        // GET BUSES BY CURRENT LOCATION =================
        public List<BusModel> getBusesByCurrentLocation(String currentLocation) {
                List<BusModel> matchedBuses = new ArrayList<>();
                for (BusModel bus : buses) {
                        if (bus.getCurrentLocation().equalsIgnoreCase(currentLocation)) {
                                matchedBuses.add(bus);
                        }
                }
                return matchedBuses;
        }

        // GET BUSES BY BUS FOR (STUDENT | STAFF | TEACHER) =================
        public List<BusModel> getBusesByBusFor(String busFor) {
                List<BusModel> matchedBuses = new ArrayList<>();
                for (BusModel bus : buses) {
                        if (bus.getBusFor() != null && bus.getBusFor().equalsIgnoreCase(busFor)) {
                                matchedBuses.add(bus);
                        }
                }
                return matchedBuses;
        }

        // ADD NEW BUS =================
        public BusModel addBus(BusModel bus) {
                bus.setId(nextId);
                nextId++;
                buses.add(bus);
                return bus;
        }
        // addBus(...): প্রথমে nextId বসিয়ে বাসটিকে লিস্টে যুক্ত করে। nextId++ করার ফলে
        // পরের বাসের আইডি বেড়ে যায়।

        // UPDATE BUS =================
        public BusModel updateBus(Long id, BusModel updatedBus) {
                for (BusModel bus : buses) {
                        if (bus.getId().equals(id)) {
                                bus.setBusNumber(updatedBus.getBusNumber());
                                bus.setRouteName(updatedBus.getRouteName());
                                bus.setDriverName(updatedBus.getDriverName());
                                bus.setDriverPhone(updatedBus.getDriverPhone());
                                bus.setCapacity(updatedBus.getCapacity());
                                bus.setAvailableSeats(updatedBus.getAvailableSeats());
                                bus.setCurrentLocation(updatedBus.getCurrentLocation());
                                bus.setSchedule(updatedBus.getSchedule());
                                bus.setSemester(updatedBus.getSemester());
                                bus.setStatus(updatedBus.getStatus());
                                bus.setBusType(updatedBus.getBusType());
                                bus.setBusFor(updatedBus.getBusFor());
                                return bus;
                        }
                }
                return null;
        }
        // updateBus(...): প্রথমে লুপ চালিয়ে বাসটি খুঁজে বের করে, তারপর নতুন তথ্যের সাথে
        // পুরনো তথ্য set মেথডের মাধ্যমে রিপ্লেস করে।

        // DELETE BUS =================
        public String deleteBus(Long id) {
                for (BusModel bus : buses) {
                        if (bus.getId().equals(id)) {
                                buses.remove(bus);
                                return "Bus deleted successfully";
                        }
                }
                return "Bus not found";
        }
        // deleteBus(...): আইডি চেক করে লিস্ট থেকে রিমুভ করে দেয়।
}
