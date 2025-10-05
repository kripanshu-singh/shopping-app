package me.kripanshu.shopingapp

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.MutableState
import androidx.compose.ui.unit.dp

@Composable
fun ShoppingApp(paddingValues: PaddingValues) {

    var shoppingList = remember {
        mutableStateOf(
            listOf<ShoppingItem>(
            )
        )
    }
    var showAlert = remember { mutableStateOf(false) }
    var itemName = remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        verticalArrangement = Arrangement.Center

    ) {

        Button(
            onClick = {
                showAlert.value = true
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Add Item")
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(shoppingList.value) { item: ShoppingItem ->
                if (item.editing) {
                    ShoppingItemEdit(
                        item,

                        onEditComplete = { newName ->
                            shoppingList.value =
                                shoppingList.value.map {
                                    if (it.id == item.id) {
                                        it.copy(name = newName, editing = false)
                                    } else {
                                        it
                                    }
                                }
                        }
                    )
                } else {
                    ShoppingListComposable(
                        item = item,
                        onEditClick = {
                            shoppingList.value = shoppingList.value.map {
                                it.copy(editing = it.id == item.id)
                            }
                        },
                        onDeleteClick = {
                            shoppingList.value = shoppingList.value - item
                        }
                    )
                }
            }
        }
    }

    if (showAlert.value) {
        AlertDialog(
            onDismissRequest = { showAlert.value = false },
            title = { Text("Add New Task") },
            text = {
                Column {
                    OutlinedTextField(
                        value = itemName.value,
                        onValueChange = {
                            itemName.value = it
                        },
                        label = { Text("Item Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(onClick = { showAlert.value = false }) { Text("Cancel") }
                    Button(onClick = {
                        if (itemName.value.isNotEmpty()) {
                            val newItem = ShoppingItem(
                                id = shoppingList.value.size + 1,
                                name = itemName.value,
                                editing = false
                            )
                            shoppingList.value = shoppingList.value + (newItem)
                            itemName.value = ""
                            showAlert.value = false
                        }
                    }) { Text("Accept") }
                }
            })
    }

}

@Composable
fun ShoppingListComposable(
    item: ShoppingItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(
                border = BorderStroke(
                    width = 1.dp, color = Color.Black
                ), shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp, 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(text = item.name, Modifier.padding(0.dp))
        }
        Row {
            Row(Modifier.padding(2.dp, 0.dp)) {
                IconButton(
                    onClick = onDeleteClick,
                    Modifier.border(
                        1.2.dp,
                        color = Color.Red,
                        shape = RoundedCornerShape(12.dp)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Button",
                    )
                }
            }
            Row(Modifier.padding(2.dp, 0.dp)) {
                IconButton(
                    onClick = onEditClick,
                    Modifier.border(1.2.dp, color = Color.Black, shape = RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Button",
                    )
                }
            }
        }
    }
}

@Composable
fun ShoppingItemEdit(
    item: ShoppingItem,
    onEditComplete: (String) -> Unit
) {
    var newName = remember { mutableStateOf(item.name) }
    var isEditing = remember { mutableStateOf(item.editing) }


    Row(
        Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        OutlinedTextField(
            value = newName.value,
            onValueChange = { newName.value = it },
            singleLine = true,
            modifier = Modifier
                .padding(8.dp)
        )

        Button(
            onClick = {
                onEditComplete(newName.value)
                isEditing.value = false
            }

        ) {
            Text("Save")
        }
    }
}
