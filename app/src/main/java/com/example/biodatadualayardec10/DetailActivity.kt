package com.example.biodatadualayardec10

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.biodatadualayardec10.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    private var nama = ""
    private var nim = ""
    private var prodi = ""

    // Daftarkan launcher sebagai property (jangan di dalam klik tombol)
    private val editBiodata = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data ?: return@registerForActivityResult
            nama = data.getStringExtra(EditActivity.RESULT_NAMA).orEmpty()
            prodi = data.getStringExtra(EditActivity.RESULT_PRODI).orEmpty()
            tampilkanData()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Baca data. Kalau layar diputar (rotasi), pakai data terakhir yang tersimpan
        nama = savedInstanceState?.getString(STATE_NAMA)
            ?: intent.getStringExtra(EXTRA_NAMA).orEmpty()
        nim = intent.getStringExtra(EXTRA_NIM).orEmpty()
        prodi = savedInstanceState?.getString(STATE_PRODI)
            ?: intent.getStringExtra(EXTRA_PRODI).orEmpty()

        // Validasi: kalau data penting kosong, tutup layar ini
        if (nama.isBlank() || nim.isBlank()) {
            Toast.makeText(this, "Biodata tidak valid", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        tampilkanData()

        // Buka EditActivity sambil membawa data saat ini
        binding.btnEdit.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java).apply {
                putExtra(EditActivity.EXTRA_NAMA, nama)
                putExtra(EditActivity.EXTRA_PRODI, prodi)
            }
            editBiodata.launch(intent)
        }

        // Implicit Intent: bagikan teks ke aplikasi lain
        binding.btnBagikan.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "$nama · $nim · $prodi")
            }
            try {
                startActivity(Intent.createChooser(shareIntent, "Bagikan biodata"))
            } catch (error: ActivityNotFoundException) {
                Toast.makeText(this, "Tidak ada aplikasi untuk berbagi", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun tampilkanData() {
        binding.tvNama.text = nama
        binding.tvNim.text = nim
        binding.tvProdi.text = prodi.ifBlank { "Belum diisi" }
    }

    // Simpan data terbaru supaya tidak hilang saat layar diputar
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_NAMA, nama)
        outState.putString(STATE_PRODI, prodi)
    }

    // Contract key: nama kunci disimpan di satu tempat supaya tidak typo
    companion object {
        const val EXTRA_NAMA = "extra_nama"
        const val EXTRA_NIM = "extra_nim"
        const val EXTRA_PRODI = "extra_prodi"
        private const val STATE_NAMA = "state_nama"
        private const val STATE_PRODI = "state_prodi"
    }
}