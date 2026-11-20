import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GameingoApp() {
    MaterialTheme {
        Surface {
            SurfaceContainer(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                TopAppBar()
                Content()
            }
        }
    }
}

@Composable
fun TopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Byte avatar on cream disc (left edge)
        ByteAvatar()
        
        // Spacer to push chips to the right
        Spacer(modifier = Modifier.width(24.dp))
        
        // Stat chips (XP, Gems, Streak, Hearts) - separate rounded chips
        StatChip("XP", icon = "bolt", value = 287)
        StatChip("Gems", icon = "gem", value = 85)
        StatChip("Streak", icon = "flame", value = 2)
        StatChip("Hearts", icon = "heart", value = 0)
    }
}

@Composable
fun ByteAvatar() {
    // Cream disc (150px) protruding above/below bar
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterHorizontally
    ) {
        // Cream disc background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            color = Color(0.96f, 0.90f, 0.78f),
            // Byte avatar inside
            ByteDisc()
    }
}

@Composable
fun ByteDisc() {
    // Cream disc with Byte avatar
    Image(
        painter = painterResource(id = R.drawable.byte_disc),
        contentDescription = "Byte",
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun StatChip(label: String, icon: String, value: Int) {
    Text(
        text = "$label $value",
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    )
}

// Main content area
@Composable
fun Content() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Hero section with title, tags, buttons, reel
        HeroSection()
        
        // Project cards grid
        ProjectsGrid()
        
        // Demo reel section
        DemoReel()
    }
}

@Composable
fun HeroSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp)
    ) {
        Text(
            text = "m4sternoob — Game Programmer",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        
        Text(
            text = "72 shipped projects: games and tools in C++, Unreal Engine 5, Unity, Swift and TypeScript",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        // Button group
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = { /* Play */ }) {
                Text("Play Free")
            }
            Button(onClick = { /* See Worlds */ }) {
                Text("See Worlds")
            }
        }
    }
}

@Composable
fun ProjectsGrid() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Featured Projects",
            style = MaterialTheme.typography.headlineSmall
        )
        
        // Grid of 3 columns
        LazyVerticalGrid(
            columns = GridCells.fixed(3),
            modifier = Modifier.fillMaxWidth(),
            content = {
                // Featured card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    // Flip card with GameHub link
                    FlipCard(
                        front = {
                            CardContent(
                                title = "GAMEingo",
                                description = "Duolingo for programming",
                                image = "gameingo-gif-1.gif"
                            )
                        },
                        back = {
                            CardContent(
                                title = "GAMEingo",
                                description = "C++/DSA learning game",
                                image = "gameingo-gif-2.gif"
                            )
                        }
                    )
                }
                
                // Other cards...
            }
        )
    }
}

@Composable
fun CardContent(title: String, description: String, image: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(text = description, style = MaterialTheme.typography.bodySmall, maxLines = 2)
        Image(
            painter = painterResource(id = image),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .aspectRatio(16 / 9)
        }
    }
}

// Demo reel section
@Composable
fun DemoReel() {
    Text(
        text = "Demo Reel",
        style = MaterialTheme.typography.headlineSmall
    )
    // Add actual video or image here later
}

// Preview for design
@Composable
fun GameingoAppPreview() {
    MaterialTheme {
        Surface {
            SurfaceContainer(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                TopAppBar()
                Content()
            }
        }
    }
}