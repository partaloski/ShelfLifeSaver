package com.partaloski.shelflifesaver.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel

class HomeFragmentViewModel(application: Application): AndroidViewModel(application) {
    private var app: Application

    init{
        app = application
    }
}