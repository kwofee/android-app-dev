//package com.example.sample
//
//import android.os.Bundle
//import android.widget.Toast
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.unit.dp
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            UserDetailsForm()
//        }
//    }
//}
//
//@Composable
//fun UserDetailsForm() {
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var phone by remember { mutableStateOf("") }
//
//    val context = LocalContext.current
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text(text = "User Details")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = name,
//            onValueChange = { name = it },
//            label = { Text("Name") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = email,
//            onValueChange = { email = it },
//            label = { Text("Email") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = phone,
//            onValueChange = { phone = it },
//            label = { Text("Phone Number") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//                val message = """
//                    Name: $name
//                    Email: $email
//                    Phone: $phone
//                """.trimIndent()
//
//                Toast.makeText(
//                    context,
//                    message,
//                    Toast.LENGTH_LONG
//                ).show()
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Submit")
//        }
//    }
//}

package com.example.sample
//
//import android.content.Intent
//import android.net.Uri
//import android.os.Bundle
//import android.widget.Toast
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.unit.dp
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            AppNavigation()
//        }
//    }
//}
//
//@Composable
//fun AppNavigation() {
//
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = "user_details"
//    ) {
//
//        composable("user_details") {
//            UserDetailsForm(
//                onNextClick = {
//                    navController.navigate("phone_sms")
//                }
//            )
//        }
//
//        composable("phone_sms") {
//            PhoneSmsScreen()
//        }
//    }
//}
//
//@Composable
//fun UserDetailsForm(
//    onNextClick: () -> Unit
//) {
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var phone by remember { mutableStateOf("") }
//
//    val context = LocalContext.current
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text(text = "User Details")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = name,
//            onValueChange = { name = it },
//            label = { Text("Name") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = email,
//            onValueChange = { email = it },
//            label = { Text("Email") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = phone,
//            onValueChange = { phone = it },
//            label = { Text("Phone Number") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//                val message = """
//                    Name: $name
//                    Email: $email
//                    Phone: $phone
//                """.trimIndent()
//
//                Toast.makeText(
//                    context,
//                    message,
//                    Toast.LENGTH_LONG
//                ).show()
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Submit")
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Button(
//            onClick = onNextClick,
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Go to Phone & SMS")
//        }
//    }
//}
//
//@Composable
//fun PhoneSmsScreen() {
//
//    var phoneNumber by remember { mutableStateOf("") }
//    var message by remember { mutableStateOf("") }
//
//    val context = LocalContext.current
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text(text = "Phone & SMS")
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = phoneNumber,
//            onValueChange = { phoneNumber = it },
//            label = { Text("Phone Number") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = message,
//            onValueChange = { message = it },
//            label = { Text("SMS Message") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(
//            onClick = {
//                val intent = Intent(
//                    Intent.ACTION_DIAL,
//                    Uri.parse("tel:$phoneNumber")
//                )
//
//                context.startActivity(intent)
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Call")
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Button(
//            onClick = {
//                val intent = Intent(Intent.ACTION_SENDTO).apply {
//                    data = Uri.parse("smsto:$phoneNumber")
//                    putExtra("sms_body", message)
//                }
//
//                context.startActivity(intent)
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Send SMS")
//        }
//    }
//}

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.graphics.*
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.content.Context
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "user_details"
    ) {

        composable("user_details") {
            UserDetailsForm(
                onNextClick = {
                    navController.navigate("phone_sms")
                },
                onGraphicsClick = {
                    navController.navigate("graphics")
                }
            )
        }

        composable("phone_sms") {
            PhoneSmsScreen(
                onGraphicsClick = {
                    navController.navigate("graphics")
                }
            )
        }

        composable("graphics") {
            GraphicsScreen()
        }
    }
}


// --------------------------------------------------
// USER DETAILS
// --------------------------------------------------

@Composable
fun UserDetailsForm(
    onNextClick: () -> Unit,
    onGraphicsClick: () -> Unit
) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "User Details")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val message = """
                    Name: $name
                    Email: $email
                    Phone: $phone
                """.trimIndent()

                Toast.makeText(
                    context,
                    message,
                    Toast.LENGTH_LONG
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onNextClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Go to Phone & SMS")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onGraphicsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Graphics & Multimedia")
        }
    }
}


// --------------------------------------------------
// PHONE & SMS
// --------------------------------------------------

@Composable
fun PhoneSmsScreen(
    onGraphicsClick: () -> Unit
) {

    var phoneNumber by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "Phone & SMS")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("SMS Message") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:$phoneNumber")
                )

                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Call")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("smsto:$phoneNumber")
                    putExtra("sms_body", message)
                }

                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Send SMS")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onGraphicsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Graphics & Multimedia")
        }
    }
}


// ==================================================
// GRAPHICS SCREEN
// ==================================================

@Composable
fun GraphicsScreen() {

    var showOpenGL by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Graphics & Multimedia API",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = {
                    showOpenGL = false
                }
            ) {
                Text("Canvas")
            }

            Button(
                onClick = {
                    showOpenGL = true
                }
            ) {
                Text("OpenGL ES")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (showOpenGL) {

            Text(
                text = "OpenGL ES - Rotating Triangle",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                factory = { context ->
                    MyGLSurfaceView(context)
                }
            )

        } else {

            Text(
                text = "Canvas API - 2D Drawing & Animation",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                factory = { context ->
                    CanvasDemoView(context)
                }
            )
        }
    }
}


// ==================================================
// CANVAS API
// ==================================================

