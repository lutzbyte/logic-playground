package com.logicplayground.app

import org.junit.Assert.assertEquals
import org.junit.Test

class AppInfoTest {

    @Test
    fun packageNameMatchesApprovedValue() {
        assertEquals("com.logicplayground.app", AppInfo.PACKAGE_NAME)
    }

    @Test
    fun appNameMatchesApprovedValue() {
        assertEquals("Logic Playground", AppInfo.APP_NAME)
    }
}