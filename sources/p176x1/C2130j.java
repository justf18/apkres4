package p176x1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p182y1.AbstractC2186h;
import p182y1.C2192n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.j */
/* loaded from: classes.dex */
public class C2130j extends C2125e {

    /* renamed from: u0 */
    public C2125e[] f8680u0 = new C2125e[4];

    /* renamed from: v0 */
    public int f8681v0 = 0;

    /* renamed from: S */
    public final void m4744S(C2125e c2125e) {
        if (c2125e == this || c2125e == null) {
            return;
        }
        int i7 = this.f8681v0 + 1;
        C2125e[] c2125eArr = this.f8680u0;
        if (i7 > c2125eArr.length) {
            this.f8680u0 = (C2125e[]) Arrays.copyOf(c2125eArr, c2125eArr.length * 2);
        }
        C2125e[] c2125eArr2 = this.f8680u0;
        int i8 = this.f8681v0;
        c2125eArr2[i8] = c2125e;
        this.f8681v0 = i8 + 1;
    }

    /* renamed from: T */
    public final void m4745T(int i7, ArrayList arrayList, C2192n c2192n) {
        for (int i8 = 0; i8 < this.f8681v0; i8++) {
            C2125e c2125e = this.f8680u0[i8];
            ArrayList arrayList2 = c2192n.f9025a;
            if (!arrayList2.contains(c2125e)) {
                arrayList2.add(c2125e);
            }
        }
        for (int i9 = 0; i9 < this.f8681v0; i9++) {
            AbstractC2186h.m4851b(this.f8680u0[i9], i7, arrayList, c2192n);
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: g */
    public void mo4675g(C2125e c2125e, HashMap map) {
        super.mo4675g(c2125e, map);
        C2130j c2130j = (C2130j) c2125e;
        this.f8681v0 = 0;
        int i7 = c2130j.f8681v0;
        for (int i8 = 0; i8 < i7; i8++) {
            m4744S((C2125e) map.get(c2130j.f8680u0[i8]));
        }
    }

    /* renamed from: U */
    public void mo4746U() {
    }
}
