package com.dicoding.exam.exam4

// TODO
open class Car(val brand: String, val year: Int) {
    open fun getCarInfo(): String {
        return "$brand keluaran tahun $year"
    }
}

// TODO
class ElectricCar(mBrand: String, mYear: Int, val batteryCapacity: Int) : Car(mBrand, mYear) {
    override fun getCarInfo(): String {
        return "${super.getCarInfo()} dengan kapasitas baterai $batteryCapacity kWh"
    }
}