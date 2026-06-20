package com.practice.transport_20.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.practice.transport_20.model.BusModel;
import com.practice.transport_20.service.BusService;
import java.util.List;

@RestController
// @RestController ব্যবহার করলে মেথডগুলো সরাসরি ডেটা (JSON) রিটার্ন করে।
@RequestMapping("/buses")
// কাজ: এটি এই কন্ট্রোলারের সব এন্ডপয়েন্টের জন্য একটি বেস ইউআরএল (Base URL)
// নির্ধারণ করে।

// উদাহরণ: এই কন্ট্রোলারের ভেতরে যদি কোনো মেথড থাকে, তবে সেই মেথডটি অ্যাক্সেস
// করতে হলে ইউআরএল-এর শুরুতে অবশ্যই /buses থাকতে হবে। যেমন:
// http://localhost:8080/buses/...

public class BusController {

    // @Autowired এর কাজ:
    // এটি Spring Framework-এর একটি শক্তিশালী ফিচার। যখন আপনি কোনো ভেরিয়েবলের উপরে
    // @Autowired ব্যবহার করেন, তখন Spring নিজেই সেই ভেরিয়েবলটির জন্য একটি অবজেক্ট
    // তৈরি করে এবং সেটি আপনার এই কন্ট্রোলারের ভেতরে ইনজেক্ট করে দেয়।

    // কেন এটি ব্যবহার করা হয়?
    // ১. সরাসরি অবজেক্ট তৈরির ঝামেলা নেই: আপনাকে সাধারণত busService = new
    // BusService(); এভাবে অবজেক্ট তৈরি করতে হয় না। Spring নিজেই ব্যাকএন্ডে এটি
    // সামলে নেয়।
    // ২. সহজ মেইনটেইনেন্স: যদি BusService ক্লাসে কোনো পরিবর্তন করতে হয়, তবে আপনাকে
    // কন্ট্রোলারের ভেতরে এসে কোড পরিবর্তন করতে হবে না; Spring স্বয়ংক্রিয়ভাবে সেটি
    // আপডেট করে নেবে।

    @Autowired
    private BusService busService;

    // @GetMapping: ডেটা পাওয়ার জন্য। (Read)

    // GET ALL BUSES =================
    @GetMapping
    public List<BusModel> getAllBuses() {
        return busService.getAllBuses();
    }

    // GET BUS BY ID =================
    @GetMapping("/id/{id}")
    public BusModel getBusById(@PathVariable Long id) {
        return busService.getBusById(id);
    }

    // @PathVariable: যখন আমরা ইউআরএল-এর ভেতর থেকে ভ্যালু নিতে চাই (যেমন:
    // /buses/id/1), তখন এই অ্যানোটেশন ব্যবহার করা হয়।

    // GET BUS BY BUS NUMBER =================
    @GetMapping("/number/{busNumber}")
    public BusModel getBusByBusNumber(@PathVariable String busNumber) {
        return busService.getBusByBusNumber(busNumber);
    }

    // GET BUSES BY ROUTE NAME =================
    @GetMapping("/route/{routeName}")
    public List<BusModel> getBusesByRouteName(@PathVariable String routeName) {
        return busService.getBusesByRouteName(routeName);
    }

    // GET BUSES BY CURRENT LOCATION =================
    @GetMapping("/location/{currentLocation}")
    public List<BusModel> getBusesByCurrentLocation(@PathVariable String currentLocation) {
        return busService.getBusesByCurrentLocation(currentLocation);
    }

    // GET BUSES BY BUS FOR (STUDENT | STAFF | TEACHER) =================
    @GetMapping("/for/{busFor}")
    public List<BusModel> getBusesByBusFor(@PathVariable String busFor) {
        return busService.getBusesByBusFor(busFor);
    }

    // @PostMapping: নতুন ডেটা যোগ করার জন্য। (Create)
    // ADD NEW BUS =================
    @PostMapping
    public BusModel addBus(@RequestBody BusModel bus) {
        return busService.addBus(bus);
    }

    // @RequestBody: যখন আমরা ফ্রন্টএন্ড থেকে একটি পুরো অবজেক্ট (JSON ডাটা) পাঠাই,
    // তখন সেটি গ্রহণ করতে এটি লাগে।

    // @PutMapping: বিদ্যমান ডেটা আপডেট করার জন্য। (Update)
    // UPDATE BUS =================
    @PutMapping("/{id}")
    public BusModel updateBus(@PathVariable Long id, @RequestBody BusModel updatedBus) {
        return busService.updateBus(id, updatedBus);
    }

    // @DeleteMapping: ডেটা ডিলিট করার জন্য। (Delete)
    // DELETE BUS =================
    @DeleteMapping("/{id}")
    public String deleteBus(@PathVariable Long id) {
        return busService.deleteBus(id);
    }
}
