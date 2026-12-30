package com.shikantoptical.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PrescriptionScreen(customerId: Int) {
    val context = LocalContext.current
    val dao = remember {
        AppDatabase.getDatabase(context).prescriptionDao()
    }

    val prescriptions by dao.getByCustomer(customerId)
        .collectAsState(initial = emptyList())

    val scope = rememberCoroutineScope()

    var rightSph by remember { mutableStateOf("") }
    var rightCyl by remember { mutableStateOf("") }
    var rightAxis by remember { mutableStateOf("") }
    var leftSph by remember { mutableStateOf("") }
    var leftCyl by remember { mutableStateOf("") }
    var leftAxis by remember { mutableStateOf("") }
    var addPower by remember { mutableStateOf("") }
    var pd by remember { mutableStateOf("") }
    var doctorName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Eye Prescription",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        Text("RIGHT EYE (OD)", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            rightSph, { rightSph = it },
            label = { Text("SPH") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            rightCyl, { rightCyl = it },
            label = { Text("CYL") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            rightAxis, { rightAxis = it },
            label = { Text("AXIS") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text("LEFT EYE (OS)", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            leftSph, { leftSph = it },
            label = { Text("SPH") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            leftCyl, { leftCyl = it },
            label = { Text("CYL") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            leftAxis, { leftAxis = it },
            label = { Text("AXIS") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            addPower, { addPower = it },
            label = { Text("ADD Power") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            pd, { pd = it },
            label = { Text("PD (mm)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            doctorName, { doctorName = it },
            label = { Text("Doctor Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                scope.launch {
                    dao.insert(
                        Prescription(
                            customerId = customerId,
                            rightSph = rightSph,
                            rightCyl = rightCyl,
                            rightAxis = rightAxis,
                            leftSph = leftSph,
                            leftCyl = leftCyl,
                            leftAxis = leftAxis,
                            addPower = addPower,
                            pd = pd,
                            doctorName = doctorName
                        )
                    )

                    rightSph = ""
                    rightCyl = ""
                    rightAxis = ""
                    leftSph = ""
                    leftCyl = ""
                    leftAxis = ""
                    addPower = ""
                    pd = ""
                    doctorName = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SAVE PRESCRIPTION")
        }

        Spacer(Modifier.height(20.dp))

        Text("Previous Prescriptions", style = MaterialTheme.typography.titleLarge)

        LazyColumn {
            items(prescriptions) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("RIGHT: ${item.rightSph} / ${item.rightCyl} / ${item.rightAxis}")
                        Text("LEFT: ${item.leftSph} / ${item.leftCyl} / ${item.leftAxis}")
                        Text("ADD: ${item.addPower}    PD: ${item.pd}")
                        Text("Doctor: ${item.doctorName}")

                        Text(
                            SimpleDateFormat(
                                "dd MMM yyyy",
                                Locale.getDefault()
                            ).format(Date(item.prescriptionDate))
                        )
                    }
                }
            }
        }
    }
}
