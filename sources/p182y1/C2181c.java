package p182y1;

import java.util.ArrayList;
import p176x1.C2123c;
import p176x1.C2125e;
import p176x1.C2126f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.c */
/* loaded from: classes.dex */
public final class C2181c extends AbstractC2193o {

    /* renamed from: k */
    public final ArrayList f8995k;

    /* renamed from: l */
    public int f8996l;

    public C2181c(C2125e c2125e, int i7) {
        C2125e c2125e2;
        super(c2125e);
        ArrayList arrayList = new ArrayList();
        this.f8995k = arrayList;
        this.f9035f = i7;
        C2125e c2125e3 = this.f9031b;
        C2125e c2125eM4716n = c2125e3.m4716n(i7);
        while (true) {
            c2125e2 = c2125e3;
            c2125e3 = c2125eM4716n;
            if (c2125e3 == null) {
                break;
            } else {
                c2125eM4716n = c2125e3.m4716n(this.f9035f);
            }
        }
        this.f9031b = c2125e2;
        int i8 = this.f9035f;
        arrayList.add(i8 == 0 ? c2125e2.f8569d : i8 == 1 ? c2125e2.f8571e : null);
        C2125e c2125eM4715m = c2125e2.m4715m(this.f9035f);
        while (c2125eM4715m != null) {
            int i9 = this.f9035f;
            arrayList.add(i9 == 0 ? c2125eM4715m.f8569d : i9 == 1 ? c2125eM4715m.f8571e : null);
            c2125eM4715m = c2125eM4715m.m4715m(this.f9035f);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            AbstractC2193o abstractC2193o = (AbstractC2193o) obj;
            int i11 = this.f9035f;
            if (i11 == 0) {
                abstractC2193o.f9031b.f8565b = this;
            } else if (i11 == 1) {
                abstractC2193o.f9031b.f8567c = this;
            }
        }
        if (this.f9035f == 0 && ((C2126f) this.f9031b.f8558V).f8630z0 && arrayList.size() > 1) {
            this.f9031b = ((AbstractC2193o) arrayList.get(arrayList.size() - 1)).f9031b;
        }
        this.f8996l = this.f9035f == 0 ? this.f9031b.f8586l0 : this.f9031b.f8588m0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e2  */
    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo4832a(p182y1.InterfaceC2182d r29) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p182y1.C2181c.mo4832a(y1.d):void");
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: d */
    public final void mo4833d() {
        ArrayList arrayList = this.f8995k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((AbstractC2193o) obj).mo4833d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        C2125e c2125e = ((AbstractC2193o) arrayList.get(0)).f9031b;
        C2125e c2125e2 = ((AbstractC2193o) arrayList.get(size2 - 1)).f9031b;
        int i8 = this.f9035f;
        C2184f c2184f = this.f9038i;
        C2184f c2184f2 = this.f9037h;
        if (i8 == 0) {
            C2123c c2123c = c2125e.f8546J;
            C2123c c2123c2 = c2125e2.f8548L;
            C2184f c2184fM4871i = AbstractC2193o.m4871i(c2123c, 0);
            int iM4680e = c2123c.m4680e();
            C2125e c2125eM4838m = m4838m();
            if (c2125eM4838m != null) {
                iM4680e = c2125eM4838m.f8546J.m4680e();
            }
            if (c2184fM4871i != null) {
                AbstractC2193o.m4869b(c2184f2, c2184fM4871i, iM4680e);
            }
            C2184f c2184fM4871i2 = AbstractC2193o.m4871i(c2123c2, 0);
            int iM4680e2 = c2123c2.m4680e();
            C2125e c2125eM4839n = m4839n();
            if (c2125eM4839n != null) {
                iM4680e2 = c2125eM4839n.f8548L.m4680e();
            }
            if (c2184fM4871i2 != null) {
                AbstractC2193o.m4869b(c2184f, c2184fM4871i2, -iM4680e2);
            }
        } else {
            C2123c c2123c3 = c2125e.f8547K;
            C2123c c2123c4 = c2125e2.f8549M;
            C2184f c2184fM4871i3 = AbstractC2193o.m4871i(c2123c3, 1);
            int iM4680e3 = c2123c3.m4680e();
            C2125e c2125eM4838m2 = m4838m();
            if (c2125eM4838m2 != null) {
                iM4680e3 = c2125eM4838m2.f8547K.m4680e();
            }
            if (c2184fM4871i3 != null) {
                AbstractC2193o.m4869b(c2184f2, c2184fM4871i3, iM4680e3);
            }
            C2184f c2184fM4871i4 = AbstractC2193o.m4871i(c2123c4, 1);
            int iM4680e4 = c2123c4.m4680e();
            C2125e c2125eM4839n2 = m4839n();
            if (c2125eM4839n2 != null) {
                iM4680e4 = c2125eM4839n2.f8549M.m4680e();
            }
            if (c2184fM4871i4 != null) {
                AbstractC2193o.m4869b(c2184f, c2184fM4871i4, -iM4680e4);
            }
        }
        c2184f2.f9005a = this;
        c2184f.f9005a = this;
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: e */
    public final void mo4834e() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f8995k;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((AbstractC2193o) arrayList.get(i7)).mo4834e();
            i7++;
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: f */
    public final void mo4835f() {
        this.f9032c = null;
        ArrayList arrayList = this.f8995k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((AbstractC2193o) obj).mo4835f();
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: j */
    public final long mo4836j() {
        ArrayList arrayList = this.f8995k;
        int size = arrayList.size();
        long jMo4836j = 0;
        for (int i7 = 0; i7 < size; i7++) {
            jMo4836j = r5.f9038i.f9010f + ((AbstractC2193o) arrayList.get(i7)).mo4836j() + jMo4836j + r5.f9037h.f9010f;
        }
        return jMo4836j;
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: k */
    public final boolean mo4837k() {
        ArrayList arrayList = this.f8995k;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!((AbstractC2193o) arrayList.get(i7)).mo4837k()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final C2125e m4838m() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f8995k;
            if (i7 >= arrayList.size()) {
                return null;
            }
            C2125e c2125e = ((AbstractC2193o) arrayList.get(i7)).f9031b;
            if (c2125e.f8580i0 != 8) {
                return c2125e;
            }
            i7++;
        }
    }

    /* renamed from: n */
    public final C2125e m4839n() {
        ArrayList arrayList = this.f8995k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2125e c2125e = ((AbstractC2193o) arrayList.get(size)).f9031b;
            if (c2125e.f8580i0 != 8) {
                return c2125e;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f9035f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f8995k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append("<");
            sb.append((AbstractC2193o) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
