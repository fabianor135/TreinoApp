package com.example.treinoapp

object MockData {

    fun getMuscleGroups(): List<MuscleGroup> {
        return listOf(
            MuscleGroup(
                name = "Quadríceps",
                exercises = listOf(
                    Exercise(
                        "Levantamento Terra",
                        4,
                        "10",
                        gifUrl = "https://www.hipertrofia.org/blog/wp-content/uploads/2017/11/barbell-deadlift.gif"
                    ),
                    Exercise(
                        "Agachamento Livre",
                        4,
                        "10",
                        gifUrl = "https://media.tenor.com/Re3T3B66V9UAAAAM/barbellsquats-gymexercisesmen.gif"
                    ),
                    Exercise(
                        "Agachamento Multi",
                        4,
                        "10",
                        gifUrl = "https://www.hipertrofia.org/blog/wp-content/uploads/2017/11/smith-full-squat.gif"
                    )
                )
            ),
            MuscleGroup(
                name = "Posterior / Glúteo",
                exercises = listOf(
                    Exercise("Stiff", 3, "10", "https://grandeatleta.com.br/wp-content/uploads/2018/06/execucao-correta-exercicio-stiff-com-barra.gif"),
                    Exercise("Good Morning", 3, "12", "https://www.inspireusafoundation.org/file/2022/09/barbell-good-morning.gif")
                )
            ),
            MuscleGroup(
                name = "Peitoral",
                exercises = listOf(
                    Exercise("Banco Supino", 4, "10", "https://www.mundoboaforma.com.br/wp-content/uploads/2020/12/supino-reto.gif"),
                    Exercise("Supino Reto", 4, "10", "https://treinototal.com.br/wp-content/uploads/2023/04/supino-reto-com-halteres.gif"),
                    Exercise("Supino Inclinado", 3, "10", "https://www.mundoboaforma.com.br/wp-content/uploads/2020/12/supino-inclinado-com-barra.gif")
                )
            )
        )
    }
}
