package io.yinni.yinnimobile;

import android.app.Activity;

import io.yinni.mvpbakery.injection.ManualInjector;

public class ExampleApplicationMock extends App {

    public void setActivityComponentSource(ManualInjector<Activity> injector) {
        this.activityInjector = injector;
    }
}
