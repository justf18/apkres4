package p001a0;

import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import p012b2.C0482g0;
import p101m5.AbstractC1444j;
import p187z.AbstractC2253n;
import p187z.C2220c;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.m */
/* loaded from: classes.dex */
public final class C0013m extends AbstractC0022v {

    /* renamed from: c */
    public static final C0013m f33c = new C0013m(1, 0, 2);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) throws Throwable {
        C2220c c2220c;
        int iM5030c;
        int iM101c = c0023w.m101c(0);
        Throwable th = null;
        if (c2267r1.f9311m != 0) {
            AbstractC2253n.m4974p("Cannot move a group while inserting");
            throw null;
        }
        if (iM101c < 0) {
            AbstractC2253n.m4974p("Parameter offset is out of bounds");
            throw null;
        }
        if (iM101c == 0) {
            return;
        }
        int i7 = c2267r1.f9316r;
        int i8 = c2267r1.f9318t;
        int i9 = c2267r1.f9317s;
        int i10 = i7;
        while (iM101c > 0) {
            i10 += c2267r1.f9300b[(c2267r1.m5041n(i10) * 5) + 3];
            if (i10 > i9) {
                AbstractC2253n.m4974p("Parameter offset is out of bounds");
                throw null;
            }
            iM101c--;
        }
        int i11 = c2267r1.f9300b[(c2267r1.m5041n(i10) * 5) + 3];
        int i12 = c2267r1.f9306h;
        int iM5033f = c2267r1.m5033f(c2267r1.f9300b, c2267r1.m5041n(i10));
        int i13 = i10 + i11;
        int iM5033f2 = c2267r1.m5033f(c2267r1.f9300b, c2267r1.m5041n(i13));
        int i14 = iM5033f2 - iM5033f;
        c2267r1.m5044q(i14, Math.max(c2267r1.f9316r - 1, 0));
        c2267r1.m5043p(i11);
        int[] iArr = c2267r1.f9300b;
        int iM5041n = c2267r1.m5041n(i13) * 5;
        AbstractC1444j.m3472X(c2267r1.m5041n(i7) * 5, iM5041n, (i11 * 5) + iM5041n, iArr, iArr);
        if (i14 > 0) {
            Object[] objArr = c2267r1.f9301c;
            AbstractC1444j.m3473Y(objArr, objArr, i12, c2267r1.m5034g(iM5033f + i14), c2267r1.m5034g(iM5033f2 + i14));
        }
        int i15 = iM5033f + i14;
        int i16 = i15 - i12;
        int i17 = c2267r1.f9308j;
        int i18 = c2267r1.f9309k;
        int length = c2267r1.f9301c.length;
        int i19 = c2267r1.f9310l;
        int i20 = i7 + i11;
        int i21 = i7;
        while (i21 < i20) {
            Throwable th2 = th;
            int iM5041n2 = c2267r1.m5041n(i21);
            int i22 = i21;
            int iM5033f3 = c2267r1.m5033f(iArr, iM5041n2) - i16;
            int i23 = i16;
            if (iM5033f3 > (i19 < iM5041n2 ? 0 : i17)) {
                iM5033f3 = -(((length - i18) - iM5033f3) + 1);
            }
            int i24 = c2267r1.f9308j;
            int i25 = c2267r1.f9309k;
            int length2 = c2267r1.f9301c.length;
            if (iM5033f3 > i24) {
                iM5033f3 = -(((length2 - i25) - iM5033f3) + 1);
            }
            iArr[(iM5041n2 * 5) + 4] = iM5033f3;
            i21 = i22 + 1;
            th = th2;
            i16 = i23;
        }
        Throwable th3 = th;
        int i26 = i13 + i11;
        int iM5040m = c2267r1.m5040m();
        int iM4968j = AbstractC2253n.m4968j(c2267r1.f9302d, i13, iM5040m);
        ArrayList arrayList = new ArrayList();
        if (iM4968j >= 0) {
            while (iM4968j < c2267r1.f9302d.size() && (iM5030c = c2267r1.m5030c((c2220c = (C2220c) c2267r1.f9302d.get(iM4968j)))) >= i13 && iM5030c < i26) {
                arrayList.add(c2220c);
                c2267r1.f9302d.remove(iM4968j);
            }
        }
        int i27 = i7 - i13;
        int size = arrayList.size();
        for (int i28 = 0; i28 < size; i28++) {
            C2220c c2220c2 = (C2220c) arrayList.get(i28);
            int iM5030c2 = c2267r1.m5030c(c2220c2) + i27;
            if (iM5030c2 >= c2267r1.f9304f) {
                c2220c2.f9092a = -(iM5040m - iM5030c2);
            } else {
                c2220c2.f9092a = iM5030c2;
            }
            c2267r1.f9302d.add(AbstractC2253n.m4968j(c2267r1.f9302d, iM5030c2, iM5040m), c2220c2);
        }
        if (c2267r1.m5051x(i13, i11)) {
            AbstractC2253n.m4974p("Unexpectedly removed anchors");
            throw th3;
        }
        c2267r1.m5038k(i8, c2267r1.f9317s, i7);
        if (i14 > 0) {
            c2267r1.m5052y(i15, i14, i13 - 1);
        }
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: b */
    public final String mo97b(int i7) {
        return i7 == 0 ? "offset" : super.mo97b(i7);
    }
}
