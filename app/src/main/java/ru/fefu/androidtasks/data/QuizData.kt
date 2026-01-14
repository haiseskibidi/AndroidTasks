package ru.fefu.androidtasks.data

import ru.fefu.androidtasks.model.Question

object QuizData {
    val questions = listOf(
        Question(
            id = 1,
            text = "Что нужно сделать Синдзи?",
            options = listOf("Поплакать", "Полезть в робота", "Сварить суп", "Уехать к маме"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 2,
            text = "Главное правило Алхимика (FMA)?",
            options = listOf("Закон сохранения энергии", "Закон равноценного обмена", "Закон подлости", "Философский камень не нужен"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 3,
            text = "Что любит Рюк из «Тетради смерти»?",
            options = listOf("Человеческие души", "Яблоки", "Записывать имена", "Видеоигры"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 4,
            text = "В чем сила Сайтамы (One Punch Man)?",
            options = listOf("Он пришелец", "Радиоактивный паук", "100 отжиманий, 100 пресса, 10 км бега", "Съел дьявольский фрукт"),
            correctAnswerIndex = 2
        ),
        Question(
            id = 5,
            text = "Как зовут лиса внутри Наруто?",
            options = listOf("Курама", "Шукаку", "Гьюки", "Борис"),
            correctAnswerIndex = 0
        ),
        Question(
            id = 6,
            text = "Что ищут пираты в One Piece?",
            options = listOf("Смысл жизни", "Ван-Пис", "Новый Свет", "Жену для Луффи"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 7,
            text = "Кто главный враг рода Джостаров (JoJo)?",
            options = listOf("Карс", "Кира Йошикаге", "Дио Брандо", "Спидвагон"),
            correctAnswerIndex = 2
        ),
        Question(
            id = 8,
            text = "Как назывался отряд Гриффита (Berserk)?",
            options = listOf("Банда Ястреба", "Черные Быки", "Разведкорпус", "Акацуки"),
            correctAnswerIndex = 0
        ),
        Question(
            id = 9,
            text = "Сколько стен защищали человечество в «Атаке Титанов»?",
            options = listOf("Одна", "Две", "Три", "Четыре"),
            correctAnswerIndex = 2
        ),
        Question(
            id = 10,
            text = "Какой жанр, когда герой попадает в другой мир?",
            options = listOf("Сёнен", "Меха", "Исэкай", "Слайс"),
            correctAnswerIndex = 2
        )
    )
}
