package com.example.muscletracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MuscleLogController {

    private final MuscleLogRepository repository;

    // リポジトリ（DB操作係）を注入します
    public MuscleLogController(MuscleLogRepository repository) {
        this.repository = repository;
    }

    // トップページを表示する処理
    @GetMapping("/")
    public String index(Model model) {
        // データベースから全データを取得
        List<MuscleLog> logs = repository.findAll();
        model.addAttribute("logs", logs);
        
        // 新規登録用の空のデータを作成
        model.addAttribute("newLog", new MuscleLog());
        
        return "index"; // index.htmlを表示せよ、という命令
        
    }

    // フォームからデータが送られてきた時の処理
    @PostMapping("/add")
    public String addLog(@ModelAttribute MuscleLog muscleLog) {
        // データを保存
        repository.save(muscleLog);
        // トップページにリダイレクト（再読み込み）
        return "redirect:/";
    }
}