class CanvasDemoView(context: Context) : View(context) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private var circleX = 100f
    private var direction = 1

    override fun onDraw(canvas: Canvas) {

        super.onDraw(canvas)

        canvas.drawColor(Color.WHITE)

        // -----------------------------
        // Text
        // -----------------------------

        paint.shader = null
        paint.color = Color.BLACK
        paint.textSize = 50f
        paint.typeface = Typeface.DEFAULT_BOLD

        canvas.drawText(
            "Canvas API",
            40f,
            70f,
            paint
        )

        // -----------------------------
        // Rectangle
        // -----------------------------

        paint.color = Color.rgb(60, 120, 200)

        canvas.drawRect(
            50f,
            110f,
            500f,
            250f,
            paint
        )

        // -----------------------------
        // Circle
        // -----------------------------

        paint.color = Color.rgb(220, 70, 70)

        canvas.drawCircle(
            circleX,
            350f,
            60f,
            paint
        )

        // -----------------------------
        // Line
        // -----------------------------

        paint.color = Color.BLACK
        paint.strokeWidth = 8f

        canvas.drawLine(
            50f,
            480f,
            500f,
            480f,
            paint
        )

        // -----------------------------
        // Gradient
        // -----------------------------

        paint.shader = LinearGradient(
            50f,
            520f,
            500f,
            620f,
            Color.BLUE,
            Color.GREEN,
            Shader.TileMode.CLAMP
        )

        canvas.drawRect(
            50f,
            520f,
            500f,
            620f,
            paint
        )

        paint.shader = null

        // -----------------------------
        // Animation
        // -----------------------------

        circleX += 5f * direction

        if (circleX > width - 60) {
            direction = -1
        }

        if (circleX < 60) {
            direction = 1
        }

        postInvalidateOnAnimation()
    }
}


// ==================================================
// OPENGL ES
// ==================================================

class MyGLSurfaceView(context: Context) : GLSurfaceView(context) {

    private val renderer: MyGLRenderer

    init {

        // Use OpenGL ES 2.0
        setEGLContextClientVersion(2)

        renderer = MyGLRenderer()

        setRenderer(renderer)

        // Continuously render for animation
        renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY
    }
}


// ==================================================
// OPENGL RENDERER
// ==================================================

class MyGLRenderer : GLSurfaceView.Renderer {

    private lateinit var triangle: Triangle

    private var angle = 0f

    override fun onSurfaceCreated(
        gl: GL10?,
        config: EGLConfig?
    ) {

        GLES20.glClearColor(
            0.05f,
            0.05f,
            0.05f,
            1.0f
        )

        triangle = Triangle()
    }

    override fun onSurfaceChanged(
        gl: GL10?,
        width: Int,
        height: Int
    ) {

        GLES20.glViewport(
            0,
            0,
            width,
            height
        )
    }

    override fun onDrawFrame(
        gl: GL10?
    ) {

        GLES20.glClear(
            GLES20.GL_COLOR_BUFFER_BIT
        )

        triangle.draw(angle)

        angle += 1f
    }
}


// ==================================================
// OPENGL TRIANGLE
// ==================================================

class Triangle {

    private val vertexShaderCode = """
        attribute vec4 vPosition;

        uniform float rotation;

        void main() {

            float c = cos(rotation);
            float s = sin(rotation);

            mat4 rotationMatrix = mat4(
                 c,  s, 0.0, 0.0,
                -s,  c, 0.0, 0.0,
                 0.0, 0.0, 1.0, 0.0,
                 0.0, 0.0, 0.0, 1.0
            );

            gl_Position = rotationMatrix * vPosition;
        }
    """.trimIndent()


    private val fragmentShaderCode = """
        precision mediump float;

        void main() {

            gl_FragColor = vec4(
                0.2,
                0.7,
                1.0,
                1.0
            );
        }
    """.trimIndent()


    private val vertices = floatArrayOf(

        0.0f,  0.6f, 0.0f,

        -0.6f, -0.6f, 0.0f,

        0.6f, -0.6f, 0.0f
    )


    private val vertexBuffer: FloatBuffer =
        ByteBuffer
            .allocateDirect(vertices.size * 4)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()
            .apply {

                put(vertices)
                position(0)
            }


    private val program: Int


    init {

        val vertexShader = loadShader(
            GLES20.GL_VERTEX_SHADER,
            vertexShaderCode
        )

        val fragmentShader = loadShader(
            GLES20.GL_FRAGMENT_SHADER,
            fragmentShaderCode
        )

        program = GLES20.glCreateProgram()

        GLES20.glAttachShader(
            program,
            vertexShader
        )

        GLES20.glAttachShader(
            program,
            fragmentShader
        )

        GLES20.glLinkProgram(program)
    }


    fun draw(angle: Float) {

        GLES20.glUseProgram(program)

        val positionHandle =
            GLES20.glGetAttribLocation(
                program,
                "vPosition"
            )

        val rotationHandle =
            GLES20.glGetUniformLocation(
                program,
                "rotation"
            )


        GLES20.glEnableVertexAttribArray(
            positionHandle
        )


        GLES20.glVertexAttribPointer(
            positionHandle,
            3,
            GLES20.GL_FLOAT,
            false,
            3 * 4,
            vertexBuffer
        )


        GLES20.glUniform1f(
            rotationHandle,
            Math.toRadians(
                angle.toDouble()
            ).toFloat()
        )


        GLES20.glDrawArrays(
            GLES20.GL_TRIANGLES,
            0,
            3
        )


        GLES20.glDisableVertexAttribArray(
            positionHandle
        )
    }


    private fun loadShader(
        type: Int,
        shaderCode: String
    ): Int {

        val shader = GLES20.glCreateShader(type)

        GLES20.glShaderSource(
            shader,
            shaderCode
        )

        GLES20.glCompileShader(shader)

        return shader
    }
}