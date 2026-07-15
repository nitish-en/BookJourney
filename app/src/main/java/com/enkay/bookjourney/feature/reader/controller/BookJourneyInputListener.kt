package com.enkay.bookjourney.feature.reader.controller

import android.graphics.PointF
import org.readium.r2.navigator.input.InputListener
import org.readium.r2.navigator.input.TapEvent
import org.readium.r2.navigator.input.DragEvent
import org.readium.r2.navigator.input.KeyEvent
import org.readium.r2.shared.ExperimentalReadiumApi

@OptIn(ExperimentalReadiumApi::class)
class BookJourneyInputListener(

    private val onPrevious: () -> Unit,

    private val onCenter: () -> Unit,

    private val onNext: () -> Unit

) : InputListener {

    private var screenWidth = 0f

    fun setScreenWidth(width: Float) {
        screenWidth = width
    }

    override fun onTap(event: TapEvent): Boolean {

        val x = event.point.x

        when {

            x < screenWidth * 0.20f -> onPrevious()

            x > screenWidth * 0.80f -> onNext()

            else -> onCenter()

        }

        return true
    }

    override fun onDrag(event: DragEvent): Boolean = false

    override fun onKey(event: KeyEvent): Boolean = false
}