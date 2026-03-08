package com.example.myhealthrecord

import java.util.Date

data class HealthRecord(
    val id: String = java.util.UUID.randomUUID().toString(),
    val category: String, // VITAL, LAB, VISIT
    val type: String,     // Specific type (e.g., Blood Pressure)
    val title: String,
    val date: Date,
    val doctor: String? = null,
    val notes: String? = null,
    val value: String? = null,
    val unit: String? = null,
    val patientName: String? = null,
    val patientAge: String? = null,
    val patientGender: String? = null
)

enum class RecordType {
    VITAL, LAB, VISIT
}
