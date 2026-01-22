package com.example.menuapp.data.remote

import com.example.menuapp.data.model.MenuItem

class MenuApi : ApiService {

    override suspend fun getMenuList(): List<MenuItem> {
        return listOf(
            MenuItem(1, "Pizza", "Cheese pizza", "image_pizza"),
            MenuItem(2, "Burger", "Veg burger", "image_burger"),
            MenuItem(3, "Pasta", "Italian pasta", "image_pasta"),
            MenuItem(4, "Sandwich", "Grilled sandwich", "image_sandwich"),
            MenuItem(5, "Coffee", "Hot coffee", "image_coffee")
        )
    }
}