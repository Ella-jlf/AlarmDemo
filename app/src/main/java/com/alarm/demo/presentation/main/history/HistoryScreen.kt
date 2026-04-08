package com.alarm.demo.presentation.main.history

import android.content.Context
import android.content.Intent
import android.widget.ImageButton
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil.compose.AsyncImage
import com.yandex.mapkit.logo.HorizontalAlignment
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import java.io.File
import java.util.Date

@Composable
fun HistoryScreen() {


    val viewModel: HistoryViewModel = koinViewModel()
    val state: HistoryState by viewModel.collectAsState()
    val context = LocalContext.current

    viewModel.collectSideEffect {
        handleSideEffect(
            context,
            it,
        )
    }


    LazyColumn(
        modifier = Modifier.background(Color.White)
    ) {

        items(state.photoList) { photo ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clickable { /*onSelect(photo)*/ }
                    .background(Color.Cyan, RoundedCornerShape(12.dp)),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(8.dp)
                ) {

                    photo.path?.let {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Gray)
                        ) {
                            AsyncImage(
                                model = it.toUri(),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }

                    Column(Modifier.padding(12.dp)) {

                        Text(
                            photo.fileName ?: "Unknown",
                            color = Color.Black
                        )

                        Text(
                            Date(photo.date ?: 0L).toString(),
                            color = Color.Black
                        )
                        Row(
                            modifier = Modifier
                                .padding(start = 8.dp, bottom = 8.dp)
                                .align(Alignment.End),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            IconButton(
                                onClick = {
                                    if (photo.path != null) {
                                        val intent = Intent(Intent.ACTION_VIEW).apply {
                                            setDataAndType(
                                                photo.path.toUri(),
                                                context.contentResolver.getType(photo.path.toUri())
                                            )
                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                        }
                                        context.startActivity(
                                            Intent.createChooser(
                                                intent,
                                                "Open with"
                                            )
                                        )
                                    }
                                },
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color.LightGray)
                            ) {
                                Image(
                                    Icons.Default.PlayArrow,
                                    contentDescription = "open image"
                                )
                            }

                            IconButton(
                                onClick = {
                                    Toast.makeText(
                                        context,
                                        "Show on Map",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color.LightGray)
                            ) {
                                Image(
                                    Icons.Default.LocationOn,
                                    contentDescription = "show on map"
                                )
                            }

                            IconButton(
                                onClick = { viewModel.deletePhoto(photo.id) },
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color.LightGray)
                            ) {
                                Image(Icons.Default.Delete, contentDescription = "delete")
                            }
                        }
                    }


                }
            }
        }
    }
}

private fun handleSideEffect(
    context: Context,
    sideEffect: HistorySideEffect,
) {

}