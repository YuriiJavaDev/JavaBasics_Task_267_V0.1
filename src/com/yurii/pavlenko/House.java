package com.yurii.pavlenko;

/**
 * Represents a physical house with a global address.
 */
public class House {
    private String houseAddress;

    /**
     * Initializes the house with its location.
     */
    public House(String houseAddress) {
        this.houseAddress = houseAddress;
    }

    /**
     * Inner class representing a specific room within this house.
     */
    public class Room {
        private String roomIdentifier;

        /**
         * Initializes a room within the specific house instance.
         */
        public Room(String roomIdentifier) {
            this.roomIdentifier = roomIdentifier;
        }

        /**
         * Prints both the room identifier and the parent house address.
         */
        public void printAddresses() {
            // Using this. to refer to the inner class field
            System.out.println("Room: " + this.roomIdentifier);

            // Using House.this to refer to the outer class field
            System.out.println("House: " + House.this.houseAddress);
        }
    }
}