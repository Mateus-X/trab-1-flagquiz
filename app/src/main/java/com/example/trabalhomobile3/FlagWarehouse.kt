package com.example.trabalhomobile3

object FlagWarehouse {

    fun allFlags(): List<NationFlag> {
        return listOf(
            NationFlag("Brasil", R.drawable.flag_br),
            NationFlag("França", R.drawable.flag_fr),
            NationFlag("Japão", R.drawable.flag_jp),
            NationFlag("Estados Unidos", R.drawable.flag_us),
            NationFlag("Alemanha", R.drawable.flag_de),
            NationFlag("Argentina", R.drawable.flag_ar),
            NationFlag("Itália", R.drawable.flag_it),
            NationFlag("Espanha", R.drawable.flag_es),
            NationFlag("Portugal", R.drawable.flag_pt),
            NationFlag("Reino Unido", R.drawable.flag_gb),
            NationFlag("Canadá", R.drawable.flag_ca),
            NationFlag("México", R.drawable.flag_mx),
            NationFlag("Austrália", R.drawable.flag_au),
            NationFlag("Índia", R.drawable.flag_in),
            NationFlag("Coreia do Sul", R.drawable.flag_kr)
        )
    }
}
