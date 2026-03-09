package org.dany.demo.data

import kotlin.random.Random

private val topCatNames = listOf(
    "Luna", "Milo", "Oliver", "Leo", "Bella",
    "Charlie", "Lily", "Lucy", "Loki", "Max",
    "Willow", "Nala", "Simba", "Mochi", "Cleo",
    "Jasper", "Daisy", "Oreo", "Shadow", "Coco",
    "Poppy", "Oscar", "Pepper", "Felix", "Smokey",
    "Sooty", "Misty", "Tigger", "George", "Alfie",
    "Millie", "Rosie", "Tilly", "Gizmo", "Betty",
    "Max", "Sox", "Fluffy", "Missy", "Sophie",
    "Belle", "Cookie", "Pebbles", "Harry", "Lola",
    "Mia", "Patch", "Ruby", "Bob", "Casper",
    "Ziggy", "Angel", "Bailey", "Fred", "Holly",
    "Maisie", "Billy", "Bonnie", "Freddie", "Princess",
    "Tabitha", "Tinkerbell", "Tommy", "Bobby", "Fifi",
    "Fudge", "Milly", "Snowy", "Tia", "Tom",
    "Annie", "Bertie", "Brian", "Flo", "Jerry",
    "Kitty", "Maisy", "Meg", "Phoebe", "Teddy",
    "Evie", "Florence", "Minnie", "Ollie", "Polly",
    "Pumpkin", "Toby", "Barney", "Boo", "Bubbles",
    "Chloe", "Garfield", "Ginger", "Ginny", "Henry",
    "Izzy", "Joey", "Nemo", "Rio", "Miso"
)

fun getCatName() = topCatNames[Random.nextInt(0, topCatNames.size)]