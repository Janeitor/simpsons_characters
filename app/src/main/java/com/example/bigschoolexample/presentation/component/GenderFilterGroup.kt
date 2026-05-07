package com.example.bigschoolexample.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bigschoolexample.domain.model.Gender

/**
 * Componente que muestra un grupo de chips para filtrar por género.
 *
 * @param selectedGender El género actualmente seleccionado
 * @param onGenderSelected Callback que se ejecuta al seleccionar un nuevo género
 * @param modifier Modificador para ajustar el layout externo
 */
@Composable
fun GenderFilterGroup(
    selectedGender: Gender,
    onGenderSelected: (Gender) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        val filterOptions = listOf(
            "Todos" to Gender.ALL,
            "Mujeres" to Gender.FEMALE,
            "Hombres" to Gender.MALE
        )

        filterOptions.forEach { (label, gender) ->
            val isSelected = selectedGender == gender
            AssistChip(
                onClick = { onGenderSelected(gender) },
                label = { Text(text = label, color = Color.Black) },
                modifier = Modifier.padding(horizontal = 4.dp),
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (isSelected) Color(0xFFFFD90F) else Color.White, // Amarillo Simpson o Blanco
                ),
                border = AssistChipDefaults.assistChipBorder(
                    borderColor = if (isSelected) Color(0xFFFFD90F) else Color.LightGray,
                    enabled = true
                )
            )
        }
    }
}
