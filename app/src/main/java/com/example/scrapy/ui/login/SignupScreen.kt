package com.example.scrapy.ui.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.TextStyle
@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    errorMessage: String?,
    onCompleteClick: (
        loginId: String,
        password: String,
        nickname: String
    ) -> Unit,
    onBackClick: () -> Unit
){
    var nickname by remember {
        mutableStateOf("")
    }

    var loginId by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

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
            text = "회원가입",
            fontSize = 31.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        Text(
            text = "닉네임",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        BasicTextField(
            value = nickname,
            onValueChange = {
                nickname = it
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 16.sp,
                color = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .background(
                    color = Color(0xFFE9E9E9),
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                )
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        Text(
            text = "ID",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        BasicTextField(
            value = loginId,
            onValueChange = {
                loginId = it
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),
            textStyle = TextStyle(
                fontSize = 16.sp,
                color = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .background(
                    color = Color(0xFFE9E9E9),
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                )
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        Text(
            text = "PW",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        BasicTextField(
            value = password,
            onValueChange = {
                password = it
            },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            textStyle = TextStyle(
                fontSize = 16.sp,
                color = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .background(
                    color = Color(0xFFE9E9E9),
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                )
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Text(
            text = "완료",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable {
                    onCompleteClick(
                        loginId,
                        password,
                        nickname
                    )
                }
                .padding(4.dp)
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = "로그인으로 돌아가기",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable {
                    onBackClick()
                }
                .padding(4.dp)
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        if (!errorMessage.isNullOrBlank()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(4.dp)
            )
        }
    }
}