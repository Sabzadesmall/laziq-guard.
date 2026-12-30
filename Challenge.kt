package com.laziq.guard

data class Challenge(val title: String, val detail: String, val minutes: Int, val category: String)

object ChallengeBank {
    // Offline-first missions: no computer, internet, purchases, or other people required.
    private val missions = listOf(
        Challenge("Do 8 push-ups", "Use knee push-ups if needed. Move slowly and keep good form.", 2, "Movement"),
        Challenge("Walk for 5 minutes", "Walk safely around your home or outside. Leave your phone in your pocket.", 5, "Movement"),
        Challenge("Wash 5 dishes", "Focus on the task and finish the dishes that are waiting.", 5, "Useful task"),
        Challenge("Make your bed", "Straighten the sheets and pillows, then clear one nearby surface.", 4, "Useful task"),
        Challenge("Do 12 squats", "Keep your feet steady and use a comfortable range. No jumping.", 3, "Movement"),
        Challenge("Wash your face", "Use cool or comfortable water, dry your face, and change rooms.", 3, "Reset"),
        Challenge("Tidy one small area", "Choose one shelf, corner, or tabletop. Stop after 5 minutes.", 5, "Useful task"),
        Challenge("Hold a plank", "Hold for 15–25 seconds. Stop if you feel pain.", 1, "Movement"),
        Challenge("Step outside for fresh air", "Stand or sit somewhere safe for five minutes and notice what is around you.", 5, "Outdoors"),
        Challenge("Stretch your body", "Gently stretch your shoulders, back, legs, and arms for five minutes.", 5, "Movement"),
        Challenge("Drink water and reset", "Drink a glass of water, then move to a different place.", 2, "Reset"),
        Challenge("Fold or organise clothes", "Fold five items or put away the clothes you can reach.", 5, "Useful task"),
        Challenge("Do 10 wall push-ups", "Stand at a wall, place your hands on it, and do ten controlled reps.", 2, "Movement"),
        Challenge("Take a short mindful walk", "Walk slowly for five minutes and count ten things you can see.", 5, "Mind"),
        Challenge("Clean your phone screen", "Wipe the screen with a suitable soft cloth, then put the phone down for two minutes.", 3, "Reset"),
        Challenge("Write three next steps", "On paper or in your notes, write three small things you can do tomorrow.", 4, "Mind"),
        Challenge("Do a 60-second breathing reset", "Breathe gently and slowly. Don't force deep breaths or hold your breath.", 1, "Mind"),
        Challenge("Sweep a small area", "Sweep one small floor area or doorway if you have a broom.", 5, "Useful task"),
        Challenge("Do 10 reverse lunges", "Do five per side, holding a stable support if needed. Skip if uncomfortable.", 3, "Movement"),
        Challenge("Change your location", "Move to a shared or brighter area of your home and stay there for five minutes.", 5, "Environment")
    )

    fun next(previous: String): Challenge {
        val options = missions.filter { it.title != previous }.ifEmpty { missions }
        return options.random()
    }
}
