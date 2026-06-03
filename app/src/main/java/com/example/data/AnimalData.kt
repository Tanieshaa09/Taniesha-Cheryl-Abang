package com.example.data

import androidx.compose.ui.graphics.Color

data class Animal(
    val id: String,
    val name: String,
    val scientificName: String,
    val emoji: String,
    val habitatId: String,
    val habitatName: String,
    val characteristics: List<String>,
    val adaptations: List<String>,
    val interestingFacts: List<String>,
    val soundName: String,
    val colorTheme: Color,
    val secondaryColor: Color,
    val cardBackground: Color
)

data class QuizQuestion(
    val animalId: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

object ZooData {
    val animals = listOf(
        Animal(
            id = "camel",
            name = "Camel",
            scientificName = "Camelus dromedarius",
            emoji = "🐪",
            habitatId = "desert",
            habitatName = "Desert",
            characteristics = listOf(
                "Two long rows of curly double eyelashes to keep out sand.",
                "Padded feet with leathery soles that spread out to easily walk on loose deserts.",
                "Thick, shaggy coat that helps shade them from intense sun heat."
            ),
            adaptations = listOf(
                "Stores fat (not water!) in its hump, which can be turned into energy when food is hard to find.",
                "Can close its nostrils completely during sandstorms so sand doesn't enter its nose.",
                "Can go for several weeks without drinking any water at all!"
            ),
            interestingFacts = listOf(
                "A thirsty camel can drink 30 gallons (113 liters) of water in just 13 minutes!",
                "Their body temperature can change naturally from 93°F to 105°F so they don't sweat away their water.",
                "They are called the 'Ships of the Desert' because they carry heavy loads across sandy oceans of dunes."
            ),
            soundName = "Camel Grunt",
            colorTheme = Color(0xFFE6A145), // Sand/Amber Gold
            secondaryColor = Color(0xFFD35400), // Terracotta
            cardBackground = Color(0xFFFFF6E4)
        ),
        Animal(
            id = "tiger",
            name = "Tiger",
            scientificName = "Panthera tigris",
            emoji = "🐅",
            habitatId = "rainforest",
            habitatName = "Rainforest",
            characteristics = listOf(
                "Beautiful orange coat patterns lined with solid dark vertical stripes.",
                "Extra-long sensory whiskers to navigate dense jungle brushes in pitch darkness.",
                "Soft, thick padded paws that silences their footsteps when stalking prey."
            ),
            adaptations = listOf(
                "Unique striped coat acts as perfect camouflage, blending into jungle plant shadows.",
                "Incredibly strong muscular legs allowing high speed leaps up to 30 feet in length!",
                "Super night-vision that is six times better than a human's night-vision."
            ),
            interestingFacts = listOf(
                "Unlike most pet cats, tigers are amazing swimmers and love playing in forest rivers to cool off!",
                "No two tigers have the exact same stripe pattern – they are as unique as human fingerprints!",
                "The roar of an adult tiger is so loud that it can be heard from over 2 miles (3 kilometers) away!"
            ),
            soundName = "Tiger Roar",
            colorTheme = Color(0xFF2E7D32), // Emerald Jungle Green
            secondaryColor = Color(0xFFE65100), // Vibrant Orange
            cardBackground = Color(0xFFE8F5E9)
        ),
        Animal(
            id = "blue_whale",
            name = "Blue Whale",
            scientificName = "Balaenoptera musculus",
            emoji = "🐋",
            habitatId = "ocean",
            habitatName = "Ocean",
            characteristics = listOf(
                "Streamlined blue-grey body that glides smoothly through water.",
                "Fringe-like baleen plates made of fingernail-like keratin to filter small krill.",
                "Single massive flow blowhole that shoots water geysers up to 30 feet high."
            ),
            adaptations = listOf(
                "Thick under-skin fat layer called blubber (up to 12 inches) to keep warm in arctic waters.",
                "Specially structured lungs allow diving deep into the pitch-black ocean for under 30 minutes.",
                "Easts up to 4 tons of tiny shrimp-like krill every single day!"
            ),
            interestingFacts = listOf(
                "The Blue Whale is the largest animal ever known to live on Earth—larger than any dinosaur!",
                "Its tongue alone can weigh as much as an entire adult elephant!",
                "Their songs are the loudest on Earth, traveling thousands of miles across whole ocean basins."
            ),
            soundName = "Whale Whistle",
            colorTheme = Color(0xFF0288D1), // Sky Blue-Cyan
            secondaryColor = Color(0xFF0D47A1), // Deep Sea Navy
            cardBackground = Color(0xFFE1F5FE)
        ),
        Animal(
            id = "polar_bear",
            name = "Polar Bear",
            scientificName = "Ursus maritimus",
            emoji = "🐻‍❄️",
            habitatId = "polar_forest",
            habitatName = "Polar Forest",
            characteristics = listOf(
                "Stunning, dense white coat that acts as camouflage on polar pack ice.",
                "Huge, wide webbed paws that act like paddles when swimming in icy gulfs.",
                "Rough rubbery non-slip pads under paws to easily sprint across frosty glaciers."
            ),
            adaptations = listOf(
                "Jet-black skin under their fur that matches sunlight frequencies to absorb heat.",
                "Two extremely thick layers of insulating fur and a 4-inch layer of rich blubber fat.",
                "An incredible sense of smell that can sniff seals under three feet of solid ice from miles away."
            ),
            interestingFacts = listOf(
                "Polar bears are actually classified as marine mammals because they spend most of their lives swimming!",
                "Their fur isn't actually white! Each hair is a transparent, hollow tube that reflects sunlight.",
                "They are extremely clean animals, washing themselves by rolling in soft arctic snow after eating!"
            ),
            soundName = "Bear Huff-Growl",
            colorTheme = Color(0xFF00ACC1), // Arctic Teal/Ice Blue
            secondaryColor = Color(0xFF37474F), // Frozen Slate
            cardBackground = Color(0xFFE0F7FA)
        )
    )

    val quizzes = listOf(
        QuizQuestion(
            animalId = "camel",
            question = "Which habitat does the camel live in?",
            options = listOf("Desert", "Rainforest", "Ocean", "Polar Forest"),
            correctAnswerIndex = 0,
            explanation = "Camels are perfectly evolved to survive in hot, dry, sandy Deserts."
        ),
        QuizQuestion(
            animalId = "tiger",
            question = "How does a tiger's unique striped fur benefit it in the dense Rainforest?",
            options = listOf(
                "It helps the tiger swing from forest trees.",
                "It serves as a visual warning to polar bears.",
                "It acts as perfect camouflage, blending into jungle plant shadows.",
                "It reflects bright sunlight to keep the tiger freezing cold."
            ),
            correctAnswerIndex = 2,
            explanation = "Tigers have beautiful vertical black stripes that mirror shadows of jungle plants, hiding them while stalking prey!"
        ),
        QuizQuestion(
            animalId = "blue_whale",
            question = "How does the Blue Whale breathe while swimming deep in the Ocean?",
            options = listOf(
                "It absorbs oxygen directly through its skin.",
                "It filters seawater with its baleen plates.",
                "It uses a massive blowhole on top of its head when returning to the surface.",
                "It breathes underwater using gills like small tropical fish."
            ),
            correctAnswerIndex = 2,
            explanation = "As marine mammals, blue whales must breathe air at the surface of the-ocean using their dual blowhole nostrils."
        ),
        QuizQuestion(
            animalId = "polar_bear",
            question = "If their fur is translucent and hollow, what color is a Polar Bear's skin underneath?",
            options = listOf("Soft pink", "Jet-black", "Creamy white", "Bright blue"),
            correctAnswerIndex = 1,
            explanation = "Polar bears actually have solid jet-black skin underneath their hair, which is super smart because dark colors absorb warm solar heat!"
        )
    )
}
