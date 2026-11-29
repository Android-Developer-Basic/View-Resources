package otus.gpb.homework.viewandresources

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.contacts_button).setOnClickListener {
            startActivity(Intent(this, ContactsActivity::class.java))
        }

        findViewById<Button>(R.id.cart_button).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<Button>(R.id.signin_button).setOnClickListener {
            val actions = findViewById<View>(R.id.main_actions)
            val dialog = MaterialAlertDialogBuilder(this)
                .setView(R.layout.dialog_signin)
                .setOnDismissListener { actions.visibility = View.VISIBLE }
                .show()
            actions.visibility = View.INVISIBLE
            dialog.findViewById<Button>(R.id.cancel_login_button)?.setOnClickListener { dialog.dismiss() }
        }
    }
}
