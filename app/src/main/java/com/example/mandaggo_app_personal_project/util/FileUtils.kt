// FileUtils.kt
package com.example.mandaggo_app_personal_project.util

import android.net.Uri
import android.content.Context
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File

object FileUtils {
    fun uriToMultipart(context: Context, uri: Uri, partName: String = "file"): MultipartBody.Part {
        val path = File(uri.path ?: "")
        val requestFile = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), path)
        return MultipartBody.Part.createFormData(partName, path.name, requestFile)
    }

    fun stringToRequestBody(value: String): RequestBody {
        return RequestBody.create("text/plain".toMediaTypeOrNull(), value)
    }
}
