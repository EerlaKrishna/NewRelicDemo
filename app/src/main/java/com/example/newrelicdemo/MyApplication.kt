package com.example.newrelicdemo


import android.app.Application
import com.newrelic.agent.android.NewRelic

class MyApplication: Application() {
        override fun onCreate() {
            super.onCreate()

            NewRelic.withApplicationToken(

              // "AA31b8e339de282139eb46d32af25418fdf6b3a75c-NRMA"

                       "AA14a8d3fdfce8f753e41a4d09ce9ffc4ce9a9f528-NRMA"

            ).start(this.applicationContext)
        }
    }
