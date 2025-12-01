class MainActivity : AppCompatActivity() {
    private lateinit var bluetooth: BluetoothService
    private val schedules = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bluetooth = BluetoothService()
        val mac = "00:00:00:00:00:00" // Cambia por la MAC de tu HC-06

        findViewById<Button>(R.id.btnConnect).setOnClickListener {
            if (bluetooth.connect(mac)) {
                Toast.makeText(this, "Conectado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Error de conexión", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddScheduleActivity::class.java))
        }
    }

    fun addSchedule(time: String, action: String) {
        val full = "$time,$action"
        schedules.add(full)
        bluetooth.send(full)
    }
}