package com.example.myapplication.my_composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.my_packets.Comment

@Composable
fun CommentElement(comment: Comment){
    Row(modifier= Modifier.fillMaxWidth().padding(vertical = 10.dp).background(MaterialTheme.colorScheme.primary).padding(vertical = 20.dp),horizontalArrangement = Arrangement.SpaceAround,){
        Column{
            AppText(comment.username)
            AppText(comment.text,modifier=Modifier.padding(top=10.dp))
        }
        if(comment.isYour){
            Row{
                IconButton(onClick = {}) {
                    Icon(
                        imageVector=Icons.Default.Delete,
                        contentDescription="Видалити",
                        tint= MaterialTheme.colorScheme.tertiary
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        imageVector=Icons.Default.Edit,
                        contentDescription="Редагувати",
                        tint= MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}