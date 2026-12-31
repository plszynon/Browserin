package com.example.browser
import java.util.Locale
object L {
    var en = Locale.getDefault().language != "pl"
    fun t(pl: String, e: String) = if (en) e else pl
}
