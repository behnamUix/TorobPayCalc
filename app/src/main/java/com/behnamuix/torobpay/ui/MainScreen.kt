package com.behnamuix.torobpay.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.behnamuix.torobpay.domain.CalculationEngine
import com.behnamuix.torobpay.ui.components.DetailsCard
import com.behnamuix.torobpay.ui.components.HeroCard
import com.behnamuix.torobpay.ui.components.TopHeader

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.toastMessage) {
        uiState.toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.onToastDismissed()
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            containerColor = Color(0xFFF6F7FA)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 18.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.Start
            ) {
                TopHeader()

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "مبلغ خالص مورد نظر",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = uiState.amountInput,
                    onValueChange = viewModel::onAmountInputChanged,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    placeholder = { Text("مبلغ را وارد کنید", color = Color.Gray) },
                    trailingIcon = {
                        if (uiState.amountInput.isNotEmpty()) {
                            IconButton(onClick = viewModel::onClearAmount) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear Amount",
                                    tint = Color.Gray
                                )
                            }
                        }
                    },
                    suffix = { Text("تومان", color = Color.Gray) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color(0xFFE52C39),
                        unfocusedBorderColor = Color(0xFFE0E0E0)
                    )
                )

                if (uiState.amountError != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = uiState.amountError!!,
                        color = Color(0xFFB5142A),
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val totalRateStr = CalculationEngine.calculateTotalDeductionRatePercentage(uiState.f, uiState.t)
                    Text(
                        text = "نرخ کل کسورات  $totalRateStr",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF424242)
                    )

                    TextButton(onClick = viewModel::onOpenRatesSheet) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Edit Rates",
                                modifier = Modifier.size(16.dp),
                                tint = Color(0xFFE52C39)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "ویرایش نرخ‌ها",
                                fontSize = 13.sp,
                                color = Color(0xFFE52C39),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                HeroCard(
                    result = uiState.calculationResult,
                    onCopyClick = { viewModel.onCopyClicked(context) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                DetailsCard(
                    result = uiState.calculationResult,
                    f = uiState.f,
                    t = uiState.t
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "نرخ‌ها را با آخرین صورت‌حساب خود بررسی کنید.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            if (uiState.isSheetVisible) {
                RatesBottomSheet(
                    draftFInput = uiState.draftFInput,
                    draftTInput = uiState.draftTInput,
                    draftError = uiState.draftError,
                    isValid = uiState.isDraftValid,
                    onDraftFChanged = viewModel::onDraftFChanged,
                    onDraftTChanged = viewModel::onDraftTChanged,
                    onSaveClick = viewModel::onSaveRates,
                    onResetClick = viewModel::onResetRatesToDefault,
                    onDismissRequest = viewModel::onCloseRatesSheet
                )
            }
        }
    }
}
