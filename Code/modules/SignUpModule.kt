import kotlinx.serialization.Serializable

@Serializable
data class SignUpModule(
    val first_name: String,
    val last_name: String,
    val code_phone_number: String,
    val phone_number: String,
    val email: String,
    val currency: String,
    val uid: String,
)
