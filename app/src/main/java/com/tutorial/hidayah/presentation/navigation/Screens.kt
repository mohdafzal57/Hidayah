package com.tutorial.hidayah.presentation.navigation

import androidx.annotation.DrawableRes
import com.tutorial.hidayah.R

sealed class Screen(val title: String, val route: String) {
    sealed class BottomScreens(val bTitle: String, val bRoute: String, @DrawableRes val icon: Int) :
        Screen(bTitle, bRoute) {
        data object Home : BottomScreens("Home", "home", R.drawable.home)
        data object Ummah : BottomScreens("Ummah", "ummah", R.drawable.moon)
        data object Quran : BottomScreens("Quran", "quran", R.drawable.quran)
        data object Me : BottomScreens("Me", "me", R.drawable.user_profile_filled_svgrepo_com)
    }

    sealed class HomeScreens(val hTitle: String, val hRoute: String, @DrawableRes val icon: Int) : Screen(hTitle, hRoute) {
        data object Home : HomeScreens("Home", "home", R.drawable.home)
        data object Jantari : HomeScreens("Lucknow\nJantari", "jantari", R.drawable.calender_3)
        data object AsmaUlHusnaList : HomeScreens("99 Names", "99_names", R.drawable._9_name)
        data object AsmaUlHusnaImages : HomeScreens("99 Names2", "99_names2", R.drawable.name_allah_icon)
        data object DuasScreen : HomeScreens("Dua", "dua", R.drawable.dua_icon)
        data object NoteScreen : HomeScreens("Note", "note", R.drawable.notes_icon)
        data object NoteDetail : HomeScreens("Note Detail", "note_detail", R.drawable.home)
        data object CalendarScreen : HomeScreens("Calendar", "calendar", R.drawable.home)
    }

    sealed class TabScreen(val tTitle: String, val tRoute: String) : Screen(tTitle, tRoute) {
        data object Surah : TabScreen("Surah", "surah")
        data object SurahDetail : TabScreen("SurahDetail", "surahdetail")
        data object Juz : TabScreen("Juz", "juz")
        data object Favourite : TabScreen("Favourite", "favourite")
    }
}

val screenInbottom = listOf(
    Screen.BottomScreens.Home,
//    Screen.BottomScreens.Ummah,
    Screen.BottomScreens.Quran,
    Screen.BottomScreens.Me
)

val screenInHome = listOf(
    Screen.HomeScreens.Jantari,
    Screen.HomeScreens.AsmaUlHusnaList,
    Screen.HomeScreens.AsmaUlHusnaImages,
    Screen.HomeScreens.DuasScreen,
    Screen.HomeScreens.NoteScreen,
)

val screenMap = hashMapOf(
    Screen.HomeScreens.Jantari to "Jantari",
    Screen.HomeScreens.AsmaUlHusnaList to "99 Names",
    Screen.HomeScreens.AsmaUlHusnaImages to "99 Names2",
    Screen.HomeScreens.DuasScreen to "Dua",
    Screen.HomeScreens.NoteScreen to "Note"
)
