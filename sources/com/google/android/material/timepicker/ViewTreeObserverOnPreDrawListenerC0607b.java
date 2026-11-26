package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.timepicker.b */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0607b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: c */
    public final /* synthetic */ ClockFaceView f3969c;

    public ViewTreeObserverOnPreDrawListenerC0607b(ClockFaceView clockFaceView) {
        this.f3969c = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f3969c;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f3950x.f3956f) - clockFaceView.f3943F;
        if (height != clockFaceView.f3972v) {
            clockFaceView.f3972v = height;
            clockFaceView.mo2069p();
            ClockHandView clockHandView = clockFaceView.f3950x;
            clockHandView.f3964n = clockFaceView.f3972v;
            clockHandView.invalidate();
        }
        return true;
    }
}
