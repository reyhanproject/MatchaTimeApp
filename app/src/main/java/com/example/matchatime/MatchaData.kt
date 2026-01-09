package com.example.matchatime

object MatchaData {
    val listData: ArrayList<MatchaDrink>
        get() {
            val list = arrayListOf<MatchaDrink>()

            // FOOD
            list.add(MatchaDrink("Matcha Croffle", "Crispy croissant waffle.", "$15.00", R.drawable.matcha_croffle, "Food"))

            // DRINK
            list.add(MatchaDrink("Matcha Dirty", "Espresso meets matcha.", "$15.00", R.drawable.matcha_dirty, "Drink"))
            list.add(MatchaDrink("Matcha Affogato", "Matcha with vanilla ice cream.", "$15.00", R.drawable.matcha_affogato, "Drink"))
            list.add(MatchaDrink("Matcha Almond", "Latte with almond toppings.", "$15.00", R.drawable.matcha_almond, "Drink"))
            list.add(MatchaDrink("Matcha Latte", "Pure matcha with fresh milk.", "$12.00", R.drawable.matcha_dirty, "Drink"))
            list.add(MatchaDrink("Matcha Smoothie", "Refreshing blended matcha.", "$14.00", R.drawable.matcha_affogato, "Drink"))

            // TRADITIONAL
            list.add(MatchaDrink("Matcha Mochi", "Chewy Japanese mochi.", "$15.00", R.drawable.matcha_mochi, "Traditional"))

            // CAKE & COOKIES
            list.add(MatchaDrink("Matcha Brownies", "Melting matcha brownies.", "$15.00", R.drawable.matcha_brownies, "Cake"))
            list.add(MatchaDrink("Matcha Mille Crepe", "Thin layered matcha cake.", "$15.00", R.drawable.matcha_mille, "Cake"))
            list.add(MatchaDrink("Matcha Tiramisu", "Italian matcha dessert.", "$15.00", R.drawable.matcha_tiramisu, "Cake"))
            list.add(MatchaDrink("Matcha Cheesecake", "Creamy matcha cheesecake.", "$18.00", R.drawable.matcha_brownies, "Cake"))
            list.add(MatchaDrink("Matcha Macaron", "Sweet matcha macaron.", "$10.00", R.drawable.matcha_mochi, "Cake"))
            list.add(MatchaDrink("Matcha Pudding", "Silky smooth pudding.", "$8.00", R.drawable.matcha_croffle, "Cake"))
            list.add(MatchaDrink("Matcha Roll Cake", "Soft sponge roll cake.", "$16.00", R.drawable.matcha_mille, "Cake"))
            list.add(MatchaDrink("Matcha Lava Cake", "Gooey molten matcha center.", "$20.00", R.drawable.matcha_tiramisu, "Cake"))

            return list
        }
}