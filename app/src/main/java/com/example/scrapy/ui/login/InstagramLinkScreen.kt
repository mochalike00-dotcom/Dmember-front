package com.example.scrapy.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun InstagramLinkScreen(
    modifier: Modifier = Modifier,
    onCompleteClick: () -> Unit
) {
    var issuedCode by remember {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "인스타그램 연동",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Button(
            onClick = {
                issuedCode = generateLinkCode()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = if (issuedCode == null) {
                    "연동 코드 발급"
                } else {
                    "연동 코드 다시 발급"
                }
            )
        }

        if (issuedCode != null) {
            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = issuedCode!!,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "인스타그램 “@Dmember” 디엠으로 연동 코드를 전송해주세요",
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )

            Spacer(
                modifier = Modifier.height(32.dp)
            )

            OutlinedButton(
                onClick = onCompleteClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(text = "완료")
            }
        }
    }
}

private fun generateLinkCode(): String {
    return Random.nextInt(
        from = 0,
        until = 1_000_000
    ).toString().padStart(
        length = 6,
        padChar = '0'
    )
}