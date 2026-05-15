package `in`.shale.nammapride

import android.app.Application
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import dagger.hilt.android.HiltAndroidApp
import `in`.shale.nammapride.core.data.SyncWorker

@HiltAndroidApp
class ShaleApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        FirebaseApp.initializeApp(this)

        // FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
        //     PlayIntegrityAppCheckProviderFactory.getInstance()
        // )

        SyncWorker.schedule(context = this)
    }
}