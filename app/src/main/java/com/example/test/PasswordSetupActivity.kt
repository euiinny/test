package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PasswordSetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_setup)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        val btnComplete = findViewById<Button>(R.id.btnComplete)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etPasswordConfirm = findViewById<EditText>(R.id.etPasswordConfirm)

        // 뒤로가기 버튼 클릭 시 현재 화면 닫기
        btnBack.setOnClickListener {
            finish()
        }

        btnComplete.setOnClickListener {
            val pw = etPassword.text.toString()
            val pwConfirm = etPasswordConfirm.text.toString()

            if (pw.length < 4) {
                Toast.makeText(this, "비밀번호 4자리를 입력해주세요.", Toast.LENGTH_SHORT).show()
            } else if (pw != pwConfirm) {
                Toast.makeText(this, "비밀번호가 일치하지 않습니다.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "회원가입이 완료되었습니다!", Toast.LENGTH_SHORT).show()
                // 여기서 로그인 화면으로 돌아가거나 메인 화면으로 이동
                finishAffinity() // 모든 액티비티 종료 후 앱 재시작 느낌으로 처리 가능
            }
        }
    }
}