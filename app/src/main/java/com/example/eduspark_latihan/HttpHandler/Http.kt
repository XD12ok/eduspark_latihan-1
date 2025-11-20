package com.example.eduspark_latihan.HttpHandler

import android.hardware.usb.UsbEndpoint
import android.util.Log
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object Http {
    private const val BaseURL = "http://10.0.2.2:5000/api"

    fun postRequest(endpoint: String, jsonObject: JSONObject): String {
        val url = URL("$BaseURL/$endpoint")
        val connection =url.openConnection() as HttpURLConnection
        return try {
            connection.requestMethod="POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true

            val outputStream = connection.outputStream
            outputStream.write(jsonObject.toString().toByteArray())
            outputStream.flush()
            outputStream.close()

            val meki = if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream
            } else {
                connection.errorStream?:connection.inputStream
            }

            meki.bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            e.printStackTrace()
            "eror: ${e.message}"
        }
    }

    fun getRequest(endpoint: String): String{
        val url = URL("$BaseURL/$endpoint")
        val connection = url.openConnection() as HttpURLConnection
        return try {
            connection.requestMethod="GET"
            connection.setRequestProperty("Content-Type", "application/json")
            val meki = if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream
            } else {
                connection.errorStream?:connection.inputStream
            }

            meki.bufferedReader().use { it.readText() }
            val result = meki.bufferedReader().use { it.readText() }
            Log.e("DEBUG_HTTP", "Response from $url: $result")
            return result
        } catch (e: Exception) {
            e.printStackTrace()
            "eror: ${e.message}"
        }

    }
}