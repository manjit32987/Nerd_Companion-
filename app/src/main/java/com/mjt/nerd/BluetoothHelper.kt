import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import androidx.annotation.RequiresPermission
import java.io.OutputStream
import java.util.*

class BluetoothHelper(macAddress: String) {
    private val adapter = BluetoothAdapter.getDefaultAdapter()
    private val device: BluetoothDevice = adapter.getRemoteDevice(macAddress)
    private val uuid: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB") // SPP
    private lateinit var socket: BluetoothSocket
    private lateinit var outputStream: OutputStream

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    fun connect() {
        socket = device.createRfcommSocketToServiceRecord(uuid)
        socket.connect()
        outputStream = socket.outputStream
    }

    fun send(data: String) {
        if (::outputStream.isInitialized) {
            outputStream.write(data.toByteArray())
        }
    }

    fun disconnect() {
        if (::socket.isInitialized) socket.close()
    }
}
