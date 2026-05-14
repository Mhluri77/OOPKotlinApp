package com.example.oopkotlinapp

class Person {
    // Private variables
    private var name: String = ""
    private var age: Int = 0
    private var address: String = ""

    // Getter and Setter for name
    fun getName(): String {
        return name
    }
    fun setName(newName: String) {
        name = newName
    }

    // Getter and Setter for age
    fun getAge(): Int {
        return age
    }
    fun setAge(newAge: Int) {
        if (newAge >= 0) { // validation
            age = newAge
        }
    }

    // Getter and Setter for address
    fun getAddress(): String {
        return address
    }
    fun setAddress(newAddress: String) {
        address = newAddress
    }
}
