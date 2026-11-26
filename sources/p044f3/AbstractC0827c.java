package p044f3;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import p015b5.C0525f;
import p151t2.AbstractC1945z0;
import p151t2.C1860a;
import p151t2.C1868c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f3.c */
/* loaded from: classes.dex */
public abstract class AbstractC0827c {

    /* renamed from: a */
    public int f5157a;

    /* renamed from: b */
    public int f5158b;

    /* renamed from: c */
    public int f5159c;

    /* renamed from: d */
    public Object f5160d;

    public AbstractC0827c() {
        if (C0525f.f2898d == null) {
            C0525f.f2898d = new C0525f(15);
        }
    }

    /* renamed from: a */
    public int m2439a(int i7) {
        if (i7 < this.f5159c) {
            return ((ByteBuffer) this.f5160d).getShort(this.f5158b + i7);
        }
        return 0;
    }

    /* renamed from: b */
    public abstract Object mo2440b(View view);

    /* renamed from: c */
    public abstract void mo2441c(View view, Object obj);

    /* renamed from: d */
    public void m2442d(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f5158b) {
            mo2441c(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f5158b) {
            tag = mo2440b(view);
        } else {
            tag = view.getTag(this.f5157a);
            if (!((Class) this.f5160d).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo2443e(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateM4462d = AbstractC1945z0.m4462d(view);
            C1868c c1868c = accessibilityDelegateM4462d == null ? null : accessibilityDelegateM4462d instanceof C1860a ? ((C1860a) accessibilityDelegateM4462d).f7790a : new C1868c(accessibilityDelegateM4462d);
            if (c1868c == null) {
                c1868c = new C1868c();
            }
            AbstractC1945z0.m4474p(view, c1868c);
            view.setTag(this.f5157a, obj);
            AbstractC1945z0.m4467i(this.f5159c, view);
        }
    }

    /* renamed from: e */
    public abstract boolean mo2443e(Object obj, Object obj2);
}
