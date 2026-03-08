package com.example.myhealthrecord

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HealthViewModel : ViewModel() {
    private val _records = MutableLiveData<List<HealthRecord>>(emptyList())
    val records: LiveData<List<HealthRecord>> = _records

    fun addRecord(record: HealthRecord) {
        val currentList = _records.value ?: emptyList()
        _records.value = currentList + record
    }

    fun deleteRecord(id: String) {
        val currentList = _records.value ?: emptyList()
        _records.value = currentList.filter { it.id != id }
    }
}
