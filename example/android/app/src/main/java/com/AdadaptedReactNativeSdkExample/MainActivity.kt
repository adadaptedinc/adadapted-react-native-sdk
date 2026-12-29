package com.adadaptedreactnativesdkexample

import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.defaults.DefaultReactActivityDelegate

class MainActivity : ReactActivity() {

  /**
   * Returns the name of the main component registered from JavaScript. This is used to schedule
   * rendering of the component.
   */
  override fun getMainComponentName(): String ="AdadaptedReactNativeSdkExample"

  /**
   * Returns the instance of the [ReactActivityDelegate]. [DefaultReactActivityDelegate]
   * always runs on the New Architecture, so there is no flag to pass.
   */
  override fun createReactActivityDelegate(): ReactActivityDelegate =
      DefaultReactActivityDelegate(this, mainComponentName)
}
