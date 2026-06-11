package com.example.praktam3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.praktam3.ui.theme.*

object CommunityStore {
    val joinedStatus = mutableStateMapOf<String, Boolean>()

    val postsMap = mutableStateMapOf<String, SnapshotStateList<PostData>>()

    fun getPosts(nama: String): SnapshotStateList<PostData> {
        return postsMap.getOrPut(nama) {
            val list = mutableStateListOf<PostData>()
            list.addAll(getDynamicPosts(nama))
            list
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(
    nama: String,
    imageUrl: String,
    genre: String,
    developer: String,
    deskripsi: String,
    onBack: () -> Unit
) {
    val isJoined = CommunityStore.joinedStatus[nama] ?: false
    var newPostText by remember { mutableStateOf("") }
    val posts = CommunityStore.getPosts(nama)

    val memberCount = remember(nama) {
        val lower = nama.lowercase()
        when {
            lower.contains("elden") -> "2.4rb Anggota"
            lower.contains("mobile") -> "10rb Anggota"
            lower.contains("resident") -> "1.8rb Anggota"
            lower.contains("tekken") -> "3.5rb Anggota"
            lower.contains("god of war") || lower.contains("gow") -> "5.2rb Anggota"
            else -> "${(10..99).random()}rb Anggota"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Komunitas $nama", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GraySurface,
                    titleContentColor = WhiteText,
                    navigationIconContentColor = WhiteText
                )
            )
        },
        containerColor = GrayBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                Column {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = nama,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                        error = painterResource(id = android.R.drawable.stat_notify_error)
                    )
                    
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = nama,
                            color = WhiteText,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                color = GrayCard,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = genre,
                                    color = PurpleAccent,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "oleh $developer", color = GrayText, style = MaterialTheme.typography.bodySmall)
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = GrayText, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = memberCount, color = WhiteText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = deskripsi,
                            color = WhiteText.copy(alpha = 0.8f),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Button(
                            onClick = { CommunityStore.joinedStatus[nama] = !isJoined },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isJoined) GrayCard else PurplePrimary,
                                contentColor = if (isJoined) WhiteText else OnPurple
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            if (isJoined) {
                                Icon(Icons.Default.Check, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Sudah Bergabung", fontWeight = FontWeight.Bold)
                            } else {
                                Text("Gabung Komunitas", fontWeight = FontWeight.Bold)
                            }
                        }
                        
                        if (isJoined) {
                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                "Buat Postingan", 
                                color = WhiteText, 
                                style = MaterialTheme.typography.titleMedium, 
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            TextField(
                                value = newPostText,
                                onValueChange = { newPostText = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Apa yang ingin kamu buat?", color = GrayText) },
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = GrayCard,
                                    unfocusedContainerColor = GrayCard,
                                    focusedIndicatorColor = PurpleAccent,
                                    focusedTextColor = WhiteText,
                                    unfocusedTextColor = WhiteText
                                ),
                                shape = RoundedCornerShape(12.dp),
                                trailingIcon = {
                                    IconButton(onClick = {
                                        if (newPostText.isNotBlank()) {

                                            posts.add(0, PostData("anda", newPostText, "Baru saja"))
                                            newPostText = ""
                                        }
                                    }) {
                                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Kirim", tint = PurpleAccent)
                                    }
                                }
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        HorizontalDivider(color = GrayBorder)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "Diskusi ",
                            color = WhiteText, 
                            style = MaterialTheme.typography.titleMedium, 
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            if (isJoined) {
                items(posts) { post ->
                    PostItem(post)
                }
            } else {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(48.dp), tint = GrayText)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Gabung komunitas untuk melihat diskusi",
                            color = GrayText,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PostItem(post: PostData) {
    var isReplying by remember { mutableStateOf(false) }
    var replyText by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = GrayCard),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, GrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(PurpleSecondary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(post.author.take(1), color = OnPurple, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(post.author, color = WhiteText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(post.time, color = GrayText, fontSize = 12.sp)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(post.content, color = WhiteText.copy(alpha = 0.9f), fontSize = 14.sp)
            

            TextButton(
                onClick = { isReplying = !isReplying },
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Balas", color = PurpleAccent, fontSize = 12.sp)
            }

            if (isReplying) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = replyText,
                        onValueChange = { replyText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Tulis balasan...", color = GrayText, fontSize = 12.sp) },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = PurpleAccent,
                            focusedTextColor = WhiteText,
                            unfocusedTextColor = WhiteText
                        ),
                        textStyle = LocalTextStyle.current.copy(fontSize = 12.sp)
                    )
                    IconButton(onClick = {
                        if (replyText.isNotBlank()) {
                            post.replies.add(ReplyData("Kamu", replyText, "Baru saja"))
                            replyText = ""
                            isReplying = false
                        }
                    }) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Kirim", tint = PurpleAccent, modifier = Modifier.size(18.dp))
                    }
                }
            }

            if (post.replies.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                post.replies.forEach { reply ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 24.dp, top = 8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(PurpleTertiary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(reply.author.take(1), color = OnPurple, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(reply.author, color = WhiteText, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text(reply.content, color = WhiteText.copy(alpha = 0.8f), fontSize = 12.sp)
                            Text(reply.time, color = GrayText, fontSize = 10.sp)
                        }
                    }
                }
            }
        }
    }
}

data class PostData(
    val author: String, 
    val content: String, 
    val time: String,
    val replies: SnapshotStateList<ReplyData> = mutableStateListOf()
)

data class ReplyData(val author: String, val content: String, val time: String)

fun getDynamicPosts(gameName: String): List<PostData> {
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
