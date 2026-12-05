package vn.edu.ute.kt03_dieuchuyenluot_24150531223122316

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import vn.edu.ute.kt03_dieuchuyenluot_24150531223122316.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val dsThe = mutableListOf<TheLuot>()
    private lateinit var adapter: TheLuotAdapter
    private var demMaThe = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter = TheLuotAdapter(dsThe) { maThe ->
            val theHienTai = dsThe.find { it.maThe_2316 == maThe } ?: return@TheLuotAdapter
            maDangChon = theHienTai.maThe_2316
        }
    }
}