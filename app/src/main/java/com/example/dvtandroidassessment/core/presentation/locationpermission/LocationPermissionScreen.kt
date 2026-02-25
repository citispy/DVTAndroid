package com.example.dvtandroidassessment.core.presentation.locationpermission

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.example.dvtandroidassessment.R
import com.example.dvtandroidassessment.core.presentation.components.PrimaryAlertDialog
import com.example.dvtandroidassessment.core.presentation.components.PrimaryButton
import com.example.dvtandroidassessment.core.presentation.components.PulsatingIcon
import com.example.dvtandroidassessment.ui.theme.PreviewTheme
import com.example.dvtandroidassessment.ui.theme.ThemePreviews

@Composable
fun LocationPermissionScreen(
    modifier: Modifier = Modifier,
    onLocationPermissionGranted: () -> Unit
) {
    val context = LocalContext.current
    var hasLocationPermission by remember {
        mutableStateOf(isLocationPermissionGranted(context))
    }
    var showRationale by remember { mutableStateOf(false) }
    var isPermanentlyDenied by remember { mutableStateOf(false) }

    LaunchedEffect(hasLocationPermission) {
        if (hasLocationPermission) {
            onLocationPermissionGranted()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        hasLocationPermission = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true &&
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val activity = context as? Activity
        val rationaleRequired = activity?.shouldShowRequestPermissionRationale(
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == true && activity.shouldShowRequestPermissionRationale(
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
        if (rationaleRequired) {
            showRationale = true
            isPermanentlyDenied = false
        } else {
            showRationale = false
            // This block runs after granting permissions, causing the permanently denied message to display for a second
            if(!hasLocationPermission) {
                isPermanentlyDenied = true
            }
        }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        hasLocationPermission = isLocationPermissionGranted(context)
    }

    LocationPermissionScreen(
        modifier = modifier,
        hasLocationPermission = hasLocationPermission,
        showRationale = showRationale,
        isPermanentlyDenied = isPermanentlyDenied,
        requestPermissions = {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    )
}

@Composable
private fun LocationPermissionScreen(
    modifier: Modifier = Modifier,
    hasLocationPermission: Boolean,
    showRationale: Boolean,
    isPermanentlyDenied: Boolean,
    requestPermissions: () -> Unit
) {

    if (showRationale) {
        PrimaryAlertDialog(
            text = stringResource(R.string.location_rationale_message),
            confirmButtonText = stringResource(R.string.grant_permissions),
            onConfirmButtonClicked = requestPermissions,
            onDismissRequest = { }
        )
    }

    if (isPermanentlyDenied) {
        val context = LocalContext.current
        PrimaryAlertDialog(
            text = stringResource(R.string.location_settings_message),
            confirmButtonText = stringResource(R.string.settings),
            onConfirmButtonClicked = {
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", context.packageName, null)
                }.also {
                    context.startActivity(it)
                }
            },
            onDismissRequest = { }
        )
    }

    if (!hasLocationPermission) {
        Box(modifier = modifier) {
            PermissionsMessage(Modifier.align(Alignment.Center))

            PrimaryButton(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                text = stringResource(R.string.grant_permissions),
                onClick = requestPermissions
            )
        }
    }
}

@Composable
private fun PermissionsMessage(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Text(
            modifier = Modifier
                .padding(horizontal = 32.dp),
            text = "Location",
            style = MaterialTheme.typography.displaySmall,
            textAlign = TextAlign.Center
        )
        Text(
            modifier = Modifier
                .padding(horizontal = 32.dp),
            text = stringResource(R.string.please_grant_location_permissions_to_continue),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        PulsatingIcon(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp),
            icon = painterResource(R.drawable.ic_share_location),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

private fun isLocationPermissionGranted(context: Context): Boolean {
    return ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
}

@ThemePreviews
@Composable
private fun LocationPermissionScreenPreview() {
    PreviewTheme {
        LocationPermissionScreen(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding(),
            hasLocationPermission = false,
            showRationale = false,
            isPermanentlyDenied = false,
            requestPermissions = { }
        )
    }
}
