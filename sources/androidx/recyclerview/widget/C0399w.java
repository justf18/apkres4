package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.w */
/* loaded from: classes.dex */
public final class C0399w {

    /* renamed from: a */
    public boolean f2181a;

    /* renamed from: b */
    public int f2182b;

    /* renamed from: c */
    public int f2183c;

    /* renamed from: d */
    public int f2184d;

    /* renamed from: e */
    public int f2185e;

    /* renamed from: f */
    public int f2186f;

    /* renamed from: g */
    public int f2187g;

    /* renamed from: h */
    public int f2188h;

    /* renamed from: i */
    public int f2189i;

    /* renamed from: j */
    public int f2190j;

    /* renamed from: k */
    public List f2191k;

    /* renamed from: l */
    public boolean f2192l;

    /* renamed from: a */
    public final void m1391a(View view) {
        int layoutPosition;
        int size = this.f2191k.size();
        View view2 = null;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < size; i8++) {
            View view3 = ((AbstractC0354e1) this.f2191k.get(i8)).itemView;
            C0388q0 c0388q0 = (C0388q0) view3.getLayoutParams();
            if (view3 != view && !c0388q0.f2137a.isRemoved() && (layoutPosition = (c0388q0.f2137a.getLayoutPosition() - this.f2184d) * this.f2185e) >= 0 && layoutPosition < i7) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i7 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.f2184d = -1;
        } else {
            this.f2184d = ((C0388q0) view2.getLayoutParams()).f2137a.getLayoutPosition();
        }
    }

    /* renamed from: b */
    public final View m1392b(C0398v0 c0398v0) {
        List list = this.f2191k;
        if (list == null) {
            View view = c0398v0.m1388i(this.f2184d, Long.MAX_VALUE).itemView;
            this.f2184d += this.f2185e;
            return view;
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = ((AbstractC0354e1) this.f2191k.get(i7)).itemView;
            C0388q0 c0388q0 = (C0388q0) view2.getLayoutParams();
            if (!c0388q0.f2137a.isRemoved() && this.f2184d == c0388q0.f2137a.getLayoutPosition()) {
                m1391a(view2);
                return view2;
            }
        }
        return null;
    }
}
