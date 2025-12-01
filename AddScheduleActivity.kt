class AddScheduleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_schedule)

        val timePicker = findViewById<TimePicker>(R.id.timePicker)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val switchAction = findViewById<Switch>(R.id.switchAction)

        btnSave.setOnClickListener {
            val hour = timePicker.hour
            val minute = timePicker.minute
            val action = if (switchAction.isChecked) "ON" else "OFF"
            val time = String.format("%02d%02d", hour, minute)

            (applicationContext as? MainActivity)?.addSchedule(time, action)
            finish()
        }
    }
}