package com.common.chess.modules.vehicleSetup.utils

import android.os.Bundle
import androidx.fragment.app.DialogFragment

abstract class BaseDialogFragment : DialogFragment {

    // Solution 1: Ensure all subclasses have a public no-arg constructor
    constructor() : super()

    // Common dialog setup can go here
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Common initialization code for all dialogs
    }

    // Add other common dialog methods as needed...
}