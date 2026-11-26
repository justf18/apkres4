package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.sekolah.cbt.R;
import p151t2.C1868c;
import p158u2.C1988h;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.timepicker.c */
/* loaded from: classes.dex */
public final class C0608c extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ ClockFaceView f3970f;

    public C0608c(ClockFaceView clockFaceView) {
        this.f3970f = clockFaceView;
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1994n.f7995a;
        this.f7796c.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f3970f.f3939B.get(iIntValue - 1));
        }
        c1994n.m4542k(C1993m.m4531a(0, 1, iIntValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        c1994n.m4534b(C1988h.f7978g);
    }

    @Override // p151t2.C1868c
    /* renamed from: k */
    public final boolean mo1284k(View view, int i7, Bundle bundle) {
        if (i7 != 16) {
            return super.mo1284k(view, i7, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f3970f;
        view.getHitRect(clockFaceView.f3951y);
        float fCenterX = clockFaceView.f3951y.centerX();
        float fCenterY = clockFaceView.f3951y.centerY();
        clockFaceView.f3950x.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f3950x.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
