package com.common.chess.utils

import android.app.TimePickerDialog
import android.content.Context
import android.widget.TimePicker
import com.common.chess.R
import java.util.Calendar

class CustomTimePickerDialog(
    context: Context,
    private val listener: OnTimeSetListener,
    hourOfDay: Int,
    minute: Int,
    is24HourView: Boolean,
    private val isCurrentDate: Boolean
) : TimePickerDialog(
    context, R.style.CustomTimePickerDialog,
    listener, hourOfDay, minute, is24HourView
) {

    override fun onTimeChanged(view: TimePicker?, hourOfDay: Int, minute: Int) {
        if (isCurrentDate && isBeforeCurrentTime(hourOfDay, minute)) {
            updateTime(currentHour(), currentMinute())
        } else {
            super.onTimeChanged(view, hourOfDay, minute)
        }
    }

    private fun isBeforeCurrentTime(hourOfDay: Int, minute: Int): Boolean {
        val currentHour = currentHour()
        val currentMinute = currentMinute()
        return hourOfDay < currentHour || (hourOfDay == currentHour && minute < currentMinute)
    }

    private fun currentHour(): Int {
        return Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    }

    private fun currentMinute(): Int {
        return Calendar.getInstance().get(Calendar.MINUTE)
    }
}
