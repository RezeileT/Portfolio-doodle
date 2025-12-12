import io.nacular.doodle.application.application
import org.kodein.di.instance

fun main() {
    application {
        AnimatingFormApp(
            display        = instance(),
            fonts          = instance(),
            animator       = instance(),
            textMetrics    = instance(),
            pathMetrics    = instance(),
            theme          = instance(),
            themeManager   = instance(),
            textFieldStyler= instance(),
        )
    }
}
