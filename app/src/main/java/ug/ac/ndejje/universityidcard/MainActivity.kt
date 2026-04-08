package ug.ac.ndejje.universityidcard

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import ug.ac.ndejje.universityidcard.ui.theme.NdejjeUniversityIdCardTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NdejjeUniversityIdCardTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        StudentID()
                    }
                }
            }
        }
    }
}

@Composable
fun StudentID() {
    val Number = "GROUP 2"

    ElevatedCard(
        modifier = Modifier
            .width(350.dp)
            .height(200.dp),

        shape = RoundedCornerShape(12.dp),
        // ADD THIS BLOCK BELOW:
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
        ) {

            // WATERMARK BACKGROUND
            Image(
                painter = painterResource(id = R.drawable.ndu),
                contentDescription = "watermark",
                modifier = Modifier
                    .padding(top = 55.dp)
                    .size(120.dp) // Increased size
                    .align(Alignment.CenterStart)
                    .offset(x = (-40).dp)
                    .alpha(0.09f)
            )

            Image(
                painter = painterResource(id = R.drawable.ndu),
                contentDescription = "watermark",
                modifier = Modifier
                    .padding(top = 55.dp)
                    .size(120.dp) // Increased size
                    .align(Alignment.CenterEnd)
                    .offset(x = 30.dp)
                    .alpha(0.09f)
            )

            Column(modifier = Modifier.fillMaxSize()) {

                // HEADER
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(Color(0xFF8B1E1E))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 15.dp),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.flag),
                            contentDescription = "flag",
                            modifier = Modifier
                                .size(55.dp)
                                .padding(top = 8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(35.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.student_name),
                        style = MaterialTheme.typography.headlineSmall,
                        fontSize = 16.sp, // Overriding size to fit the card
                        lineHeight = 14.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically // This aligns them on the same line
                    ) {
                        Text(
                            text = "programme: ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 14.sp
                        )
                        Text(
                            text = stringResource(R.string.programme),
                            fontSize = 11.sp,
                            lineHeight = 14.sp
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Registration number: ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 11.sp
                        )
                        Text(
                            text = stringResource(R.string.reg_no),
                            fontSize = 11.sp,
                            lineHeight = 11.sp
                        )
                    }

                    HorizontalDivider(

                        modifier = Modifier.padding(vertical = 2.dp, horizontal = 40.dp),

                        thickness = 1.dp,

                        color = MaterialTheme.colorScheme.outlineVariant

                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Date of Issue: ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 11.sp
                        )
                        Text(
                            text = "01/02/2026",
                            fontSize = 11.sp,
                            lineHeight = 11.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Expiry date: ",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 11.sp
                        )
                        Text(
                            text = "01/02/2029",
                            fontSize = 11.sp,
                            lineHeight = 11.sp
                        )
                    }


                    Spacer(modifier = Modifier.height(4.dp))

                    // BARCODE COMPONENT
                    StudentBarcode(Number)
                }

                // FOOTER
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .background(Color(0xFF8B1E1E))
                )
            }

            // OVERLAPPING LOGO
            Image(
                painter = painterResource(id = R.drawable.ndu),
                contentDescription = "logo",
                modifier = Modifier
                    .padding(start = 15.dp)
                    .size(width = 57.dp, height = 65.dp)
                    .offset(y = 4.dp)
                    .background(color = Color.White, shape = RoundedCornerShape(60))
                    .clip(RoundedCornerShape(50))
                    .align(Alignment.TopStart)
                    .padding(2.dp)
            )

            // STUDENT PHOTO
            Image(
                painter = painterResource(id = R.drawable.my_pspt),
                contentDescription = "photo",
                modifier = Modifier
                    .size(85.dp)
                    .offset(y = 3.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color(0xFF8B1E1E), CircleShape)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .align(Alignment.TopCenter),
                contentScale = ContentScale.Crop
            )
        }
    }
}



@Composable
fun StudentBarcode(data: String) {
    var barcodeBitmap by remember { mutableStateOf<Bitmap?>(null) }

    LaunchedEffect(data) {        try {
        val barcodeEncoder = BarcodeEncoder()
        val bitmap = barcodeEncoder.encodeBitmap(
            data,
            BarcodeFormat.CODE_128,
            800,
            100
        )
        barcodeBitmap = bitmap
    } catch (e: Exception) {
        e.printStackTrace()
    }
    }

    barcodeBitmap?.let { bitmap ->
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = "Student Barcode",
            modifier = Modifier
                .width(180.dp)
                .height(25.dp)
                .background(Color.White)
                .padding(horizontal = 1.dp, vertical = 0.dp),
            contentScale = ContentScale.FillBounds
        )
    }
}

@Preview(
    showBackground = true
)
@Composable
fun IDPreview() {
    NdejjeUniversityIdCardTheme() {
        StudentID()
    }
}