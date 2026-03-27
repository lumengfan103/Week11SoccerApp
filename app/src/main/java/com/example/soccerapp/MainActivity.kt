package com.example.soccerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.material3.*

import com.example.soccerapp.data.DataProvider
import com.example.soccerapp.model.Team
import com.example.soccerapp.repository.Repository

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = Repository<Team>()
        DataProvider.getTeams().forEach { repo.add(it) }

        setContent {

            var text by remember { mutableStateOf("") }
            var list by remember { mutableStateOf(repo.getAll()) }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {


                TextField(
                    value = text,
                    onValueChange = {
                        text = it
                        list = repo.filter { team ->
                            team.name.contains(text, ignoreCase = true)
                        }
                    },
                    label = { Text("Search") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))


                Button(
                    onClick = {
                        list = repo.getAll().sortedBy { it.name }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Sort")
                }

                Spacer(modifier = Modifier.height(12.dp))


                list.forEach {
                    Text(
                        text = it.name,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}