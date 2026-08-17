package com.example.esy_learnenglishsmarter.features.home.presentation.screen

import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import coil.compose.AsyncImage
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.home.presentation.model.RecommendedVideo
import com.example.esy_learnenglishsmarter.features.home.presentation.model.RecommendedVideosList
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendedVideoPlayerScreen(
    initialVideoId: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Log.d("ESYYouTubePlayer", "Screen initialized with ID: $initialVideoId")
    
    var currentVideoId by remember { mutableStateOf(initialVideoId) }
    
    val currentVideo = remember(currentVideoId) {
        RecommendedVideosList.find { it.videoId == currentVideoId } 
            ?: RecommendedVideosList.first()
    }
    
    val suggestedVideos = remember(currentVideoId) {
        RecommendedVideosList.filter { it.videoId != currentVideoId }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    var youTubePlayer by remember { mutableStateOf<YouTubePlayer?>(null) }
    var playerError by remember { mutableStateOf<String?>(null) }
    var isPlayerReady by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }

    // Logic to load/cue video
    LaunchedEffect(currentVideoId, youTubePlayer, isPlayerReady) {
        if (youTubePlayer != null && isPlayerReady) {
            playerError = null
            Log.d("ESYYouTubePlayer", "PLAYER: Loading video $currentVideoId")
            youTubePlayer?.loadVideo(currentVideoId, 0f)
            isLoading = false
        }
    }

    ESYScreen { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFF070B14))
                .padding(paddingValues)
        ) {
            // Top Bar
            CenterAlignedTopAppBar(
                title = {
                    ESYText(
                        text = "Video Lesson",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF070B14))
            )

            // Video Player Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { context ->
                        Log.d("ESYYouTubePlayer", "PLAYER: Creating YouTubePlayerView")
                        val playerOptions = IFramePlayerOptions.Builder(context)
                            .controls(1)
                            .rel(0)
                            .origin("https://com.example.esy_learnenglishsmarter")
                            .build()

                        YouTubePlayerView(context).apply {
                            enableAutomaticInitialization = false
                            layoutParams = FrameLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                            
                            val initRunnable = Runnable {
                                Log.d("ESYYouTubePlayer", "PLAYER: Attached to window, running explicit initialization")
                                initialize(
                                    youTubePlayerListener = object : AbstractYouTubePlayerListener() {
                                        override fun onReady(player: YouTubePlayer) {
                                            Log.d("ESYYouTubePlayer", "PLAYER: onReady fired")
                                            youTubePlayer = player
                                            isPlayerReady = true
                                            isLoading = false
                                        }

                                        override fun onError(player: YouTubePlayer, error: PlayerConstants.PlayerError) {
                                            Log.e("ESYYouTubePlayer", "PLAYER: onError <${error.name}>")
                                            playerError = "Error: ${error.name}"
                                            isLoading = false
                                        }

                                        override fun onStateChange(player: YouTubePlayer, state: PlayerConstants.PlayerState) {
                                            Log.d("ESYYouTubePlayer", "PLAYER: onStateChange <${state.name}>")
                                            if (state == PlayerConstants.PlayerState.PLAYING || state == PlayerConstants.PlayerState.BUFFERING) {
                                                isLoading = false
                                            }
                                        }
                                    },
                                    handleNetworkEvents = true,
                                    playerOptions = playerOptions,
                                    videoId = currentVideoId
                                )
                            }
                            
                            if (this.isAttachedToWindow) {
                                initRunnable.run()
                            } else {
                                addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
                                    override fun onViewAttachedToWindow(v: View) {
                                        removeOnAttachStateChangeListener(this)
                                        initRunnable.run()
                                    }
                                    override fun onViewDetachedFromWindow(v: View) {}
                                })
                            }
                            
                            lifecycleOwner.lifecycle.addObserver(this)
                        }
                    },
                    onRelease = { view ->
                        Log.d("ESYYouTubePlayer", "PLAYER: Releasing player")
                        lifecycleOwner.lifecycle.removeObserver(view)
                        view.release()
                        youTubePlayer = null
                        isPlayerReady = false
                    }
                )

                // Loading Spinner
                if (isLoading && playerError == null) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(40.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Error UI
                if (playerError != null) {
                    Box(
                        modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.9f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Warning, null, tint = Color.Red, modifier = Modifier.size(40.dp))
                            Spacer(Modifier.height(8.dp))
                            ESYText(text = "Unable to play video", color = Color.White)
                            Spacer(Modifier.height(16.dp))
                            ESYPrimaryButton(onClick = {
                                playerError = null
                                isLoading = true
                                youTubePlayer?.loadVideo(currentVideoId, 0f)
                            }) {
                                Text("Retry")
                            }
                        }
                    }
                }
            }

            // Other content (Title, Description, etc.)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        ESYBadge(text = "RECOMMENDED LESSON", containerColor = Color(0xFF3897F0))
                        Spacer(Modifier.height(8.dp))
                        ESYText(text = currentVideo.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color.White)
                        
                        Spacer(Modifier.height(16.dp))
                        
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                ESYText(text = "About this lesson", fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(Modifier.height(8.dp))
                                ESYText(text = currentVideo.description, color = Color.White.copy(alpha = 0.8f))
                            }
                        }
                    }
                }

                item {
                    ESYText(text = "Suggested for You", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(16.dp))
                }

                items(suggestedVideos) { video ->
                    SuggestedVideoCard(
                        video = video,
                        onClick = { 
                            currentVideoId = video.videoId
                            isLoading = true
                        },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SuggestedVideoCard(
    video: RecommendedVideo,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = video.thumbnailUrl,
                contentDescription = null,
                modifier = Modifier.width(120.dp).aspectRatio(16f/9f).clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                ESYText(text = video.title, fontWeight = FontWeight.Bold, color = Color.White, maxLines = 2, overflow = TextOverflow.Ellipsis)
                ESYText(text = "Watch now →", style = MaterialTheme.typography.labelSmall, color = Color(0xFF3897F0))
            }
        }
    }
}
