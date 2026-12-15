package com.example.m55booster

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.app.ActivityManager
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(8,13,24)
    private val cyan = Color.rgb(0,229,255)
    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28,32,28,24); setBackgroundColor(bg)
        }
        fun text(s:String, size:Float, color:Int, bold:Boolean=false) = TextView(this).apply {
            text=s; textSize=size; setTextColor(color); gravity=Gravity.CENTER
            if(bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(8,10,8,10)
        }
        root.addView(text("M55 BOOSTER",28,cyan,true))
        root.addView(text("Painel seguro de desempenho",14,Color.LTGRAY))
        info=text("Verificando recursos…",16,Color.WHITE)
        root.addView(info)
        val refresh=Button(this).apply { text="ATUALIZAR MONITORAMENTO"; setOnClickListener { refreshStats() } }
        root.addView(refresh, LinearLayout.LayoutParams(-1,-2))
        root.addView(text("ATALHOS DO SISTEMA",16,cyan,true))
        root.addView(Button(this).apply {
            text="Abrir configurações de bateria"
            setOnClickListener { safeOpen(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)) }
        }, LinearLayout.LayoutParams(-1,-2))
        root.addView(Button(this).apply {
            text="Abrir informações dos aplicativos"
            setOnClickListener { safeOpen(Intent(Settings.ACTION_APPLICATION_SETTINGS)) }
        }, LinearLayout.LayoutParams(-1,-2))
        root.addView(Button(this).apply {
            text="Abrir opções de desenvolvedor"
            setOnClickListener { safeOpen(Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)) }
        }, LinearLayout.LayoutParams(-1,-2))
        root.addView(text("Não promete RAM extra nem encerra processos à força. Use os controles oficiais para evitar instabilidade e aquecimento.",13,Color.GRAY))
        setContentView(root)
        refreshStats()
    }

    private fun refreshStats() {
        val am=getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val mi=ActivityManager.MemoryInfo(); am.getMemoryInfo(mi)
        val total=mi.totalMem/1024/1024
        val avail=mi.availMem/1024/1024
        val used=total-avail
        info.text="RAM estimada\n$used MB usados de $total MB\n$avail MB disponíveis\n\nMonitoramento informativo — não altera limites do Android."
    }
    private fun safeOpen(i:Intent) { try { startActivity(i) } catch (_:Exception) {
        Toast.makeText(this,"Essa tela não está disponível nesta versão.",Toast.LENGTH_SHORT).show()
    } }
}
