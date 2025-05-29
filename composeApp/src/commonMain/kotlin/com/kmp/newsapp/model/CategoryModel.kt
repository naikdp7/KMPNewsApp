package com.kmp.newsapp.model

sealed class CategoryModel(val value: String) {
    data object Business : CategoryModel("business")
    data object Entertainment : CategoryModel("entertainment")
    data object General : CategoryModel("general")
    data object Health : CategoryModel("health")
    data object Science : CategoryModel("science")
    data object Sports : CategoryModel("sports")
    data object Technology : CategoryModel("technology")
}

fun CategoryModel.displayValue():String{
    return when(this){
        is CategoryModel.Business -> "Business"
        is CategoryModel.Entertainment -> "Entertainment"
        is CategoryModel.General -> "General"
        is CategoryModel.Health -> "Health"
        is CategoryModel.Science -> "Science"
        is CategoryModel.Sports -> "Sports"
        is CategoryModel.Technology -> "Technology"
    }
}