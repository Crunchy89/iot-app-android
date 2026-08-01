package com.example.inet.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.inet.R

data class HotelServiceItem(
    @StringRes val nameRes: Int,
    @StringRes val descRes: Int,
    @StringRes val priceRes: Int,
    @DrawableRes val iconRes: Int,
)

object HotelServices {

    val items = listOf(
        HotelServiceItem(
            R.string.service_rent_vehicle,
            R.string.service_rent_vehicle_desc,
            R.string.price_rent_vehicle,
            R.drawable.ic_car,
        ),
        HotelServiceItem(
            R.string.service_room_service,
            R.string.service_room_service_desc,
            R.string.price_room_service,
            R.drawable.ic_room_service,
        ),
        HotelServiceItem(
            R.string.service_spa,
            R.string.service_spa_desc,
            R.string.price_spa,
            R.drawable.ic_spa,
        ),
        HotelServiceItem(
            R.string.service_laundry,
            R.string.service_laundry_desc,
            R.string.price_laundry,
            R.drawable.ic_laundry,
        ),
        HotelServiceItem(
            R.string.service_concierge,
            R.string.service_concierge_desc,
            R.string.price_concierge,
            R.drawable.ic_concierge,
        ),
        HotelServiceItem(
            R.string.service_restaurant,
            R.string.service_restaurant_desc,
            R.string.price_restaurant,
            R.drawable.ic_restaurant,
        ),
    )
}
