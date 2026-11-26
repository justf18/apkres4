package p184y3;

import android.view.View;
import java.util.WeakHashMap;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y3.j */
/* loaded from: classes.dex */
public final class C2205j {

    /* renamed from: a */
    public final View f9074a;

    /* renamed from: b */
    public int f9075b;

    /* renamed from: c */
    public int f9076c;

    /* renamed from: d */
    public int f9077d;

    public C2205j(View view) {
        this.f9074a = view;
    }

    /* renamed from: a */
    public final void m4879a() {
        int i7 = this.f9077d;
        View view = this.f9074a;
        int top = i7 - (view.getTop() - this.f9075b);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f9076c));
    }

    /* renamed from: b */
    public final boolean m4880b(int i7) {
        if (this.f9077d == i7) {
            return false;
        }
        this.f9077d = i7;
        m4879a();
        return true;
    }
}
