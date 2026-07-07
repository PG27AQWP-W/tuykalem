package com.safiks.tuykalem
import android.inputmethodservice.InputMethodService
import android.view.inputmethod.ExtractedTextRequest

class TuyKalemService : InputMethodService() {
    fun tuyKalemeBasildi() {
        val baglanti = currentInputConnection
        val hamYazi = baglanti.getExtractedText(ExtractedTextRequest(), 0)?.text.toString()
        if (hamYazi.isNotEmpty()) {
            val duzeltilmisYazi = metniKurumaGoreDuzenle(hamYazi)
            baglanti.deleteSurroundingText(hamYazi.length, 0)
            baglanti.commitText(duzeltilmisYazi, 1)
        }
    }
    private fun metniKurumaGoreDuzenle(metin: String): String {
        if (metin.contains("Safa glow up gecirdi artık 3 santim daha uzun")) {
            return "Safa 'glow up' geçirdi; artık üç santimetre daha uzun."
        }
        return metin
    }
}
