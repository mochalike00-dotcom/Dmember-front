package com.example.scrapy.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme

@Composable
fun InstagramLinkScreen(
    modifier: Modifier = Modifier,
    issuedCode: String?,
    isLoading: Boolean,
    errorMessage: String?,
    onIssueCodeClick: () -> Unit,
    onCompleteClick: () -> Unit
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = 27.dp,
                vertical = 32.dp
            )
    ) {
        Spacer(
            modifier = Modifier.height(34.dp)
        )

        Text(
            text = "DMember",
            fontSize = 31.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(78.dp)
        )

        Text(
            text = "인스타그램 연동",
            fontSize = 31.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(55.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
                .background(
                    color = Color(0xFFE9E9E9),
                    shape = RoundedCornerShape(10.dp)
                )
                .clickable(
                    enabled = !isLoading
                ) {
                    onIssueCodeClick()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = when {
                    isLoading -> "발급 중..."
                    issuedCode == null -> "연동 코드 발급"
                    else -> "연동 코드 다시 발급"
                },
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = if (isLoading) {
                    Color.Black.copy(alpha = 0.4f)
                } else {
                    Color.Black
                }
            )
        }
        if (errorMessage != null) {
            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = errorMessage,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        if (issuedCode != null) {
            Spacer(
                modifier = Modifier.height(28.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                issuedCode!!.forEach { digit ->
                    Box(
                        modifier = Modifier
                            .weight(0.8f)
                            .height(72.dp)
                            .border(
                                width = 0.3.dp,
                                color = Color.Black,
                                shape = RoundedCornerShape(6.dp)
                            )
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(6.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = digit.toString(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(35.dp)
            )

            Text(
                text = "인스타그램 “@DMember” DM으로 연동 코드를 전송해주세요",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = Color.Black,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Text(
                text = "완료",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        onCompleteClick()
                    }
                    .padding(4.dp)
            )
        }
    }
}

