package com.mahindra.flavor_poc


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mahindra.flavor_poc.ui.theme.Flavor_POCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Flavor_POCTheme {
                Scaffold(modifier = Modifier.fillMaxSize().background(color = colorResource(R.color.maintheme))) { innerPadding ->
                    val sampleText = Sample().getSampleText()
                    val buttonCount = Sample().getButtonCount()
                    val scrollState = rememberScrollState()

                    val propertyId = vehiclePropertiesConfig().getPropertyId()


                    Column(modifier = Modifier.fillMaxWidth().verticalScroll(scrollState).background(color = colorResource(R.color.maintheme))) {
                        Text(text = sampleText,
                            color = colorResource(id = R.color.black),
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(16.dp)
                        )


                        Text(
                            text = "Vehicle Property: $propertyId",
                            color = colorResource(id = R.color.black),
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(16.dp)
                        )

                        ButtonList(buttonCount)
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun ButtonList(count: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        repeat(count) { index ->
            Button(onClick = { /* TODO: Add action */ }, modifier = Modifier.padding(vertical = 4.dp)) {
                Text(text = "Button ${index + 1}")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Flavor_POCTheme {
        Greeting("Android")
    }
}