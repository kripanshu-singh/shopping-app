The issue with your `onEditComplete` function is that it's not actually updating the state. The `shoppingList` and `itemName` states are defined at the top level of your `ShoppingApp`
composable, but you're not using those same states within your `onEditComplete` function.

In your `onEditComplete` function, you're creating a new `ShoppingItem` with the updated name, but you're not actually updating the original state. You need to use the `shoppingList` and
`itemName` states to update the original list.

Here's an example of how you can modify your `onEditComplete` function:

```kotlin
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
```

In this example, the `onEditComplete` function updates the original list by finding the `ShoppingItem` with the same id as the current item being edited and updating its name. The `editing`
property is set to `false` after the edit is complete.

Similarly, you should update your `item.name = newName` line in your `ShoppingApp` composable:

```kotlin
val newItem = shoppingList.value.find { it.id == item.id }
newItem?.let { it.name = newName }
```

And similarly for `itemName` state:

```kotlin
onValueChange = {
    itemName.value = it
}
```

By updating the original states, you should see your changes reflected in the list.