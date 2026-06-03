package com.example.ui

import android.app.Activity
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import kotlin.math.sin
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.audio.SoundSynthesizer
import com.example.data.Animal
import com.example.data.ZooData
import com.example.ui.components.ARViewfinder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class Screen {
    HOME,
    INSTRUCTIONS,
    AR_SCANNER
}

@Composable
fun GeoZooApp() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    val completedQuizzes = remember { mutableStateListOf<String>() }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
        },
        label = "screen_navigation"
    ) { screen ->
        when (screen) {
            Screen.HOME -> HomeScreen(
                onStartClick = { currentScreen = Screen.AR_SCANNER },
                onInstructionsClick = { currentScreen = Screen.INSTRUCTIONS }
            )
            Screen.INSTRUCTIONS -> InstructionsScreen(
                onBackClick = { currentScreen = Screen.HOME }
            )
            Screen.AR_SCANNER -> ARScannerScreen(
                completedQuizzes = completedQuizzes,
                onBackClick = { currentScreen = Screen.HOME }
            )
        }
    }
}

@Composable
fun HomeScreen(
    onStartClick: () -> Unit,
    onInstructionsClick: () -> Unit
) {
    val context = LocalContext.current
    
    // Fun playful background with bouncing radial gradient
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE8F5E9), // Gentle mint green
                        Color(0xFFC8E6C9),
                        Color(0xFF81C784)  // Rich forest green bottom
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        // Nature leaves ambient background pattern (simulated with circles)
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(Color(0x0C2E7D32), radius = 300f, center = Offset(0f, 0f))
            drawCircle(Color(0x0C2E7D32), radius = 450f, center = Offset(size.width, size.height * 0.2f))
            drawCircle(Color(0x0A2E7D32), radius = 350f, center = Offset(100f, size.height * 0.8f))
        }

        Column(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Visual Header Logo Card
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .background(Color.White, CircleShape)
                    .shadow(elevation = 12.dp, shape = CircleShape)
                    .border(5.dp, Color(0xFF4CAF50), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🦁",
                    fontSize = 72.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Game Styled Title
            Text(
                text = "GeoZoo AR",
                fontSize = 44.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1B5E20),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.SansSerif,
                modifier = Modifier
                    .shadow(1.dp, shape = RoundedCornerShape(2.dp), ambientColor = Color.White)
                    .testTag("app_title")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Kid-friendly subtitle card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xCCFFFFFF)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Step into a magical animal kingdom right in your own room! 🌍✨ Play with creatures, listen to their calls, and solve tricky habitat quests!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF2E7D32),
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Large, child-friendly Navigation Buttons
            // 1. START ADVENTURE
            Button(
                onClick = onStartClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9100), // Vibrant Amber Orange
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(8.dp, shape = RoundedCornerShape(24.dp))
                    .testTag("start_adventure_button"),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Start Icon",
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "START ADVENTURE",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. TUTORIAL / INSTRUCTIONS
            Button(
                onClick = onInstructionsClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00B0FF), // Bright Blue
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .shadow(6.dp, shape = RoundedCornerShape(24.dp))
                    .testTag("instructions_button"),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Help,
                        contentDescription = "Help Icon",
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "HOW TO PLAY",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3. EXIT
            OutlinedButton(
                onClick = {
                    (context as? Activity)?.finish()
                },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFD32F2F)
                ),
                border = BorderStroke(2.dp, Color(0xFFD32F2F)),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(50.dp)
                    .testTag("exit_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Exit Icon",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "EXIT",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun InstructionsScreen(
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE0F7FA), // Light Arctic teal
                        Color(0xFFB2EBF2),
                        Color(0xFF4DD0E1)
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Info Title Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .background(Color.White, CircleShape)
                        .size(44.dp)
                        .testTag("instructions_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back to home screen",
                        tint = Color(0xFF00ACC1)
                    )
                }
                
                Text(
                    text = "Adventure Academy",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF006064),
                    textAlign = TextAlign.Center,
                )
                
                Spacer(modifier = Modifier.width(44.dp)) // Equalizer spacer
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main instructions paper
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🎮 How to Play GeoZoo 🧭",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF00838F),
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    
                    Text(
                        text = "Read our 4 step tracker guidebook below to become a Certified Explorer!",
                        fontSize = 13.sp,
                        color = Color(0xFF616161),
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(20.dp))

                    val steps = listOf(
                        StepData(
                            "1", 
                            "Scan Virtual Marker Sheets", 
                            "Choose a Habitat Maker (Desert, Rainforest, Ocean, Polar) to mirror holding physical paper cards. The high-tech viewfinder automatically triggers a real-time tracking lock-on sequence!",
                            "📷",
                            Color(0xFFFFB300)
                        ),
                        StepData(
                            "2", 
                            "Meet Animals up Close", 
                            "Watch camel 🐪, tiger 🐅, whale 🐋, or bear 🐻‍❄️ pop into existence floating animatially directly over your camera viewfinder!",
                            "🐪",
                            Color(0xFF4CAF50)
                        ),
                        StepData(
                            "3", 
                            "Secrets & Fun Sounds", 
                            "Tap the Learn Info button 🔎 to review survival traits, and press the Sound button 🔊 to hear custom procedurally synthesized bellows, growls, and sea echoes!",
                            "🔊",
                            Color(0xFF00B0FF)
                        ),
                        StepData(
                            "4", 
                            "Climb the Leaderboard", 
                            "Take the custom habitat-related multiple-choice quest questions. Choose correct options on your first try to earn dynamic golden stars!",
                            "⭐",
                            Color(0xFFBA68C8)
                        )
                    )

                    steps.forEach { step ->
                        InstructionStepRow(step)
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Let's Play Button
            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00ACC1),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(4.dp, shape = RoundedCornerShape(20.dp))
                    .testTag("understand_play_btn")
            ) {
                Text(
                    text = "I'RE READY TO SCAN!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

data class StepData(
    val num: String,
    val title: String,
    val desc: String,
    val icon: String,
    val color: Color
)

@Composable
fun InstructionStepRow(step: StepData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(step.color.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
            .border(1.dp, step.color.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(step.color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = step.icon,
                fontSize = 20.sp,
                color = Color.White
            )
        }
        
        Spacer(modifier = Modifier.width(14.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Step ${step.num}: ${step.title}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF212121)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = step.desc,
                fontSize = 13.sp,
                lineHeight = 17.sp,
                color = Color(0xFF555555)
            )
        }
    }
}

@Composable
fun ARScannerScreen(
    completedQuizzes: MutableList<String>,
    onBackClick: () -> Unit
) {
    var selectedAnimal by remember { mutableStateOf<Animal?>(null) }
    
    // Tracking States
    var trackingProgress by remember { mutableStateOf(0f) }
    var isTrackingLocked by remember { mutableStateOf(false) }
    var isScanningMode by remember { mutableStateOf(false) }
    
    // Dialog overlays
    var showInfoDialog by remember { mutableStateOf(false) }
    var showQuizDialog by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()

    // Sound waves animation on audio playback
    var isSoundWavesPlaying by remember { mutableStateOf(false) }

    // Initiate lock-on sequence when child selects/scans a printable card
    fun initiateMarkerScan(animal: Animal) {
        if (selectedAnimal?.id == animal.id && isTrackingLocked) return
        
        coroutineScope.launch {
            // Clear prior states
            isScanningMode = true
            isTrackingLocked = false
            trackingProgress = 0f
            selectedAnimal = animal
            
            // Increment bar loader
            for (i in 1..10) {
                delay(150)
                trackingProgress = (i * 10) / 100f
            }
            
            isScanningMode = false
            isTrackingLocked = true
            
            // Call synth auto natural call greeting
            SoundSynthesizer.playAnimalSound(animal.id)
            isSoundWavesPlaying = true
            coroutineScope.launch {
                delay(1200)
                isSoundWavesPlaying = false
            }
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("ar_scanner_screen_layout")
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Live/Sim Camera Feed
            ARViewfinder {
                // If marker tracking is locked successfully! Display animal card overlays
                if (isTrackingLocked && selectedAnimal != null) {
                    val animal = selectedAnimal!!
                    
                    // Floating breathing vertical offset loop definition
                    val infiniteTransition = rememberInfiniteTransition(label = "resp_animal")
                    val dy by infiniteTransition.animateFloat(
                        initialValue = -8f,
                        targetValue = 8f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(1800, easing = SineIntensityEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "dy"
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .align(Alignment.Center)
                            .graphicsLayer { translationY = dy }
                    ) {
                        AnimatedAnimalARCard(
                            animal = animal,
                            onPlaySound = {
                                SoundSynthesizer.playAnimalSound(animal.id)
                                isSoundWavesPlaying = true
                                coroutineScope.launch {
                                    delay(1200)
                                    isSoundWavesPlaying = false
                                }
                            },
                            isPlayingWave = isSoundWavesPlaying,
                            onLearnInfo = { showInfoDialog = true },
                            onTakeQuiz = { showQuizDialog = true }
                        )
                    }
                }
            }

            // HUD Top Navigation Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0xE6102A43), Color(0x00102A43))
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.9f), CircleShape)
                            .size(44.dp)
                            .testTag("scanner_quit_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Return back home",
                            tint = Color(0xFF102A43)
                        )
                    }

                    // Score Display Star Bubble
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD54F)), // Golden Amber
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .shadow(elevation = 6.dp, shape = RoundedCornerShape(16.dp))
                            .testTag("explorer_score_panel")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = "Trophy Star",
                                tint = Color(0xFFE65100),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "EXPLORER SCORE: ${completedQuizzes.size} / 4",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF5D4037)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Scanning Progress bar indicators
                if (isScanningMode && selectedAnimal != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xEA0B1C2C)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🔒 LOCKING INTO ${selectedAnimal!!.name.uppercase()} MARKER...",
                                color = Color(0xFF00E5FF),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { trackingProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = Color(0xFF00E5FF),
                                trackColor = Color(0x3348BBFC),
                            )
                        }
                    }
                } else if (isTrackingLocked && selectedAnimal != null) {
                    Text(
                        text = "● MARKER SECURED: TRACKING ${selectedAnimal!!.name.uppercase()} OVER AR FEED",
                        color = Color(0xFF00E676),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xBB000000), RoundedCornerShape(4.dp))
                            .padding(4.dp)
                    )
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0x99000000), RoundedCornerShape(6.dp))
                            .padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Videocam,
                            contentDescription = "Videocam",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Please tap a virtual marker card below to simulate camera lock-on!",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Bottom Horizontal Card Row Simulating Printable Cards placement
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x000B1B29), Color(0xF20B1B29))
                        )
                    )
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "👇 TAP TO SCAN AR HABITAT MARKERS 👇",
                    color = Color(0xFFBAC7D5),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ZooData.animals.forEach { animal ->
                        val isCurrent = selectedAnimal?.id == animal.id && isTrackingLocked
                        val isFinished = completedQuizzes.contains(animal.id)

                        Card(
                            onClick = { initiateMarkerScan(animal) },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCurrent) animal.colorTheme else Color(0xFF1E2E3E)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(
                                width = if (isCurrent) 3.dp else 1.dp,
                                color = if (isCurrent) Color.White else Color(0x33FFFFFF)
                            ),
                            modifier = Modifier
                                .width(120.dp)
                                .height(95.dp)
                                .shadow(
                                    elevation = if (isCurrent) 10.dp else 2.dp,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .testTag("scan_marker_${animal.id}")
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = animal.emoji,
                                        fontSize = 28.sp
                                    )
                                    
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = animal.habitatName,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isCurrent) Color.White else Color(0xFFECEFF1),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = animal.name,
                                            fontSize = 9.sp,
                                            color = if (isCurrent) Color.White.copy(alpha = 0.85f) else Color(0xFFBAC7D5),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }

                                // If completed badge
                                if (isFinished) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(4.dp)
                                            .size(18.dp)
                                            .background(Color(0xFF2E7D32), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Completed mark",
                                            tint = Color.White,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Lose tracking button overlay
            if (isTrackingLocked && selectedAnimal != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 12.dp, bottom = 120.dp)
                ) {
                    FloatingActionButton(
                        onClick = {
                            selectedAnimal = null
                            isTrackingLocked = false
                            trackingProgress = 0f
                        },
                        containerColor = Color(0xD9F44336),
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(50.dp)
                            .testTag("lose_tracking_fab")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Lose Tracking Scanner Reset"
                        )
                    }
                }
            }

            // Learning Sheet Dialog
            if (showInfoDialog && selectedAnimal != null) {
                AnimalInfoDialog(
                    animal = selectedAnimal!!,
                    onDismiss = { showInfoDialog = false }
                )
            }

            // Interactive Quiz overlay
            if (showQuizDialog && selectedAnimal != null) {
                val animal = selectedAnimal!!
                val quiz = ZooData.quizzes.firstOrNull { it.animalId == animal.id }
                if (quiz != null) {
                    QuizSelectionDialog(
                        animal = animal,
                        quiz = quiz,
                        onCompletedCorrect = {
                            if (!completedQuizzes.contains(animal.id)) {
                                completedQuizzes.add(animal.id)
                            }
                        },
                        onDismiss = { showQuizDialog = false }
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedAnimalARCard(
    animal: Animal,
    isPlayingWave: Boolean,
    onPlaySound: () -> Unit,
    onLearnInfo: () -> Unit,
    onTakeQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xEBFFFFFF)),
        shape = RoundedCornerShape(26.dp),
        border = BorderStroke(3.dp, animal.colorTheme),
        modifier = modifier
            .shadow(elevation = 16.dp, shape = RoundedCornerShape(26.dp))
            .testTag("ar_animal_card_${animal.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animal representation in virtual world
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = animal.name,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = animal.secondaryColor
                    )
                    Text(
                        text = "Habitat: ${animal.habitatName}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF558B2F)
                    )
                }

                // Rotating 3D card layout symbol
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(animal.cardBackground, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = animal.emoji,
                        fontSize = 32.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Habitat short visual bullet fact
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(animal.cardBackground, RoundedCornerShape(12.dp))
                    .padding(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = "eco icon",
                        tint = animal.colorTheme,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = ZooData.quizzes.firstOrNull { it.animalId == animal.id }?.explanation 
                            ?: "Explore interesting adaptations!",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF424242),
                        lineHeight = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Row of Action buttons tailored for kids
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // SOUND Synth Button
                Button(
                    onClick = onPlaySound,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isPlayingWave) Color(0xFFFF1744) else animal.secondaryColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("grunt_roar_sound_btn")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (isPlayingWave) Icons.Default.VolumeUp else Icons.Default.PlayArrow,
                            contentDescription = "Play synth bellows",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isPlayingWave) "SOUNDING!" else "PLAY CALL",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }

                // INFO Dialog opener button
                Button(
                    onClick = onLearnInfo,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = animal.colorTheme,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1.1f)
                        .height(44.dp)
                        .testTag("learn_info_btn")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Read Facts",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "LEARN FACTS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }

                // QUIZ Launcher button
                Button(
                    onClick = onTakeQuiz,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFBA68C8), // Joyful purple
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("take_quiz_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = "Quiz Quest",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "TAKE QUIZ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnimalInfoDialog(
    animal: Animal,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.85f)
                .shadow(24.dp, RoundedCornerShape(24.dp))
                .border(3.dp, animal.colorTheme, RoundedCornerShape(24.dp))
                .testTag("info_sheets_card")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header Close Button and Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = animal.emoji,
                            fontSize = 32.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = animal.name,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = animal.secondaryColor
                            )
                            Text(
                                text = "Scientific: ${animal.scientificName}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Gray
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .background(Color(0xFFEEEEEE), CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close details panel",
                            tint = Color.DarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Scrollable details sheets
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Characteristics Item
                    item {
                        FactCategoryBlock(
                            title = "🌿 Physical Characteristics",
                            items = animal.characteristics,
                            headerColor = animal.secondaryColor,
                            bgColor = animal.cardBackground
                        )
                    }

                    // Adaptation Item
                    item {
                        FactCategoryBlock(
                            title = "⭐ Wild Super Adaptations",
                            items = animal.adaptations,
                            headerColor = Color(0xFF388E3C),
                            bgColor = Color(0xFFE8F5E9)
                        )
                    }

                    // Fun Facts Highlight card
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)), // Yellow callout bubble
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Lightbulb,
                                        contentDescription = "did you know bulb",
                                        tint = Color(0xFFFBC02D),
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Did You Know? 💭",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF7F5F00)
                                    )
                                }
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                animal.interestingFacts.forEach { fact ->
                                    Text(
                                        text = "⚡ $fact",
                                        fontSize = 12.sp,
                                        lineHeight = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF5D4037),
                                        modifier = Modifier.padding(bottom = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // OK Got It Button
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = animal.secondaryColor),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "GOT IT, COOL! 👍",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FactCategoryBlock(
    title: String,
    items: List<String>,
    headerColor: Color,
    bgColor: Color
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor, RoundedCornerShape(18.dp))
            .padding(14.dp)
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color = headerColor
        )
        Spacer(modifier = Modifier.height(8.dp))
        items.forEach { bullet ->
            Row(
                modifier = Modifier.padding(bottom = 6.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "•",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = headerColor,
                    modifier = Modifier.padding(end = 6.dp)
                )
                Text(
                    text = bullet,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = Color(0xFF333333),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun QuizSelectionDialog(
    animal: Animal,
    quiz: com.example.data.QuizQuestion,
    onCompletedCorrect: () -> Unit,
    onDismiss: () -> Unit
) {
    var selectedAnswerIndex by remember { mutableStateOf<Int?>(null) }
    var quizAnswered by remember { mutableStateOf(false) }
    var feedbackCorrect by remember { mutableStateOf<Boolean?>(null) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .wrapContentHeight()
                .shadow(24.dp, RoundedCornerShape(24.dp))
                .border(3.dp, Color(0xFFBA68C8), RoundedCornerShape(24.dp)) // Purple Quiz outline
                .testTag("quiz_sheet_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Panel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⭐", fontSize = 26.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${animal.name} Quest!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF6A1B9A)
                        )
                    }

                    // Only permit exit if answered correct OR if we dismiss
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .background(Color(0xFFEEEEEE), CircleShape)
                            .size(32.dp)
                            .testTag("close_quiz_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Quit quiz",
                            tint = Color.DarkGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Question Card block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = quiz.question,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A148C),
                        lineHeight = 20.sp,
                        modifier = Modifier.padding(14.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Multiple Choice Answers
                quiz.options.forEachIndexed { idx, option ->
                    val isPicked = selectedAnswerIndex == idx
                    
                    val cardBg = when {
                        isPicked && quizAnswered && feedbackCorrect == true -> Color(0xFFC8E6C9) // correct pick green
                        isPicked && quizAnswered && feedbackCorrect == false -> Color(0xFFFFCDD2) // incorrect pick red
                        isPicked -> Color(0xFFE1BEE7) // active selection gray
                        else -> Color(0xFFF5F5F5)
                    }

                    val borderC = when {
                        isPicked && quizAnswered && feedbackCorrect == true -> Color(0xFF388E3C)
                        isPicked && quizAnswered && feedbackCorrect == false -> Color(0xFFD32F2F)
                        isPicked -> Color(0xFFBA68C8)
                        else -> Color(0xFFE0E0E0)
                    }

                    Card(
                        onClick = {
                            if (!quizAnswered) {
                                selectedAnswerIndex = idx
                            }
                        },
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(2.dp, borderC),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .background(
                                        if (isPicked) Color(0xFF8E24AA) else Color.White,
                                        CircleShape
                                    )
                                    .border(1.ddp, Color(0xFFCFD8DC), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isPicked) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Selected check",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.width(10.dp))
                            
                            Text(
                                text = option,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isPicked) Color(0xFF4A148C) else Color(0xFF424242)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Answer action pane & feedback alerts
                if (!quizAnswered) {
                    Button(
                        onClick = {
                            if (selectedAnswerIndex != null) {
                                val correct = selectedAnswerIndex == quiz.correctAnswerIndex
                                quizAnswered = true
                                feedbackCorrect = correct
                                if (correct) {
                                    onCompletedCorrect()
                                    SoundSynthesizer.playAnimalSound("quiz_correct")
                                } else {
                                    SoundSynthesizer.playAnimalSound("quiz_incorrect")
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8E24AA)),
                        shape = RoundedCornerShape(16.dp),
                        enabled = selectedAnswerIndex != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_answer_btn")
                    ) {
                        Text(
                            text = "SUBMIT ANSWER 🚀",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    // feedback banner
                    if (feedbackCorrect == true) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "🌟 EXCELLENT WORK! 🎉",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF2E7D32)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = quiz.explanation,
                                    fontSize = 12.sp,
                                    lineHeight = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFF1B5E20)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = onDismiss,
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "EXPLORE MORE! 🐾",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    } else {
                        // Incorrect feedback
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFEEBEE)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "❌ OOPS! TRY AGAIN!",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFC62828)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Hint: Review the facts sheets by hitting LEARN FACTS or think about what special adaptions help! Give it another shot!",
                                    fontSize = 11.sp,
                                    lineHeight = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFFB71C1C)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        // Reset answer attempt
                                        quizAnswered = false
                                        selectedAnswerIndex = null
                                        feedbackCorrect = null
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("try_again_quiz_btn")
                                ) {
                                    Text(
                                        text = "TRY AGAIN 🔁",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Custom 1.dp ddp support fallback typo avoidance helper
val Int.ddp: androidx.compose.ui.unit.Dp get() = this.dp

// FastOutSlowInEasing replica curves definition
val SineIntensityEasing = Easing { fraction ->
    sin(fraction * Math.PI / 2f).toFloat()
}
