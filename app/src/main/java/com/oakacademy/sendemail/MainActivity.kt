package com.oakacademy.sendemail

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oakacademy.sendemail.ui.theme.SendEmailTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SendEmailTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainEmailScreen(innerPadding,this)
                }
            }
        }
    }
}

@Composable
fun MainEmailScreen(paddingValues: PaddingValues,context: ComponentActivity) {

    var address by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(paddingValues),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = address,
            onValueChange = {address = it},
            label = {Text("Mail to")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = subject,
            onValueChange = {subject = it},
            label = {Text("Subject")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = message,
            onValueChange = {message = it},
            label = {Text("Message")},
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp).height(150.dp)
        )
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if (address.isNotEmpty() && subject.isNotEmpty() && message.isNotEmpty()){
                    sendEmail(context,address,subject,message)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 24.dp).height(60.dp)
        ) {
            Text("Send", fontSize = 18.sp)
        }

    }

}

private fun sendEmail(
    context : ComponentActivity,
    targetEmail : String,
    subject : String,
    message : String
){
    //Intent
    val emailIntent = Intent(Intent.ACTION_SEND).apply {

        //MIME -> Multipurpose Internet Mail Extensions
        //image/PNG
        //MIME types to send email -> text/plain */* message/rfc822
        type = "*/*"
        putExtra(Intent.EXTRA_EMAIL,arrayOf(targetEmail))
        putExtra(Intent.EXTRA_SUBJECT,subject)
        putExtra(Intent.EXTRA_TEXT,message)

    }

    if (emailIntent.resolveActivity(context.packageManager) != null){

        context.startActivity(Intent.createChooser(emailIntent,"Choose an app"))

    }else{
        Toast.makeText(context,"No email application found!", Toast.LENGTH_SHORT).show()
    }
}


















