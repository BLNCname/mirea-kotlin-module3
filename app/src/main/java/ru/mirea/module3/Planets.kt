package ru.mirea.module3

import androidx.annotation.DrawableRes

data class Planet(
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

val planets = listOf(
    Planet("Меркурий", "Ближайшая к Солнцу планета. Поверхность покрыта кратерами.", R.drawable.mercury),
    Planet("Венера", "Плотная атмосфера удерживает тепло. Это самая горячая планета.", R.drawable.venus),
    Planet("Земля", "Третья планета от Солнца. Большую часть её поверхности занимают океаны.", R.drawable.earth),
    Planet("Марс", "Оксиды железа придают поверхности Марса красноватый цвет.", R.drawable.mars),
    Planet("Юпитер", "Крупнейшая планета. В её атмосфере видно Большое красное пятно.", R.drawable.jupiter),
    Planet("Сатурн", "Газовый гигант с заметной системой колец изо льда и камней.", R.drawable.saturn),
    Planet("Уран", "Ледяной гигант. Его ось вращения сильно наклонена.", R.drawable.uranus),
    Planet("Нептун", "Самая далёкая от Солнца планета. В атмосфере дуют сильные ветры.", R.drawable.neptune)
)
