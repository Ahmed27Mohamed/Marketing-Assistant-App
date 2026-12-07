

@Composable
fun InformationTextField(
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    hint: String,
    textError: String,
    image: DrawableResource,
) {
    OutlinedTextField(
        shape = RoundedCornerShape(10.dp),
        value = value,
        onValueChange = onValueChange,
        label = { Text(hint, color = Color.Gray) },
        placeholder = { Text("") },
        leadingIcon = {
            Icon(
                painter = painterResource(image),
                contentDescription = "User Icon",
                tint = mainColor
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = textError,
                    color = Color.Red,
                    fontSize = 12.sp
                )
            }
        },
        modifier = Modifier
            .fillMaxWidth(),
    )
}

@Composable
fun InformationTextFieldPassword(
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean,
    hint: String,
    textError: String,
    image: DrawableResource,
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    OutlinedTextField(
        shape = RoundedCornerShape(10.dp),
        value = value,
        onValueChange = onValueChange,
        label = { Text(hint, color = Color.Gray) },
        placeholder = { Text("") },
        leadingIcon = {
            Icon(
                painter = painterResource(image),
                contentDescription = "User Icon",
                tint = mainColor
            )
        },
        singleLine = true,
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            val icon =
                if (passwordVisible) painterResource(Res.drawable.visibility) else painterResource(
                    Res.drawable.visibilityoff
                )
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    icon,
                    contentDescription = "إظهار/إخفاء",
                    tint = mainColor
                )
            }
        },
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = textError,
                    color = Color.Red,
                    fontSize = 12.sp
                )
            }
        },
        modifier = Modifier
            .fillMaxWidth(),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryCodeWithPhoneInput(
    phoneValue: String,
    onPhoneChange: (String) -> Unit,
    onCountryCodeChange: (String) -> Unit,
    countryCode: String,
    hint: String,
    image: DrawableResource,
    keyboardType: KeyboardType = KeyboardType.Number,
    isError: Boolean,
    textError: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {

        OutlinedTextField(
            shape = RoundedCornerShape(10.dp),
            value = phoneValue,
            onValueChange = { onPhoneChange(it) },
            label = { Text(hint, color = Color.Gray) },
            placeholder = { Text("") },
            leadingIcon = {
                Icon(
                    painter = painterResource(image),
                    contentDescription = "User Icon",
                    tint = mainColor
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            singleLine = true,
            isError = isError,
            supportingText = {
                if (isError) {
                    Text(
                        text = textError,
                        color = Color.Red,
                        fontSize = 12.sp
                    )
                }
            },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        OutlinedTextField(
            value = countryCode,
            onValueChange = { onCountryCodeChange(it) },
            label = { Text("(كود الدولة 966+)") },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(10.dp),
            isError = isError,
            supportingText = {
                if (countryCode > 4.toString()) {
                    Text("كود الدولة كبير جدا")
                }
            },
            modifier = Modifier.weight(0.5f)
        )

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InformationCurrencyDropdown(
    selectedCurrency: String,
    onCurrencySelected: (String) -> Unit,
    isError: Boolean,
    hint: String = "العملة",
    textError: String = "يرجى اختيار العملة"
) {
    val currencies = listOf(
        "USD - دولار",
        "EUR - يورو",
        "SAR - ريال سعودي",
        "EGP - جنيه مصري",
        "AED - درهم إماراتي"
    )
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
                    .padding(bottom = if (isError) 4.dp else 0.dp),
                value = selectedCurrency,
                onValueChange = {},
                readOnly = true,
                isError = isError,
                supportingText = {},
                label = { Text(hint, color = Color.Gray) },
                trailingIcon = {
                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            painter = painterResource(Res.drawable.arrowdropdown),
                            contentDescription = null,
                            tint = mainColor
                        )
                    }
                },
                shape = RoundedCornerShape(10.dp)
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                currencies.forEach { currency ->
                    DropdownMenuItem(
                        text = { Text(currency) },
                        onClick = {
                            onCurrencySelected(currency)
                            expanded = false
                        }
                    )
                }
            }
        }
        if (isError) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = textError,
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}