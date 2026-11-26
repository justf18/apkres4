package androidx.recyclerview.widget;

import android.util.SparseArray;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.u0 */
/* loaded from: classes.dex */
public final class C0396u0 {

    /* renamed from: a */
    public SparseArray f2167a;

    /* renamed from: b */
    public int f2168b;

    /* renamed from: a */
    public final C0394t0 m1379a(int i7) {
        SparseArray sparseArray = this.f2167a;
        C0394t0 c0394t0 = (C0394t0) sparseArray.get(i7);
        if (c0394t0 != null) {
            return c0394t0;
        }
        C0394t0 c0394t02 = new C0394t0();
        sparseArray.put(i7, c0394t02);
        return c0394t02;
    }
}
