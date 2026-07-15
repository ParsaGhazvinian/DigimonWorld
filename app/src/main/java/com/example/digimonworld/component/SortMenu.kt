package com.example.digimonworld.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.digimonworld.SortType

@Composable
fun SortMenu(
    selectedSort: SortType,
    onSortSelected: (SortType) -> Unit
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    IconButton(
        onClick = {
            expanded = true
        }
    ) {
        Icon(
            imageVector = Icons.Default.Sort,
            contentDescription = "Sort"
        )
    }
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = {
            expanded = false
        }
    ) {
        SortItem(
            text = "Default",
            selected = selectedSort == SortType.DEFAULT
        ) {
            expanded = false
            onSortSelected(SortType.DEFAULT)
        }
        SortItem(
            text = "Evolution: Lowest → Highest",
            selected = selectedSort == SortType.LEVEL_ASC
        ) {
            expanded = false
            onSortSelected(SortType.LEVEL_ASC)
        }
        SortItem(
            text = "Evolution: Highest → Lowest",
            selected = selectedSort == SortType.LEVEL_DESC
        ) {
            expanded = false
            onSortSelected(SortType.LEVEL_DESC)
        }
    }
}
@Composable
private fun SortItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        text = {
            Text(text)
        },
        leadingIcon = {
            if (selected) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null
                )
            }
        },
        onClick = onClick
    )
}