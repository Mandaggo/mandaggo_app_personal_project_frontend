package com.example.mandaggo_app_personal_project.ui.login

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.model.SignupRequest
import com.example.mandaggo_app_personal_project.model.SignupResponse
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.example.mandaggo_app_personal_project.network.AuthApi
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SignupActivity : AppCompatActivity() {

    private val authApi: AuthApi by lazy {
        ApiClient.getAuthApi(this)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val etUserId: TextInputEditText = findViewById(R.id.etSignupUserId)
        val etNickname: TextInputEditText = findViewById(R.id.etSignupNickname)
        val etPassword: TextInputEditText = findViewById(R.id.etSignupPassword)
        val btnSignup: MaterialButton = findViewById(R.id.btnSignupSubmit)

        btnSignup.setOnClickListener {
            val userId = etUserId.text.toString().trim()
            val nickname = etNickname.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (userId.isEmpty() || nickname.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "모든 항목을 입력해주세요.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = SignupRequest(userId, nickname, password)

            authApi.signup(request).enqueue(object : Callback<SignupResponse> {
                override fun onResponse(call: Call<SignupResponse>, response: Response<SignupResponse>) {
                    if (response.isSuccessful && response.body()?.isSuccess == true) {
                        Toast.makeText(this@SignupActivity, "회원가입 성공!", Toast.LENGTH_SHORT).show()
                        finish() // LoginActivity로 복귀
                    } else {
                        Toast.makeText(this@SignupActivity, "회원가입 실패", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<SignupResponse>, t: Throwable) {
                    Toast.makeText(this@SignupActivity, "통신 오류: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}
