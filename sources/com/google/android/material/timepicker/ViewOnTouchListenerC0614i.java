package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.timepicker.i */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC0614i implements View.OnTouchListener {

    /* renamed from: c */
    public final /* synthetic */ GestureDetector f3976c;

    public ViewOnTouchListenerC0614i(GestureDetector gestureDetector) {
        this.f3976c = gestureDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f3976c.onTouchEvent(motionEvent);
        }
        return false;
    }
}
