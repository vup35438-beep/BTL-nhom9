package com.example.btl.ui.theme

// ─── Schedule ────────────────────────────────────────────────────────────────

data class ClassSession(
    val id: String,
    val subject: String,
    val teacher: String,
    val room: String,
    val startTime: String,   // "07:30"
    val endTime: String,     // "09:10"
    val dayOfWeek: DayOfWeek,
    val colorIndex: Int = 0  // index into SubjectColors
)

enum class DayOfWeek(val displayVi: String, val short: String) {
    MONDAY("Thứ 2", "T2"),
    TUESDAY("Thứ 3", "T3"),
    WEDNESDAY("Thứ 4", "T4"),
    THURSDAY("Thứ 5", "T5"),
    FRIDAY("Thứ 6", "T6"),
    SATURDAY("Thứ 7", "T7"),
    SUNDAY("Chủ nhật", "CN")
}

// ─── Exam ─────────────────────────────────────────────────────────────────────

data class ExamReminder(
    val id: String,
    val subject: String,
    val examType: ExamType,
    val date: String,        // "dd/MM/yyyy"
    val time: String,        // "07:30"
    val room: String,
    val notes: String = "",
    val daysUntil: Int,      // computed
    val colorIndex: Int = 0
)

enum class ExamType(val label: String) {
    MIDTERM("Giữa kỳ"),
    FINAL("Cuối kỳ"),
    QUIZ("Kiểm tra"),
    LAB("Thực hành")
}

// ─── Sample Data ──────────────────────────────────────────────────────────────

object SampleData {

    val classSessions = listOf(
        ClassSession("1", "Giải tích 2", "TS. Nguyễn Văn A", "A1-301", "07:30", "09:10", DayOfWeek.MONDAY, 0),
        ClassSession("2", "Vật lý đại cương", "ThS. Trần Thị B", "B2-202", "09:20", "11:00", DayOfWeek.MONDAY, 1),
        ClassSession("3", "Lập trình Android", "TS. Lê Văn C", "Lab 401", "13:00", "15:30", DayOfWeek.MONDAY, 2),
        ClassSession("4", "Cấu trúc dữ liệu", "ThS. Phạm Thị D", "A3-105", "07:30", "09:10", DayOfWeek.TUESDAY, 3),
        ClassSession("5", "Mạng máy tính", "TS. Hoàng Văn E", "A2-204", "09:20", "11:00", DayOfWeek.TUESDAY, 4),
        ClassSession("6", "Giải tích 2", "TS. Nguyễn Văn A", "A1-301", "13:00", "14:40", DayOfWeek.WEDNESDAY, 0),
        ClassSession("7", "Triết học Mác-Lênin", "ThS. Ngô Thị F", "B1-101", "07:30", "09:10", DayOfWeek.WEDNESDAY, 5),
        ClassSession("8", "Lập trình Android", "TS. Lê Văn C", "Lab 401", "09:20", "11:50", DayOfWeek.THURSDAY, 2),
        ClassSession("9", "Cơ sở dữ liệu", "TS. Vũ Văn G", "A3-205", "13:00", "14:40", DayOfWeek.THURSDAY, 6),
        ClassSession("10", "Vật lý đại cương", "ThS. Trần Thị B", "Lab 201", "07:30", "10:00", DayOfWeek.FRIDAY, 1),
        ClassSession("11", "Mạng máy tính", "TS. Hoàng Văn E", "A2-204", "13:00", "14:40", DayOfWeek.FRIDAY, 4),
        ClassSession("12", "Tiếng Anh chuyên ngành", "ThS. Mai Thị H", "B3-302", "07:30", "09:10", DayOfWeek.SATURDAY, 7),
    )

    val examReminders = listOf(
        ExamReminder("e1", "Giải tích 2",         ExamType.MIDTERM, "28/05/2025", "07:30", "A1-301", "Chương 1–4, tập trung tích phân bội", daysUntil = 3, colorIndex = 0),
        ExamReminder("e2", "Vật lý đại cương",    ExamType.LAB,     "30/05/2025", "13:00", "Lab 201", "Mang đồ bảo hộ", daysUntil = 5, colorIndex = 1),
        ExamReminder("e3", "Cấu trúc dữ liệu",   ExamType.QUIZ,    "02/06/2025", "09:20", "A3-105", "Trees & Graphs", daysUntil = 8, colorIndex = 3),
        ExamReminder("e4", "Lập trình Android",   ExamType.MIDTERM, "10/06/2025", "07:30", "Lab 401", "Jetpack Compose, ViewModel", daysUntil = 16, colorIndex = 2),
        ExamReminder("e5", "Mạng máy tính",       ExamType.FINAL,   "20/06/2025", "07:30", "A2-204", "Toàn bộ chương trình", daysUntil = 26, colorIndex = 4),
        ExamReminder("e6", "Cơ sở dữ liệu",      ExamType.FINAL,   "25/06/2025", "09:20", "A3-205", "SQL nâng cao, Transaction", daysUntil = 31, colorIndex = 6),
        ExamReminder("e7", "Triết học Mác-Lênin", ExamType.FINAL,   "28/06/2025", "13:00", "B1-101", "", daysUntil = 34, colorIndex = 5),
        ExamReminder("e8", "Tiếng Anh chuyên ngành", ExamType.FINAL,"05/07/2025", "07:30", "B3-302", "Listening + Reading", daysUntil = 41, colorIndex = 7),
    )

    val todaySessions = classSessions.filter { it.dayOfWeek == DayOfWeek.MONDAY }

    val upcomingExams = examReminders.sortedBy { it.daysUntil }.take(3)
}