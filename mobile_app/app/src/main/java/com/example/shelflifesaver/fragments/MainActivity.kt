package com.example.shelflifesaver.fragments

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import com.example.shelflifesaver.R
import com.example.shelflifesaver.context.AuthorizationContext
import com.example.shelflifesaver.databinding.ActivityMainBinding
import com.example.shelflifesaver.receiver.NotifiactionBroadcastReceiver
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var starterIntent: Intent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        starterIntent = intent;

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        invalidateOptionsMenu()

        val alarmManager = applicationContext.getSystemService(AlarmManager::class.java)

        val tomorrowDateMorning = LocalDate.now().atStartOfDay();

        tomorrowDateMorning.plusDays(1);
        tomorrowDateMorning.plusHours(9);

        val intent = Intent(applicationContext, NotifiactionBroadcastReceiver::class.java)

        alarmManager?.setExactAndAllowWhileIdle(
            AlarmManager.RTC,
            tomorrowDateMorning.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
            PendingIntent.getBroadcast(
                applicationContext,
                UUID.randomUUID().hashCode(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )

        )

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)
    }


    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)

        menu.getItem(0).isEnabled = AuthorizationContext.getIsLoggedIn()

        return true
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                if (AuthorizationContext.getIsLoggedIn()) {
                    AuthorizationContext.logOut()
                    finish()
                    startActivity(starterIntent)
                    invalidateOptionsMenu()
                }
                return true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}