package androidx.emoji2.text;

import android.util.SparseArray;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.x */
/* loaded from: classes.dex */
public final class C0244x {

    /* renamed from: a */
    public final SparseArray f1461a;

    /* renamed from: b */
    public C0219b0 f1462b;

    public C0244x(int i7) {
        this.f1461a = new SparseArray(i7);
    }

    /* renamed from: a */
    public final void m891a(C0219b0 c0219b0, int i7, int i8) {
        int iM805a = c0219b0.m805a(i7);
        SparseArray sparseArray = this.f1461a;
        C0244x c0244x = sparseArray == null ? null : (C0244x) sparseArray.get(iM805a);
        if (c0244x == null) {
            c0244x = new C0244x(1);
            sparseArray.put(c0219b0.m805a(i7), c0244x);
        }
        if (i8 > i7) {
            c0244x.m891a(c0219b0, i7 + 1, i8);
        } else {
            c0244x.f1462b = c0219b0;
        }
    }
}
