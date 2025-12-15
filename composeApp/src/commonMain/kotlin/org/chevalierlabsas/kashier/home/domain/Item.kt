package org.chevalierlabsas.kashier.home.domain

import kashier.composeapp.generated.resources.Res

data class Item(
    val id : Int,
    val userId : Int,
    val name : String,
    val price : Double
)