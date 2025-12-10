package com.example.myapplication.ui.wrongnote

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.auth.AuthManager
import com.example.myapplication.data.model.Problem
import com.example.myapplication.data.remote.RetrofitClient
import com.example.myapplication.databinding.ActivityMyNoteBinding // 자동 생성됨
import kotlinx.coroutines.launch

class MyNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyNoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupFilter()
        binding.rvMyNoteList.layoutManager = LinearLayoutManager(this)
        loadData("전체")
    }

    private fun setupToolbar() {
        binding.toolbarMyNote.setNavigationOnClickListener { finish() }
    }

    private fun setupFilter() {
        val courses = listOf("전체", "정보처리기능사", "컴활 1급 필기", "파이썬")
        val adapter = ArrayAdapter(this, R.layout.item_filter_dropdown, courses)
        binding.spinnerCourse.setAdapter(adapter)
        binding.spinnerCourse.setText(courses[0], false)

        binding.spinnerCourse.setOnItemClickListener { parent, _, position, _ ->
            val selectedCourse = parent.getItemAtPosition(position).toString()
            loadData(selectedCourse)
        }
    }

    fun loadData(courseName: String) {
        val userId = AuthManager.getUserId(this) ?: return

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.problemApiService.getScrappedProblems(userId, courseName)

                if (response.isSuccessful) {
                    // 🔥 [핵심 수정] toMutableList()를 사용하여 MutableList로 변환
                    val problems = response.body()?.toMutableList() ?: mutableListOf()

                    // 어댑터 생성 (삭제 콜백 연결)
                    val adapter = MyNoteAdapter(problems) { problem, position ->
                        showDeleteDialog(problem, position, problems)
                    }
                    binding.rvMyNoteList.adapter = adapter
                } else {
                    Toast.makeText(this@MyNoteActivity, "불러오기 실패", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("MyNote", "로드 오류", e)
            }
        }
    }

    private fun showDeleteDialog(problem: Problem, position: Int, list: MutableList<Problem>) {
        AlertDialog.Builder(this)
            .setTitle("스크랩 삭제")
            .setMessage("이 문제를 노트에서 삭제하시겠습니까?")
            .setPositiveButton("삭제") { _, _ ->
                deleteScrap(problem, position)
            }
            .setNegativeButton("취소", null)
            .show()
    }
    private fun deleteScrap(problem: Problem, position: Int) {
        val userId = AuthManager.getUserId(this) ?: return

        lifecycleScope.launch {
            try {
                // 🔥 서버에 스크랩 해제 요청 (기존 scrapProblem API가 토글 방식이라면 이걸로 OK)
                val response = RetrofitClient.problemApiService.scrapProblem(userId, problem.problemId)

                if (response.isSuccessful) {
                    // 성공하면 어댑터에서 제거
                    (binding.rvMyNoteList.adapter as? MyNoteAdapter)?.removeItem(position)
                    Toast.makeText(this@MyNoteActivity, "삭제되었습니다.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MyNoteActivity, "삭제 실패", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("MyNote", "삭제 오류", e)
                Toast.makeText(this@MyNoteActivity, "네트워크 오류", Toast.LENGTH_SHORT).show()
            }
        }
    }
}