package com.example.praktam3.viewmodel

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.praktam3.model.PostData
import com.example.praktam3.model.ReplyData

class CommunityViewModel : ViewModel() {
    val joinedStatus = mutableStateMapOf<String, Boolean>()
    val postsMap = mutableStateMapOf<String, SnapshotStateList<PostData>>()

    fun isJoined(gameName: String): Boolean = joinedStatus[gameName] ?: false

    fun toggleJoin(gameName: String) {
        joinedStatus[gameName] = !isJoined(gameName)
    }

    fun getPosts(gameName: String): SnapshotStateList<PostData> {
        return postsMap.getOrPut(gameName) {
            val list = mutableStateListOf<PostData>()
            list.addAll(getDynamicPosts(gameName))
            list
        }
    }

    fun addPost(gameName: String, content: String) {
        if (content.isNotBlank()) {
            getPosts(gameName).add(0, PostData("Anda", content, "Baru saja"))
        }
    }

    fun addReply(post: PostData, content: String) {
        if (content.isNotBlank()) {
            post.replies.add(ReplyData("Kamu", content, "Baru saja"))
        }
    }

    private fun getDynamicPosts(gameName: String): List<PostData> {
        val lower = gameName.lowercase()
        return when {
            lower.contains("tekken") -> listOf(
                PostData("JinKazama", "Tekken 8 gila banget grafiknya, combo Heat system-nya seru parah!", "2 menit lalu"),
                PostData("reyna supermarcy", "Siapa yang main reyna? ternyata char nya susah main low .", "15 menit lalu"),
                PostData("TekkenKing", "Akhirnya sampai rank fujin Ruler, perjuangan banget lawan King user.", "1 jam lalu"),
                PostData("BryanUser", "Counter Hit Bryan masih yang paling memuaskan di game ini.", "5 jam lalu")
            )
            lower.contains("god of war") || lower.contains("gow") -> listOf(
                PostData("KratosPower", "Ragnarok bener-bener emosional banget, Kratos terbaiklah!", "10 menit lalu"),
                PostData("AtreusBoy", "Ada tips lawan Gna? Udah coba 20 kali masih gagal terus.", "1 jam lalu"),
                PostData("MimirHead", "Cerita tentang Tyr itu plot twist banget menurutku.", "4 jam lalu"),
                PostData("AxeMaster", "Leviathan Axe atau Blades of Chaos? Aku tim Axe selamanya.", "Kemarin")
            )
            lower.contains("elden") -> listOf(
                PostData("Tarnished99", "Ada yang tahu cara kalahin Malenia? Susah banget fase duanya.", "10 menit lalu"),
                PostData("EldenLord", "Build Strength murni masih OP gak ya di patch sekarang?", "1 jam lalu"),
                PostData("MelinaLover", "moonviel worth it ga sampe tamat?,agak tertarik ama weapon itu ", "3 jam lalu")
            )
            lower.contains("resident") -> listOf(
                PostData("LeonS", "leon nya keliatan udah cape bgt di seri ini", "5 menit lalu"),
                PostData("Jill_V", "finishing nya satisfying bgt.", "45 menit lalu"),
                PostData("Wesker7", "ada yang tau tips and trik  namatin mode insanity?", "Kemarin")
            )
            lower.contains("rdr") || lower.contains("red dead") -> listOf(
                PostData("ArthurM", "Kuda kesayanganku mati, sedih banget.", "20 menit lalu"),
                PostData("DutchPlan", "cara dapetin kuda arabian gimana sih", "2 jam lalu"),
                PostData("JohnM", "ada yang main rdr2 online nya? .", "Kemarin")
            )
            else -> listOf(
                PostData("Budi_Gamer", "Gamenya seru banget, gak nyesel download!", "2 jam lalu"),
                PostData("Siska_Gaming", "Ayo mabar semuanya, add ID aku ya.", "5 jam lalu"),
                PostData("Dono_Pro", "Ada tips buat pemula gak? Baru main nih.", "Hari ini")
            )
        }
    }
}
