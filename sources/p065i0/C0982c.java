package p065i0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p010b0.C0412d;
import p048g.AbstractC0836a;
import p093l5.C1381d;
import p101m5.AbstractC1446l;
import p101m5.C1454t;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.c */
/* loaded from: classes.dex */
public class C0982c extends AbstractC0986g {

    /* renamed from: n */
    public static final int[] f5528n = new int[0];

    /* renamed from: e */
    public final InterfaceC2210c f5529e;

    /* renamed from: f */
    public final InterfaceC2210c f5530f;

    /* renamed from: g */
    public int f5531g;

    /* renamed from: h */
    public C0412d f5532h;

    /* renamed from: i */
    public ArrayList f5533i;

    /* renamed from: j */
    public C0990k f5534j;

    /* renamed from: k */
    public int[] f5535k;

    /* renamed from: l */
    public int f5536l;

    /* renamed from: m */
    public boolean f5537m;

    public C0982c(int i7, C0990k c0990k, InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) {
        super(i7, c0990k);
        this.f5529e = interfaceC2210c;
        this.f5530f = interfaceC2210c2;
        this.f5534j = C0990k.f5556g;
        this.f5535k = f5528n;
        this.f5536l = 1;
    }

    /* renamed from: A */
    public C0982c mo2732A(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) throws Throwable {
        if (this.f5546c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.f5537m && this.f5547d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        m2750y(mo2754d());
        Object obj = AbstractC0992m.f5565b;
        synchronized (obj) {
            try {
                int i7 = AbstractC0992m.f5567d;
                AbstractC0992m.f5567d = i7 + 1;
                AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(i7);
                C0990k c0990kMo2755e = mo2755e();
                mo2758r(c0990kMo2755e.m2763e(i7));
                try {
                    C0983d c0983d = new C0983d(i7, AbstractC0992m.m2768e(c0990kMo2755e, mo2754d() + 1, i7), AbstractC0992m.m2774k(interfaceC2210c, this.f5529e, true), AbstractC0992m.m2765b(interfaceC2210c2, this.f5530f), this);
                    if (this.f5537m || this.f5546c) {
                        return c0983d;
                    }
                    int iMo2754d = mo2754d();
                    synchronized (obj) {
                        int i8 = AbstractC0992m.f5567d;
                        AbstractC0992m.f5567d = i8 + 1;
                        mo2757q(i8);
                        AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(mo2754d());
                    }
                    mo2758r(AbstractC0992m.m2768e(mo2755e(), iMo2754d + 1, mo2754d()));
                    return c0983d;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: b */
    public final void mo2739b() {
        AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2760b(mo2754d()).m2759a(this.f5534j);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: c */
    public void mo2733c() {
        if (this.f5546c) {
            return;
        }
        this.f5546c = true;
        synchronized (AbstractC0992m.f5565b) {
            int i7 = this.f5547d;
            if (i7 >= 0) {
                AbstractC0992m.m2781r(i7);
                this.f5547d = -1;
            }
        }
        mo2735l();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: f */
    public final InterfaceC2210c mo2740f() {
        return this.f5529e;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: g */
    public boolean mo2741g() {
        return false;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: h */
    public int mo2742h() {
        return this.f5531g;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: i */
    public final InterfaceC2210c mo2743i() {
        return this.f5530f;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: k */
    public void mo2734k() {
        this.f5536l++;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: l */
    public void mo2735l() {
        int i7 = this.f5536l;
        if (i7 <= 0) {
            throw new IllegalArgumentException("no pending nested snapshots");
        }
        int i8 = i7 - 1;
        this.f5536l = i8;
        if (i8 != 0 || this.f5537m) {
            return;
        }
        C0412d c0412dMo2748w = mo2748w();
        if (c0412dMo2748w != null) {
            if (this.f5537m) {
                throw new IllegalStateException("Unsupported operation on a snapshot that has been applied");
            }
            mo2751z(null);
            int iMo2754d = mo2754d();
            Object[] objArr = c0412dMo2748w.f2322d;
            int i9 = c0412dMo2748w.f2321c;
            for (int i10 = 0; i10 < i9; i10++) {
                Object obj = objArr[i10];
                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj);
                for (AbstractC0998s abstractC0998sMo2793b = ((AbstractC0997r) obj).mo2793b(); abstractC0998sMo2793b != null; abstractC0998sMo2793b = abstractC0998sMo2793b.f5600b) {
                    int i11 = abstractC0998sMo2793b.f5599a;
                    if (i11 == iMo2754d || AbstractC1446l.m3528b0(this.f5534j, Integer.valueOf(i11))) {
                        abstractC0998sMo2793b.f5599a = 0;
                    }
                }
            }
        }
        m2753a();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: m */
    public void mo2736m() {
        if (this.f5537m || this.f5546c) {
            return;
        }
        m2747u();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: n */
    public void mo2744n(AbstractC0997r abstractC0997r) {
        C0412d c0412dMo2748w = mo2748w();
        if (c0412dMo2748w == null) {
            c0412dMo2748w = new C0412d();
            mo2751z(c0412dMo2748w);
        }
        c0412dMo2748w.add(abstractC0997r);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: o */
    public final void mo2745o() {
        int length = this.f5535k.length;
        for (int i7 = 0; i7 < length; i7++) {
            AbstractC0992m.m2781r(this.f5535k[i7]);
        }
        int i8 = this.f5547d;
        if (i8 >= 0) {
            AbstractC0992m.m2781r(i8);
            this.f5547d = -1;
        }
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: s */
    public void mo2746s(int i7) {
        this.f5531g = i7;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: t */
    public AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c) {
        C0984e c0984e;
        if (this.f5546c) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.f5537m && this.f5547d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        int iMo2754d = mo2754d();
        m2750y(mo2754d());
        Object obj = AbstractC0992m.f5565b;
        synchronized (obj) {
            int i7 = AbstractC0992m.f5567d;
            AbstractC0992m.f5567d = i7 + 1;
            AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(i7);
            c0984e = new C0984e(i7, AbstractC0992m.m2768e(mo2755e(), iMo2754d + 1, i7), interfaceC2210c, this);
        }
        if (this.f5537m || this.f5546c) {
            return c0984e;
        }
        int iMo2754d2 = mo2754d();
        synchronized (obj) {
            int i8 = AbstractC0992m.f5567d;
            AbstractC0992m.f5567d = i8 + 1;
            mo2757q(i8);
            AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(mo2754d());
        }
        mo2758r(AbstractC0992m.m2768e(mo2755e(), iMo2754d2 + 1, mo2754d()));
        return c0984e;
    }

    /* renamed from: u */
    public final void m2747u() {
        m2750y(mo2754d());
        if (this.f5537m || this.f5546c) {
            return;
        }
        int iMo2754d = mo2754d();
        synchronized (AbstractC0992m.f5565b) {
            int i7 = AbstractC0992m.f5567d;
            AbstractC0992m.f5567d = i7 + 1;
            mo2757q(i7);
            AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(mo2754d());
        }
        mo2758r(AbstractC0992m.m2768e(mo2755e(), iMo2754d + 1, mo2754d()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public AbstractC0836a mo2738v() {
        HashMap mapM2766c;
        C0412d c0412d;
        C1454t c1454t;
        C0412d c0412dMo2748w = mo2748w();
        if (c0412dMo2748w != null) {
            AtomicReference atomicReference = AbstractC0992m.f5572i;
            mapM2766c = AbstractC0992m.m2766c((C0982c) atomicReference.get(), this, AbstractC0992m.f5566c.m2760b(((C0981b) atomicReference.get()).f5545b));
        } else {
            mapM2766c = null;
        }
        C1454t c1454t2 = C1454t.f6719c;
        synchronized (AbstractC0992m.f5565b) {
            try {
                AbstractC0992m.m2767d(this);
                if (c0412dMo2748w == null || c0412dMo2748w.f2321c == 0) {
                    mo2739b();
                    C0981b c0981b = (C0981b) AbstractC0992m.f5572i.get();
                    AbstractC0992m.m2782s(c0981b, C0991l.f5562e);
                    c0412d = c0981b.f5532h;
                    if (c0412d == null || c0412d.isEmpty()) {
                        c0412d = null;
                        c1454t = c1454t2;
                    } else {
                        c1454t = AbstractC0992m.f5570g;
                    }
                } else {
                    C0981b c0981b2 = (C0981b) AbstractC0992m.f5572i.get();
                    AbstractC0836a abstractC0836aM2749x = m2749x(AbstractC0992m.f5567d, mapM2766c, AbstractC0992m.f5566c.m2760b(c0981b2.f5545b));
                    if (!abstractC0836aM2749x.equals(C0988i.f5548a)) {
                        return abstractC0836aM2749x;
                    }
                    mo2739b();
                    AbstractC0992m.m2782s(c0981b2, C0991l.f5562e);
                    c0412d = c0981b2.f5532h;
                    mo2751z(null);
                    c0981b2.f5532h = null;
                    c1454t = AbstractC0992m.f5570g;
                }
                this.f5537m = true;
                if (c0412d != null && !c0412d.isEmpty()) {
                    int size = c1454t.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((InterfaceC2212e) c1454t.get(i7)).invoke(c0412d, this);
                    }
                }
                if (c0412dMo2748w != null && !c0412dMo2748w.isEmpty()) {
                    int size2 = c1454t.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ((InterfaceC2212e) c1454t.get(i8)).invoke(c0412dMo2748w, this);
                    }
                }
                synchronized (AbstractC0992m.f5565b) {
                    try {
                        mo2745o();
                        AbstractC0992m.m2770g();
                        if (c0412d != null) {
                            Object[] objArr = c0412d.f2322d;
                            int i9 = c0412d.f2321c;
                            for (int i10 = 0; i10 < i9; i10++) {
                                Object obj = objArr[i10];
                                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj);
                                AbstractC0992m.m2778o((AbstractC0997r) obj);
                            }
                        }
                        if (c0412dMo2748w != null) {
                            Object[] objArr2 = c0412dMo2748w.f2322d;
                            int i11 = c0412dMo2748w.f2321c;
                            for (int i12 = 0; i12 < i11; i12++) {
                                Object obj2 = objArr2[i12];
                                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj2);
                                AbstractC0992m.m2778o((AbstractC0997r) obj2);
                            }
                        }
                        ArrayList arrayList = this.f5533i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i13 = 0; i13 < size3; i13++) {
                                AbstractC0992m.m2778o((AbstractC0997r) arrayList.get(i13));
                            }
                        }
                        this.f5533i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0988i.f5548a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public C0412d mo2748w() {
        return this.f5532h;
    }

    /* renamed from: x */
    public final AbstractC0836a m2749x(int i7, HashMap map, C0990k c0990k) {
        C0990k c0990k2;
        AbstractC0998s abstractC0998sM2779p;
        AbstractC0998s abstractC0998sMo2795d;
        C0990k c0990kM2762d = mo2755e().m2763e(mo2754d()).m2762d(this.f5534j);
        C0412d c0412dMo2748w = mo2748w();
        AbstractC2326h.m5096b(c0412dMo2748w);
        Object[] objArr = c0412dMo2748w.f2322d;
        int i8 = c0412dMo2748w.f2321c;
        ArrayList arrayList = null;
        ArrayList arrayListM3537k0 = null;
        int i9 = 0;
        while (i9 < i8) {
            Object obj = objArr[i9];
            AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj);
            AbstractC0997r abstractC0997r = (AbstractC0997r) obj;
            AbstractC0998s abstractC0998sMo2793b = abstractC0997r.mo2793b();
            AbstractC0998s abstractC0998sM2779p2 = AbstractC0992m.m2779p(abstractC0998sMo2793b, i7, c0990k);
            if (abstractC0998sM2779p2 == null || (abstractC0998sM2779p = AbstractC0992m.m2779p(abstractC0998sMo2793b, mo2754d(), c0990kM2762d)) == null || abstractC0998sM2779p2.equals(abstractC0998sM2779p)) {
                c0990k2 = c0990kM2762d;
            } else {
                c0990k2 = c0990kM2762d;
                AbstractC0998s abstractC0998sM2779p3 = AbstractC0992m.m2779p(abstractC0998sMo2793b, mo2754d(), mo2755e());
                if (abstractC0998sM2779p3 == null) {
                    throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
                }
                if (map == null || (abstractC0998sMo2795d = (AbstractC0998s) map.get(abstractC0998sM2779p2)) == null) {
                    abstractC0998sMo2795d = abstractC0997r.mo2795d(abstractC0998sM2779p, abstractC0998sM2779p2, abstractC0998sM2779p3);
                }
                if (abstractC0998sMo2795d == null) {
                    return new C0987h();
                }
                if (!abstractC0998sMo2795d.equals(abstractC0998sM2779p3)) {
                    if (abstractC0998sMo2795d.equals(abstractC0998sM2779p2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new C1381d(abstractC0997r, abstractC0998sM2779p2.mo2799b()));
                        if (arrayListM3537k0 == null) {
                            arrayListM3537k0 = new ArrayList();
                        }
                        arrayListM3537k0.add(abstractC0997r);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!abstractC0998sMo2795d.equals(abstractC0998sM2779p) ? new C1381d(abstractC0997r, abstractC0998sMo2795d) : new C1381d(abstractC0997r, abstractC0998sM2779p.mo2799b()));
                    }
                }
            }
            i9++;
            c0990kM2762d = c0990k2;
        }
        if (arrayList != null) {
            m2747u();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C1381d c1381d = (C1381d) arrayList.get(i10);
                AbstractC0997r abstractC0997r2 = (AbstractC0997r) c1381d.f6598c;
                AbstractC0998s abstractC0998s = (AbstractC0998s) c1381d.f6599d;
                abstractC0998s.f5599a = mo2754d();
                synchronized (AbstractC0992m.f5565b) {
                    abstractC0998s.f5600b = abstractC0997r2.mo2793b();
                    abstractC0997r2.mo2796e(abstractC0998s);
                }
            }
        }
        if (arrayListM3537k0 != null) {
            int size2 = arrayListM3537k0.size();
            for (int i11 = 0; i11 < size2; i11++) {
                c0412dMo2748w.remove((AbstractC0997r) arrayListM3537k0.get(i11));
            }
            ArrayList arrayList2 = this.f5533i;
            if (arrayList2 != null) {
                arrayListM3537k0 = AbstractC1446l.m3537k0(arrayList2, arrayListM3537k0);
            }
            this.f5533i = arrayListM3537k0;
        }
        return C0988i.f5548a;
    }

    /* renamed from: y */
    public final void m2750y(int i7) {
        synchronized (AbstractC0992m.f5565b) {
            this.f5534j = this.f5534j.m2763e(i7);
        }
    }

    /* renamed from: z */
    public void mo2751z(C0412d c0412d) {
        this.f5532h = c0412d;
    }
}
