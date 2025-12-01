class BluetoothService {
    private var socket: BluetoothSocket? = null
    private var outputStream: OutputStream? = null

    fun connect(mac: String): Boolean {
        val adapter = BluetoothAdapter.getDefaultAdapter()
        val device = adapter.getRemoteDevice(mac)
        socket = device.createRfcommSocketToServiceRecord(UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"))
        return try {
            socket?.connect()
            outputStream = socket?.outputStream
            true
        } catch (e: IOException) {
            false
        }
    }

    fun send(data: String) {
        outputStream?.write("$data\n".toByteArray())
    }

    fun disconnect() {
        try {
            socket?.close()
        } catch (e: IOException) {}
    }
}