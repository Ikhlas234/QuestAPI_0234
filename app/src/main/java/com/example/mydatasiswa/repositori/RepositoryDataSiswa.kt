package com.example.mydatasiswa.repositori

import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.mydatasiswa.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>
    suspend fun getStatusSiswa(id: Int): DataSiswa
    suspend fun editStatusSiswa(id: Int, dataSiswa: DataSiswa): Response<Void>
    suspend fun deleteStatusSiswa(id: Int): Response<Void>

    suspend fun getSatuSiswa(id: Int): DataSiswa = getStatusSiswa(id)
    suspend fun hapusSatuSiswa(id: Int): Response<Void> = deleteStatusSiswa(id)
    suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> = editStatusSiswa(id, dataSiswa)
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {
    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getStatusSiswa(id: Int): DataSiswa =
        serviceApiSiswa.getStatusSiswa(id)

    override suspend fun editStatusSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.editStatusSiswa(id, dataSiswa)

    override suspend fun deleteStatusSiswa(id: Int): Response<Void> =
        serviceApiSiswa.hapusStatusSiswa(id)
}
