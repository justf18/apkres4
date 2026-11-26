package androidx.compose.p008ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.sekolah.cbt.R;
import p120p0.AbstractC1569b;
import p120p0.C1568a;
import p120p0.InterfaceC1571d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class DrawChildContainer extends ViewGroup {

    /* renamed from: c */
    public boolean f684c;

    public DrawChildContainer(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* renamed from: a */
    public final void m345a(InterfaceC1571d interfaceC1571d, ViewLayer viewLayer, long j7) {
        Canvas canvas = AbstractC1569b.f6953a;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas", interfaceC1571d);
        super.drawChild(((C1568a) interfaceC1571d).f6952a, viewLayer, j7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer", childAt);
            if (((ViewLayer) childAt).f697j) {
                this.f684c = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f684c = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f684c) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
    }
}
