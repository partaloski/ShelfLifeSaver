package com.partaloski.shelflifesaver.utils.helpers

import android.widget.DatePicker
import java.time.LocalDate

class DateHelper {
    companion object {
        fun convertToString(data: List<Int>): String {
            val month = data[1]
            val day = data[2]
            val year = data[0]

            return "${year}-${if (month < 10) "0$month" else month}-${if (day < 10) "0$day" else day}"
        }

        fun convertToString(date: DatePicker): String {
            val month = (date.month + 1).toString()
            val day = date.dayOfMonth.toString()

            return "${date.year}-${if (month.length == 1) "0$month" else month}-${if (day.length == 1) "0$day" else day}"
        }

        fun convertToLocalDate(data: List<Int>): LocalDate{
            return LocalDate.parse(convertToString(data))
        }
    }
}