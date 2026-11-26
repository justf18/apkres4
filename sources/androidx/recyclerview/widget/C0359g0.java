package androidx.recyclerview.widget;

import android.database.Observable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.g0 */
/* loaded from: classes.dex */
public final class C0359g0 extends Observable {
    /* renamed from: a */
    public final boolean m1287a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    /* renamed from: b */
    public final void m1288b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0362h0) ((Observable) this).mObservers.get(size)).mo1293a();
        }
    }

    /* renamed from: c */
    public final void m1289c(int i7, int i8) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0362h0) ((Observable) this).mObservers.get(size)).mo1296d(i7, i8);
        }
    }

    /* renamed from: d */
    public final void m1290d(int i7, int i8, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0362h0) ((Observable) this).mObservers.get(size)).mo1294b(i7, i8, obj);
        }
    }

    /* renamed from: e */
    public final void m1291e(int i7, int i8) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0362h0) ((Observable) this).mObservers.get(size)).mo1295c(i7, i8);
        }
    }

    /* renamed from: f */
    public final void m1292f(int i7, int i8) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0362h0) ((Observable) this).mObservers.get(size)).mo1297e(i7, i8);
        }
    }
}
