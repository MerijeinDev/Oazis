package tm.oazis.app

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import tm.oazis.app.di.appModule

class OazisApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@OazisApp)
            modules(appModule)
        }
    }
}
