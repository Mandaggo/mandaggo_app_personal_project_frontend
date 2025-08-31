package com.example.mandaggo_app_personal_project.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.mandaggo_app_personal_project.R
import com.example.mandaggo_app_personal_project.model.LoginRequest
import com.example.mandaggo_app_personal_project.model.LoginResponse
import com.example.mandaggo_app_personal_project.network.ApiClient
import com.example.mandaggo_app_personal_project.network.AuthApi
import com.example.mandaggo_app_personal_project.network.TokenManager
import com.example.mandaggo_app_personal_project.ui.main.MainActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var authApi: AuthApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ 자동 로그인 체크
        val savedToken = TokenManager.getToken(this)
        if (!savedToken.isNullOrEmpty()) {
            // 이미 로그인된 상태 → MainActivity로 이동
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        // Retrofit 초기화
        authApi = ApiClient.getAuthApi(this)


        val etUsername: TextInputEditText = findViewById(R.id.etUsername)
        val etPassword: TextInputEditText = findViewById(R.id.etPassword)
        val btnLogin: MaterialButton = findViewById(R.id.btnLogin)
        val btnSignup: MaterialButton = findViewById(R.id.btnSignup)

        val btnNaver: MaterialButton = findViewById(R.id.btnNaver)
        val btnKakao: MaterialButton = findViewById(R.id.btnKakao)
        val btnGoogle: MaterialButton = findViewById(R.id.btnGoogle)

        // 로그인 버튼 클릭
        btnLogin.setOnClickListener {
            val userId = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (userId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "아이디와 비밀번호를 입력하세요", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = LoginRequest(userId, password)

            authApi.login(request).enqueue(object : Callback<LoginResponse> {
                override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                    if (response.isSuccessful) {
                        val token = response.body()?.token
                        if (!token.isNullOrEmpty()) {
                            TokenManager.saveToken(this@LoginActivity, token)
                            Toast.makeText(this@LoginActivity, "로그인 성공!", Toast.LENGTH_SHORT).show()

                            // MainActivity로 이동
                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                            finish()
                        }
                    } else {
                        AlertDialog.Builder(this@LoginActivity)
                            .setTitle("로그인 실패")
                            .setMessage("회원가입이 필요합니다. 이동하시겠습니까?")
                            .setPositiveButton("예") { _, _ ->
                                startActivity(Intent(this@LoginActivity, SignupActivity::class.java))
                            }
                            .setNegativeButton("아니오", null)
                            .show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    Toast.makeText(this@LoginActivity, "통신 오류: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        // 회원가입 버튼
        btnSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // 소셜 로그인 (더미)
        btnNaver.setOnClickListener {
            Toast.makeText(this, "네이버 로그인 준비중", Toast.LENGTH_SHORT).show()
        }

        btnKakao.setOnClickListener {
            Toast.makeText(this, "카카오 로그인 준비중", Toast.LENGTH_SHORT).show()
        }

        btnGoogle.setOnClickListener {
            Toast.makeText(this, "구글 로그인 준비중", Toast.LENGTH_SHORT).show()
        }
    }
}
