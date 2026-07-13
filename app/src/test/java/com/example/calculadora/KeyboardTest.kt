package com.example.calculadora

import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.example.calculadora.components.Keyboard
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = RobolectricDeviceQualifiers.Pixel5)
class KeyboardTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun testKeyboard() {
        composeRule.setContent {
            Keyboard()
        }
    }
}