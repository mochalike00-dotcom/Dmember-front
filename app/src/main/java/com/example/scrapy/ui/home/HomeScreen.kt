package com.example.scrapy.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.scrapy.R
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.components.TagSearchSection
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.util.calculateDDay
import kotlinx.coroutines.launch
import java.time.LocalDate

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    archiveItems: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit,
    onEditItem: (ArchiveItem) -> Unit,
    onDeleteItem: (ArchiveItem) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 12.dp
            ),
        contentPadding = PaddingValues(
            bottom = 24.dp
        )
    ) {
        item {
            Text(
                text = "DMember",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        item {
            Spacer(modifier = Modifier.height(34.dp))

            TagSearchSection(
                items = archiveItems,
                onItemClick = onItemClick
            )

            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            UrgentScheduleSection(
                archiveItems = archiveItems,
                onItemClick = onItemClick
            )
        }

        item {
            Spacer(modifier = Modifier.height(36.dp))

            RecentArchiveBox(
                archiveItems = archiveItems,
                onItemClick = onItemClick,
                onEditItem = onEditItem,
                onDeleteItem = onDeleteItem
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UrgentScheduleSection(
    archiveItems: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit
) {
    val today = LocalDate.now()

    val urgentScheduleItems = archiveItems
        .filter { item ->
            item.category == "schedule" &&
                    item.date != null &&
                    !LocalDate.parse(item.date).isBefore(today)
        }
        .sortedBy { item ->
            item.date
        }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "마감 임박",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        if (urgentScheduleItems.isEmpty()) {
            Text(
                text = "마감 예정인 일정이 없어요.",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )

            return@Column
        }

        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
        ) {
            val cardSpacing = 16.dp
            val cardWidth = (maxWidth - cardSpacing) / 2
            val cardHeight = cardWidth * 1.4f

            LazyRow(
                state = listState,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(
                    start = 0.dp,
                    end = 0.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(cardSpacing)
            ) {
                items(urgentScheduleItems) { item ->
                    UrgentScheduleCard(
                        item = item,
                        modifier = Modifier
                            .width(cardWidth)
                            .height(cardHeight),
                        onClick = {
                            onItemClick(item)
                        }
                    )
                }
            }


            IconButton(
                onClick = {
                    val previousIndex =
                        (listState.firstVisibleItemIndex - 1)
                            .coerceAtLeast(0)

                    coroutineScope.launch {
                        listState.animateScrollToItem(previousIndex)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = (-26).dp)
                    .size(28.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.left),
                    contentDescription = "이전 일정",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Unspecified
                )
            }

            IconButton(
                onClick = {
                    val nextIndex =
                        (listState.firstVisibleItemIndex + 1)
                            .coerceAtMost(urgentScheduleItems.lastIndex)

                    coroutineScope.launch {
                        listState.animateScrollToItem(nextIndex)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .offset(x = 26.dp)
                    .size(28.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.right),
                    contentDescription = "다음 일정",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Unspecified
                )
            }
        }
    }
}

@Composable
fun UrgentScheduleCard(
    item: ArchiveItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(
            width = 0.4.dp,
            color = Color.Black
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            if (item.imageUrls.isNotEmpty()) {
                AsyncImage(
                    model = item.imageUrls.first(),
                    contentDescription = "게시물 이미지",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(156.dp),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(156.dp)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "이미지 없음",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }

            HorizontalDivider(
                color = Color.Black,
                thickness = 0.7.dp
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .background(Color(0xFFEFEFEF))
                    .padding(
                        start = 10.dp,
                        top = 8.dp,
                        end = 8.dp,
                        bottom = 8.dp
                    )
            ) {
                // 제목과 날짜는 왼쪽 위
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = item.title,
                        modifier = Modifier.fillMaxWidth(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 15.sp
                    )

                }

                // 태그는 왼쪽 아래
                FlowRow(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(end = 36.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    item.tags.take(3).forEach { tag ->
                        Box(
                            modifier = Modifier
                                .border(
                                    width = 0.4.dp,
                                    color = Color.Black,
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(
                                    horizontal = 6.dp,
                                    vertical = 2.dp
                                )
                        ) {
                            Text(
                                text = tag,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black,
                                maxLines = 1
                            )
                        }
                    }
                }

                // D-day는 오른쪽 아래
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(33.dp)
                        .border(
                            width = 0.4.dp,
                            color = Color.Black,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = calculateDDay(item.date),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                }
            }
        }
    }
}

@Composable
fun RecentArchiveBox(
    archiveItems: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit,
    onEditItem: (ArchiveItem) -> Unit,
    onDeleteItem: (ArchiveItem) -> Unit
) {
    val recentItems = archiveItems
        .sortedByDescending { item ->
            item.createdAt
        }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "최근 스크랩",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(
                width = 0.4.dp,
                color = Color.Black
            ),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(19.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                recentItems.forEach { item ->
                    ScrapListItem(
                        item = item,
                        showEditActions = true,
                        onClick = {
                            onItemClick(item)
                        },
                        onEditClick = {
                            onEditItem(item)
                        },
                        onDeleteClick = {
                            onDeleteItem(item)
                        }
                    )
                }
            }
        }
    }
}



