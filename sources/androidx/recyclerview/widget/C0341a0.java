package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.a0 */
/* loaded from: classes.dex */
public final class C0341a0 extends C0403y {

    /* renamed from: p */
    public final /* synthetic */ int f1938p;

    /* renamed from: q */
    public final /* synthetic */ Object f1939q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0341a0(Object obj, Context context, int i7) {
        super(context);
        this.f1938p = i7;
        this.f1939q = obj;
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: b */
    public int mo1224b(View view, int i7) {
        switch (this.f1938p) {
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f1939q;
                if (carouselLayoutManager.f3298u == null || !carouselLayoutManager.m1908N0()) {
                    return 0;
                }
                int iM1337F = AbstractC0386p0.m1337F(view);
                return (int) (carouselLayoutManager.f3293p - carouselLayoutManager.m1906K0(iM1337F, carouselLayoutManager.m1905J0(iM1337F)));
            default:
                return super.mo1224b(view, i7);
        }
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: c */
    public int mo1225c(View view, int i7) {
        switch (this.f1938p) {
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f1939q;
                if (carouselLayoutManager.f3298u == null || carouselLayoutManager.m1908N0()) {
                    return 0;
                }
                int iM1337F = AbstractC0386p0.m1337F(view);
                return (int) (carouselLayoutManager.f3293p - carouselLayoutManager.m1906K0(iM1337F, carouselLayoutManager.m1905J0(iM1337F)));
            default:
                return super.mo1225c(view, i7);
        }
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: d */
    public float mo1226d(DisplayMetrics displayMetrics) {
        switch (this.f1938p) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.mo1226d(displayMetrics);
        }
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: e */
    public int mo1227e(int i7) {
        switch (this.f1938p) {
            case 0:
                return Math.min(100, super.mo1227e(i7));
            default:
                return super.mo1227e(i7);
        }
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: f */
    public PointF mo1228f(int i7) {
        switch (this.f1938p) {
            case 1:
                return ((CarouselLayoutManager) this.f1939q).mo1119a(i7);
            default:
                return super.mo1228f(i7);
        }
    }

    @Override // androidx.recyclerview.widget.C0403y
    /* renamed from: h */
    public void mo1229h(View view, C0406z0 c0406z0) {
        switch (this.f1938p) {
            case 0:
                C0344b0 c0344b0 = (C0344b0) this.f1939q;
                int[] iArrM1254b = c0344b0.m1254b(c0344b0.f1946a.getLayoutManager(), view);
                int i7 = iArrM1254b[0];
                int i8 = iArrM1254b[1];
                int iCeil = (int) Math.ceil(mo1227e(Math.max(Math.abs(i7), Math.abs(i8))) / 0.3356d);
                if (iCeil > 0) {
                    c0406z0.f2214a = i7;
                    c0406z0.f2215b = i8;
                    c0406z0.f2216c = iCeil;
                    c0406z0.f2218e = this.f2205i;
                    c0406z0.f2219f = true;
                    break;
                }
                break;
            default:
                super.mo1229h(view, c0406z0);
                break;
        }
    }
}
