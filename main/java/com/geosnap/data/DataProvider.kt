package com.geosnap.data

object DataProvider {
    private val posts = mutableListOf(
        Post(
            id = "1",
            type = "photo",
            url = "https://via.placeholder.com/600x400/FF5733/FFFFFF?text=Atardecer+en+la+playa",
            description = "Un atardecer mágico en la costa. ¡Pura paz!",
            location = "Playa Paraíso, México",
            username = "explorador_nerd",
            latitude = 20.6296,
            longitude = -87.0739,
            averageRating = 4.5,
            comments = listOf(
                Comment("ViajeroFeliz",5,"¡Impresionante! Quiero ir."),
                Comment("AmanteDeLaNaturaleza",4,"Qué colores tan vibrantes.")
            )
        ),
        Post(
            id = "2",
            type = "video",
            url = "https://www.w3schools.com/html/mov_bbb.mp4",
            description = "Explorando las calles de una ciudad antigua. ¡Mucha historia!",
            location = "Roma, Italia",
            username = "viajero_digital",
            latitude = 41.9028,
            longitude = 12.4964,
            averageRating = 3.8,
            comments = listOf(
                Comment("HistoriaViva",4,"Me trae recuerdos."),
                Comment("Italophile",3,"Buen video aunque corto.")
            )
        ),
        Post(
            id = "3",
            type = "photo",
            url = "https://via.placeholder.com/600x400/33FF57/FFFFFF?text=Montañas+Nevadas",
            description = "Cumbres nevadas y aire puro. Ideal para desconectar.",
            location = "Alpes Suizos",
            username = "explorador_nerd",
            latitude = 46.8867,
            longitude = 9.6500,
            averageRating = 5.0,
            comments = listOf(
                Comment("Aventurero",5,"¡Mi próximo destino!"),
                Comment("FotografoPro",5,"Una composición perfecta.")
            )
        ),
        Post(
            id = "4",
            type = "photo",
            url = "https://via.placeholder.com/600x400/3357FF/FFFFFF?text=Cafeteria+Acogedora",
            description = "Un rincón acogedor para disfrutar de un buen café y un libro.",
            location = "París, Francia",
            username = "cafe_lover",
            latitude = 48.8566,
            longitude = 2.3522,
            averageRating = 4.2,
            comments = listOf(
                Comment("Cafeinomano",4,"Se ve delicioso ese café."),
                Comment("LectorEmpedernido",5,"El lugar perfecto para perderse en un libro.")
            )
        )
    )

    fun getPosts(): MutableList<Post> = posts

    fun addPost(post: Post) {
        posts.add(0, post) // newest first
    }
}
