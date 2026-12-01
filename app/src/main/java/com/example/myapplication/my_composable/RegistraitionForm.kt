package com.example.myapplication.my_composable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.my_packets.LoginForm
import com.example.myapplication.my_packets.TypeForm

@Composable
fun RegisterForm(modifier: Modifier= Modifier) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var typeForm by remember{mutableStateOf<TypeForm>(LoginForm())}

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if(typeForm.isLogin){
            AppTextField(
                value = username,
                placeholder = "Username",
                onValueChange = { username = it }
            )
        }
        AppTextField(
            value = email,
            placeholder = "Email",
            onValueChange = { email = it }
        )

        AppTextField(
            value = password,
            placeholder = "Password",
            onValueChange = { password = it },
            isPassword=true
        )


        Button(shape = RoundedCornerShape(8.dp),
            onClick = {
                typeForm.onClick()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            AppText(typeForm.buttonText)
        }

        TextButton(onClick = {
            typeForm.change {
                typeForm=it
            }
        }) {
            Text(typeForm.linkText)

        }
    }
}
