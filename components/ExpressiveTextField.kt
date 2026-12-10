package com.filbanfi.designpack.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.theme.ExpressiveShapes

/**
 * M3 Expressive text field with squircle shape and animated focus states.
 * 
 * Supports all input types (text, password, phone, email, etc.) via 
 * [keyboardOptions] and [isPassword].
 */
@Composable
fun ExpressiveTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    isPassword: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: @Composable (() -> Unit)? = null
) {
    val visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None

    // Animated border thickness on focus for a subtle "breathing" effect
    val focusedBorderWidth by animateDpAsState(
        targetValue = if (isError) 2.dp else 1.dp, // M3 standard handles focus via color, but we can tweak if needed. 
        // Actually, OutlinedTextField handles focus border natively. Let's rely on color animation.
        animationSpec = AppMotion.component,
        label = "tfBorder"
    )

    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            label = if (label != null) {
                { Text(text = label, style = MaterialTheme.typography.bodyMedium) }
            } else null,
            placeholder = if (placeholder != null) {
                { Text(text = placeholder, style = MaterialTheme.typography.bodyMedium) }
            } else null,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            singleLine = singleLine,
            maxLines = maxLines,
            enabled = enabled,
            isError = isError,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            shape = ExpressiveShapes.medium, // Squircle shape
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedLabelColor = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                cursorColor = MaterialTheme.colorScheme.primary,
                errorBorderColor = MaterialTheme.colorScheme.error,
                errorLabelColor = MaterialTheme.colorScheme.error,
                errorTextColor = MaterialTheme.colorScheme.onSurface,
                errorSupportingTextColor = MaterialTheme.colorScheme.error,
                errorTrailingIconColor = MaterialTheme.colorScheme.error
            )
        )
        
        if (supportingText != null) {
            supportingText()
        }
    }
}

// --- Helper examples on how to use it for different types ---

/*
@Composable
fun PasswordFieldExample() {
    var password by remember { mutableStateOf("") }
    ExpressiveTextField(
        value = password,
        onValueChange = { password = it },
        label = "Password",
        isPassword = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}

@Composable
fun PhoneFieldExample() {
    var phone by remember { mutableStateOf("") }
    ExpressiveTextField(
        value = phone,
        onValueChange = { phone = it },
        label = "Phone Number",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
    )
}

@Composable
fun EmailFieldExample() {
    var email by remember { mutableStateOf("") }
    ExpressiveTextField(
        value = email,
        onValueChange = { email = it },
        label = "Email Address",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}
*/
