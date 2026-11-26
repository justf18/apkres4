package p015b5;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.z */
/* loaded from: classes.dex */
public final class C0545z {

    /* renamed from: a */
    public float f3003a;

    /* renamed from: b */
    public float f3004b;

    /* renamed from: c */
    public float f3005c;

    /* renamed from: d */
    public float f3006d;

    /* renamed from: e */
    public float f3007e;

    /* renamed from: f */
    public float f3008f;

    /* renamed from: g */
    public final ArrayList f3009g = new ArrayList();

    /* renamed from: h */
    public final ArrayList f3010h = new ArrayList();

    public C0545z() {
        m1787e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    /* renamed from: a */
    public final void m1783a(float f7, float f8, float f9, float f10, float f11, float f12) {
        C0541v c0541v = new C0541v(f7, f8, f9, f10);
        c0541v.f2996f = f11;
        c0541v.f2997g = f12;
        this.f3009g.add(c0541v);
        C0539t c0539t = new C0539t(c0541v);
        float f13 = f11 + f12;
        boolean z6 = f12 < 0.0f;
        if (z6) {
            f11 = (f11 + 180.0f) % 360.0f;
        }
        float f14 = z6 ? (180.0f + f13) % 360.0f : f13;
        m1784b(f11);
        this.f3010h.add(c0539t);
        this.f3007e = f14;
        double d7 = f13;
        this.f3005c = (((f9 - f7) / 2.0f) * ((float) Math.cos(Math.toRadians(d7)))) + ((f7 + f9) * 0.5f);
        this.f3006d = (((f10 - f8) / 2.0f) * ((float) Math.sin(Math.toRadians(d7)))) + ((f8 + f10) * 0.5f);
    }

    /* renamed from: b */
    public final void m1784b(float f7) {
        float f8 = this.f3007e;
        if (f8 == f7) {
            return;
        }
        float f9 = ((f7 - f8) + 360.0f) % 360.0f;
        if (f9 > 180.0f) {
            return;
        }
        float f10 = this.f3005c;
        float f11 = this.f3006d;
        C0541v c0541v = new C0541v(f10, f11, f10, f11);
        c0541v.f2996f = this.f3007e;
        c0541v.f2997g = f9;
        this.f3010h.add(new C0539t(c0541v));
        this.f3007e = f7;
    }

    /* renamed from: c */
    public final void m1785c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f3009g;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC0543x) arrayList.get(i7)).mo1782a(matrix, path);
        }
    }

    /* renamed from: d */
    public final void m1786d(float f7, float f8) {
        C0542w c0542w = new C0542w();
        c0542w.f2998b = f7;
        c0542w.f2999c = f8;
        this.f3009g.add(c0542w);
        C0540u c0540u = new C0540u(c0542w, this.f3005c, this.f3006d);
        float fM1781b = c0540u.m1781b() + 270.0f;
        float fM1781b2 = c0540u.m1781b() + 270.0f;
        m1784b(fM1781b);
        this.f3010h.add(c0540u);
        this.f3007e = fM1781b2;
        this.f3005c = f7;
        this.f3006d = f8;
    }

    /* renamed from: e */
    public final void m1787e(float f7, float f8, float f9, float f10) {
        this.f3003a = f7;
        this.f3004b = f8;
        this.f3005c = f7;
        this.f3006d = f8;
        this.f3007e = f9;
        this.f3008f = (f9 + f10) % 360.0f;
        this.f3009g.clear();
        this.f3010h.clear();
    }
}
