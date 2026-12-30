
package com.shikantoptical.app

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun CustomerScreen() {
    val context = LocalContext.current
    val dao = remember {
        AppDatabase.getDatabase(context).customerDao()
    }

    val customers by dao.getAllCustomers()
        .collectAsState(initial = emptyList())

    val scope = rememberCoroutineScope()

    var search by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    var selectedCustomer by remember { mutableStateOf<Customer?>(null) }
    var selectedSection by remember { mutableStateOf("") }

    val filteredCustomers = customers.filter {
        it.name.contains(search, ignoreCase = true) ||
        it.phone.contains(search, ignoreCase = true)
    }

    if (selectedCustomer != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            TextButton(
                onClick = {
                    if (selectedSection.isNotEmpty()) {
                        selectedSection = ""
                    } else {
                        selectedCustomer = null
                    }
                }
            ) {
                Text("← Back")
            }

            if (selectedSection == "prescription") {
                PrescriptionScreen(
                    customerId = selectedCustomer!!.id
                )
            } else if (selectedSection == "details") {
                Text(
                    "Customer Details",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(16.dp))
                Text("Name: ${selectedCustomer!!.name}")
                Text("Phone: ${selectedCustomer!!.phone}")
                Text("Address: ${selectedCustomer!!.address}")
                Text("Age: ${selectedCustomer!!.age}")
                Text("Notes: ${selectedCustomer!!.notes}")
            } else {
                Text(
                    selectedCustomer!!.name,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text("Phone: ${selectedCustomer!!.phone}")

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = { selectedSection = "details" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("CUSTOMER DETAILS")
                }

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = { selectedSection = "prescription" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("EYE PRESCRIPTION")
                }
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Customer Management",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Search Name or Phone") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Add New Customer")
        }

        Spacer(Modifier.height(12.dp))

        Text("Total Customers: ${customers.size}")

        LazyColumn {
            items(filteredCustomers) { customer ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            selectedCustomer = customer
                        }
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(
                            customer.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("Phone: ${customer.phone}")
                        Text("Address: ${customer.address}")

                        TextButton(
                            onClick = {
                                scope.launch {
                                    dao.deleteCustomer(customer)
                                }
                            }
                        ) {
                            Text("Delete Customer")
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Add New Customer") },
            text = {
                Column {
                    OutlinedTextField(
                        name, { name = it },
                        label = { Text("Customer Name") }
                    )
                    OutlinedTextField(
                        phone, { phone = it },
                        label = { Text("Phone Number") }
                    )
                    OutlinedTextField(
                        address, { address = it },
                        label = { Text("Address") }
                    )
                    OutlinedTextField(
                        age, { age = it },
                        label = { Text("Age") }
                    )
                    OutlinedTextField(
                        notes, { notes = it },
                        label = { Text("Notes") }
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (name.isNotBlank()) {
                            scope.launch {
                                dao.insertCustomer(
                                    Customer(
                                        name = name,
                                        phone = phone,
                                        address = address,
                                        age = age,
                                        notes = notes
                                    )
                                )
                            }

                            name = ""
                            phone = ""
                            address = ""
                            age = ""
                            notes = ""
                            showDialog = false
                        }
                    }
                ) {
                    Text("SAVE")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("CANCEL")
                }
            }
        )
    }
}
