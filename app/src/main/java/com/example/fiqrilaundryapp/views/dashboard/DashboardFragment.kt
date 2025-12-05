import android.animation.ObjectAnimator
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.fiqrilaundryapp.R
import com.example.fiqrilaundryapp.data.local.PrefsManager
import com.google.android.material.card.MaterialCardView
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView
import android.widget.DatePicker
import android.widget.TimePicker

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views with correct IDs
        val edtNama = view.findViewById<TextInputEditText>(R.id.edtNamaPelanggan)
        val edtBerat = view.findViewById<TextInputEditText>(R.id.edtBerat)
        val rgLayanan = view.findViewById<RadioGroup>(R.id.rgLayanan)

        // Initialize MaterialSwitch views
        val switchAntarJemput = view.findViewById<SwitchMaterial>(R.id.toggleAntarJemput)
        val switchParfum = view.findViewById<SwitchMaterial>(R.id.switchParfum)

        val cbLipat = view.findViewById<MaterialCheckBox>(R.id.cbLipatRapi)
        val datePicker = view.findViewById<DatePicker>(R.id.datePicker)
        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)
        val btnSimpan = view.findViewById<MaterialButton>(R.id.btnSimpan)
        val txtHasil = view.findViewById<MaterialTextView>(R.id.txtHasil)
        val cardHasil = view.findViewById<MaterialCardView>(R.id.cardHasil)

        // Set 24 hour format for TimePicker
        timePicker.setIs24HourView(true)

        // Load last order data
        val prefs = PrefsManager(requireContext())
        val lastOrder = prefs.getLastOrder()
        if (!lastOrder.isNullOrEmpty()) {
            txtHasil.text = lastOrder
            animateCard(cardHasil)
        }

        // Animate cards on load
        animateCardsOnLoad(view)

        // On Save button click
        btnSimpan.setOnClickListener {
            val nama = edtNama?.text.toString().trim()
            val berat = edtBerat?.text.toString().trim()

            // Validate input
            if (nama.isEmpty()) {
                edtNama?.error = "Nama harus diisi"
                edtNama?.requestFocus()
                return@setOnClickListener
            }

            if (berat.isEmpty()) {
                edtBerat?.error = "Berat harus diisi"
                edtBerat?.requestFocus()
                return@setOnClickListener
            }

            // Get the selected service (layanan) from RadioGroup
            val selectedLayananId = rgLayanan.checkedRadioButtonId
            if (selectedLayananId == -1) {
                Toast.makeText(requireContext(), "⚠️ Pilih jenis layanan terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val rbSelected = view.findViewById<RadioButton>(selectedLayananId)
            val layanan = rbSelected.text.toString()

            // Get values from switches and checkbox
            val antarJemput = if (switchAntarJemput.isChecked) "Ya" else "Tidak"
            val parfum = if (switchParfum.isChecked) "Premium" else "Standar"
            val lipat = if (cbLipat.isChecked) "Ya" else "Tidak"

            // Get date and time
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year

            val hour = timePicker.hour
            val minute = timePicker.minute

            val tglSelesai = String.format("%02d/%02d/%d", day, month, year)
            val jamSelesai = String.format("%02d:%02d", hour, minute)

            // Format and display the result
            val hasil = """
                👤 Nama: $nama
                ⚖️ Berat: $berat kg
                🧺 Layanan: $layanan
                🚗 Antar Jemput: $antarJemput
                🌸 Parfum: $parfum
                👔 Lipat Rapi: $lipat
                📅 Tanggal Selesai: $tglSelesai
                ⏰ Jam Selesai: $jamSelesai
                
                ✅ Status: Pesanan Tersimpan
            """.trimIndent()

            txtHasil.text = hasil
            prefs.saveLastOrder(hasil)

            // Animate result card
            animateCard(cardHasil)

            // Scroll to result
            view.parent?.let { parent ->
                if (parent is ScrollView) {
                    parent.post {
                        parent.smoothScrollTo(0, cardHasil.bottom)
                    }
                }
            }

            Toast.makeText(requireContext(), "✅ Pesanan berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun animateCardsOnLoad(view: View) {
        val cards = listOf<View>(
            view.findViewById(R.id.imgBanner)
        )

        cards.filterNotNull().forEachIndexed { index, card ->
            card.alpha = 0f
            card.translationY = 50f
            card.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay((index * 100).toLong())
                .setInterpolator(DecelerateInterpolator())
                .start()
        }
    }

    private fun animateCard(card: View) {
        // Scale animation
        ObjectAnimator.ofFloat(card, "scaleX", 0.95f, 1.05f, 1f).apply {
            duration = 400
            interpolator = DecelerateInterpolator()
            start()
        }

        ObjectAnimator.ofFloat(card, "scaleY", 0.95f, 1.05f, 1f).apply {
            duration = 400
            interpolator = DecelerateInterpolator()
            start()
        }
    }
}

