package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.Place
import com.rahatgul.newinuk.data.model.PlaceType

/**
 * The trust rule of the app, in one place: a place is presented as halal
 * ONLY when confirmed with real evidence. Unverified places are still
 * listed (so users can ask), but clearly labelled — never silently upgraded.
 */
object HalalFilter {
    fun confirmedHalal(places: List<Place>): List<Place> = places.filter { it.displayAsHalal }
    fun unverified(places: List<Place>): List<Place> =
        places.filter { !it.displayAsHalal && it.type != PlaceType.MOSQUE }
    fun mosques(places: List<Place>): List<Place> = places.filter { it.type == PlaceType.MOSQUE }
}
