package com.example.kotlinhw1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // 宣告元件 (使用 lateinit var 在 onCreate 中初始化)
    private lateinit var edName: EditText
    private lateinit var tvText: TextView
    private lateinit var tvName: TextView
    private lateinit var tvWinner: TextView
    private lateinit var tvMmora: TextView
    private lateinit var tvCmora: TextView
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var btnMora: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 綁定元件 (FindViewById)
        // 注意：為了符合 Kotlin 慣例，我將變數名稱從 ed_name 改為 edName，但 ID 仍是 R.id.ed_name
        edName = findViewById(R.id.ed_name)

        tvText = findViewById(R.id.tv_text)
        tvName = findViewById(R.id.tv_name)
        tvWinner = findViewById(R.id.tv_winner)
        tvMmora = findViewById(R.id.tv_mmora)
        tvCmora = findViewById(R.id.tv_cmora)

        btnScissor = findViewById(R.id.btn_scissor)
        btnStone = findViewById(R.id.btn_stone)
        btnPaper = findViewById(R.id.btn_paper)

        btnMora = findViewById(R.id.btn_mora)

        // 2. 設定按鈕監聽 (使用 Kotlin Lambda 語法: setOnClickListener { ... })
        btnMora.setOnClickListener {
            val playerName = edName.text.toString()

            // 檢查姓名是否為空
            if (playerName.isEmpty()) { // Kotlin 習慣使用 isEmpty()
                tvText.text = "請輸入玩家姓名"
            } else {
                // 決定玩家出拳
                val playerMoraText = when {
                    btnScissor.isChecked -> "剪刀"
                    btnStone.isChecked -> "石頭"
                    else -> "布"
                }

                // 電腦出拳 (0:剪刀, 1:石頭, 2:布)
                // 使用 Kotlin 的 Random 函式，更簡潔
                val computerRandom = Random.nextInt(3) // 生成 0, 1, 2
                val computerMoraText = when (computerRandom) {
                    0 -> "剪刀"
                    1 -> "石頭"
                    else -> "布"
                }

                // 3. 更新畫面資訊
                tvName.text = "名字\n$playerName"
                tvMmora.text = "我方出拳\n$playerMoraText"
                tvCmora.text = "電腦出拳\n$computerMoraText"

                // 4. 判斷勝負邏輯 (使用 when 表達式)
                when {
                    // 玩家贏的條件:
                    // (玩家剪刀 & 電腦布: 2) OR (玩家石頭 & 電腦剪刀: 0) OR (玩家布 & 電腦石頭: 1)
                    (btnScissor.isChecked && computerRandom == 2) ||
                            (btnStone.isChecked && computerRandom == 0) ||
                            (btnPaper.isChecked && computerRandom == 1) -> {
                        tvWinner.text = "勝利者\n$playerName"
                        tvText.text = "恭喜您獲勝了！！！"
                    }
                    // 電腦贏的條件:
                    // (玩家剪刀 & 電腦石頭: 1) OR (玩家石頭 & 電腦布: 2) OR (玩家布 & 電腦剪刀: 0)
                    (btnScissor.isChecked && computerRandom == 1) ||
                            (btnStone.isChecked && computerRandom == 2) ||
                            (btnPaper.isChecked && computerRandom == 0) -> {
                        tvWinner.text = "勝利者\n電腦"
                        tvText.text = "可惜，電腦獲勝了！"
                    }
                    // 平手
                    else -> {
                        tvWinner.text = "勝利者\n平手"
                        tvText.text = "平局，請再試一次！"
                    }
                }
            }
        }
    }
}