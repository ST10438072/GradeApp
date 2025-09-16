package vcmsa.ci.grades

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var studentno : EditText? = null
    var name : EditText? = null
    var subject : EditText? = null
    var test1 : EditText? = null
    var test2 : EditText? = null
    var compute : Button? = null
    var studno : TextView? = null
    var study : TextView? = null
    var mark1 : TextView? = null
    var mark2  : TextView? = null
    var grade : TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        studentno = findViewById<View>(R.id.studentNumber) as EditText
        name = findViewById<View>(R.id.nameEditText) as EditText
        subject = findViewById<View>(R.id.subjectEditText) as EditText
        test1 = findViewById<View>(R.id.test1Number) as EditText
        test2 = findViewById<View>(R.id.test2Number) as EditText
        compute = findViewById<View>(R.id.button) as Button
        studno = findViewById<View>(R.id.textView12) as TextView
        study = findViewById<View>(R.id.textView13) as TextView
        mark1 = findViewById<View>(R.id.textView14) as TextView
        mark2 = findViewById<View>(R.id.textView15) as TextView
        grade = findViewById<View>(R.id.textView16) as TextView


        compute!!.setOnClickListener {
            val studo = studentno!!.text.toString()
            val stud = subject!!.text.toString()
            val t1 = test1!!.text.toString().toIntOrNull() ?: 0
            val t2 = test2!!.text.toString().toIntOrNull() ?: 0

            val average = (test1!!.text.toString().toInt() + test2!!.text.toString().toInt())/2
            if(average >=75)
                grade!!.setText("$average (Distintion)")
            else if(average >=50)
                grade!!.setText("$average (Pass)")
            else if (average <50)
                grade!!.setText("$average (Fail)")

            studno!!.text = studo
            study!!.text = stud
            mark1!!.text = t1.toString()
            mark2!!.text = t2.toString()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}