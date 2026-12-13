private fun borrarUno(idAviso: String) {
    db.child("pagos_esperando").child(idAviso).removeValue()
        .addOnSuccessListener {
            avisosYape = avisosYape.filter { it.id != idAviso }
            guardarAvisosGuardados()
            Toast.makeText(this, "✅ Borrado", Toast.LENGTH_SHORT).show()
        }
}

private fun limpiarTodo() {
    val campo = EditText(this).apply {
        inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD
        filters = arrayOf(android.text.InputFilter.LengthFilter(6))
        setPadding(48, 16, 48, 16)
    }

    AlertDialog.Builder(this)
        .setTitle("⚠️ BORRAR TODO")
        .setMessage("Escribe la clave de 6 dígitos:")
        .setView(campo)
        .setPositiveButton("CONFIRMAR") { _, _ ->
            val entrada = campo.text.toString()
            if (entrada == CLAVE_LIMPIAR_TODO) {
                db.child("pagos_esperando").removeValue()
                    .addOnSuccessListener {
                        avisosYape = emptyList()
                        guardarAvisosGuardados()
                    }
                Toast.makeText(this, "✅ Todo limpiado correctamente", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "❌ Clave incorrecta", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("CANCELAR", null)
        .show()
}
