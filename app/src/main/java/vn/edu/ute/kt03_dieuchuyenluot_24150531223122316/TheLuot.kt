package vn.edu.ute.kt03_dieuchuyenluot_24150531223122316

data class TheLuot(
    val maThe_2316: String,
    val hoTen_2316: String,
    val soLuot_2316: Int,
    val tenVietTat_2316: String,
    val nhomLuot_2316: String
)
fun String.chuanHoaTen_2316(): String {
    return this.trim()
}

fun String.vietTatTen_2316(): String {
    val words = this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
    if (words.isEmpty()) return ""
    return words.joinToString("") { it.first().uppercase() }
}

object QuyTacThe_2316 {
    fun taoMaThe_2316(soThuTu: Int): String {
        return "T$soThuTu"
    }

    fun phanLoai_2316(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Ít lượt"
            in 4..6 -> "Vừa lượt"
            in 7..9 -> "Nhiều lượt"
            else -> "Không hợp lệ"
        }
    }
}
