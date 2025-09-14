package com.example.miappsistemax.ui.gallery

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.fragment.app.Fragment
import com.example.miappsistemax.R

class GalleryFragment : Fragment(R.layout.fragment_gallery) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnLoad = view.findViewById<Button>(R.id.btnLoadProfile)
        val btnEnviarReporte: Button = view.findViewById(R.id.btnEnviarReporte)

        // Botón: cargar perfil → muestra Toast
        btnLoad.setOnClickListener {
            Toast.makeText(requireContext(), "Perfil cargado correctamente", Toast.LENGTH_SHORT).show()
        }

        // Botón: enviar reporte → dispara notificación
        btnEnviarReporte.setOnClickListener {
            sendReportNotification(requireContext())
        }
    }

    private fun sendReportNotification(context: Context) {
        val channelId = "report_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Report Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Canal para alertas de reportes internos"
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        // ⚡ Verificar permiso en Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 101)
                return
            }
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_menu_gallery) // pon un ícono válido
            .setContentTitle("Reporte enviado")
            .setContentText("Tu reporte fue enviado correctamente ✅")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        // ✅ Ahora sí funciona sin error
        NotificationManagerCompat.from(context).notify(1001, notification)
    }

}
