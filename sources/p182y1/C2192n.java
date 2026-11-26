package p182y1;

import androidx.activity.AbstractC0068h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p091l3.C1372i;
import p164v1.C2026c;
import p176x1.AbstractC2131k;
import p176x1.C2125e;
import p176x1.C2126f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.n */
/* loaded from: classes.dex */
public final class C2192n {

    /* renamed from: f */
    public static int f9024f;

    /* renamed from: a */
    public ArrayList f9025a;

    /* renamed from: b */
    public int f9026b;

    /* renamed from: c */
    public int f9027c;

    /* renamed from: d */
    public ArrayList f9028d;

    /* renamed from: e */
    public int f9029e;

    /* renamed from: a */
    public final void m4866a(ArrayList arrayList) {
        int size = this.f9025a.size();
        if (this.f9029e != -1 && size > 0) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                C2192n c2192n = (C2192n) arrayList.get(i7);
                if (this.f9029e == c2192n.f9026b) {
                    m4868c(this.f9027c, c2192n);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: b */
    public final int m4867b(C2026c c2026c, int i7) {
        int iM4569n;
        int iM4569n2;
        ArrayList arrayList = this.f9025a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C2126f c2126f = (C2126f) ((C2125e) arrayList.get(0)).f8558V;
        c2026c.m4588t();
        c2126f.mo4673b(c2026c, false);
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ((C2125e) arrayList.get(i8)).mo4673b(c2026c, false);
        }
        if (i7 == 0 && c2126f.f8612D0 > 0) {
            AbstractC2131k.m4747a(c2126f, c2026c, arrayList, 0);
        }
        if (i7 == 1 && c2126f.f8613E0 > 0) {
            AbstractC2131k.m4747a(c2126f, c2026c, arrayList, 1);
        }
        try {
            c2026c.m4584p();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        this.f9028d = new ArrayList();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            C2125e c2125e = (C2125e) arrayList.get(i9);
            C1372i c1372i = new C1372i(13);
            new WeakReference(c2125e);
            C2026c.m4569n(c2125e.f8546J);
            C2026c.m4569n(c2125e.f8547K);
            C2026c.m4569n(c2125e.f8548L);
            C2026c.m4569n(c2125e.f8549M);
            C2026c.m4569n(c2125e.f8550N);
            this.f9028d.add(c1372i);
        }
        if (i7 == 0) {
            iM4569n = C2026c.m4569n(c2126f.f8546J);
            iM4569n2 = C2026c.m4569n(c2126f.f8548L);
            c2026c.m4588t();
        } else {
            iM4569n = C2026c.m4569n(c2126f.f8547K);
            iM4569n2 = C2026c.m4569n(c2126f.f8549M);
            c2026c.m4588t();
        }
        return iM4569n2 - iM4569n;
    }

    /* renamed from: c */
    public final void m4868c(int i7, C2192n c2192n) {
        int i8 = c2192n.f9026b;
        ArrayList arrayList = this.f9025a;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C2125e c2125e = (C2125e) obj;
            ArrayList arrayList2 = c2192n.f9025a;
            if (!arrayList2.contains(c2125e)) {
                arrayList2.add(c2125e);
            }
            if (i7 == 0) {
                c2125e.f8600s0 = i8;
            } else {
                c2125e.f8602t0 = i8;
            }
        }
        this.f9029e = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i7 = this.f9027c;
        sb.append(i7 == 0 ? "Horizontal" : i7 == 1 ? "Vertical" : i7 == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f9026b);
        sb.append("] <");
        String string = sb.toString();
        ArrayList arrayList = this.f9025a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            string = string + " " + ((C2125e) obj).f8584k0;
        }
        return AbstractC0068h.m150j(string, " >");
    }
}
