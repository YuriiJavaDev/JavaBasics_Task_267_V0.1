package com.yurii.pavlenko;

/**
 * Entry point for managing the smart home system.
 */
public class HouseApp {

    public static void main(String[] args) {
        // Create the parent house object
        House house = new House("Sunny Valley Lane");

        // Create a room tied to the specific house instance
        House.Room room = house.new Room("Master Bedroom");

        // Verify access to both local and parent data
        room.printAddresses();
    }
}