package p086k6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p048g.AbstractC0836a;
import p071i6.AbstractC1074v;
import p071i6.C1034f;
import p071i6.InterfaceC1057m1;
import p110n6.AbstractC1527u;
import p121p1.AbstractC1593j;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.a */
/* loaded from: classes.dex */
public final class C1202a implements InterfaceC1057m1 {

    /* renamed from: c */
    public Object f6158c = AbstractC1205d.f6187p;

    /* renamed from: d */
    public C1034f f6159d;

    /* renamed from: e */
    public final /* synthetic */ C1203b f6160e;

    public C1202a(C1203b c1203b) {
        this.f6160e = c1203b;
    }

    /* renamed from: a */
    public final Object m3090a(AbstractC1797c abstractC1797c) throws Throwable {
        C1211j c1211jM3107m;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1203b.f6166i;
        C1203b c1203b = this.f6160e;
        C1211j c1211j = (C1211j) atomicReferenceFieldUpdater.get(c1203b);
        while (true) {
            c1203b.getClass();
            if (c1203b.m3111r(C1203b.f6161d.get(c1203b), true)) {
                this.f6158c = AbstractC1205d.f6183l;
                Throwable thM3108n = c1203b.m3108n();
                if (thM3108n == null) {
                    return Boolean.FALSE;
                }
                int i7 = AbstractC1527u.f6885a;
                throw thM3108n;
            }
            long andIncrement = C1203b.f6162e.getAndIncrement(c1203b);
            long j7 = AbstractC1205d.f6173b;
            long j8 = andIncrement / j7;
            int i8 = (int) (andIncrement % j7);
            if (c1211j.f6884e != j8) {
                c1211jM3107m = c1203b.m3107m(j8, c1211j);
                if (c1211jM3107m == null) {
                    continue;
                }
            } else {
                c1211jM3107m = c1211j;
            }
            Object objM3118z = c1203b.m3118z(c1211jM3107m, i8, andIncrement, null);
            C0239s c0239s = AbstractC1205d.f6184m;
            if (objM3118z == c0239s) {
                throw new IllegalStateException("unreachable");
            }
            C0239s c0239s2 = AbstractC1205d.f6186o;
            if (objM3118z != c0239s2) {
                if (objM3118z != AbstractC1205d.f6185n) {
                    c1211jM3107m.m3625a();
                    this.f6158c = objM3118z;
                    return Boolean.TRUE;
                }
                C1203b c1203b2 = this.f6160e;
                C1034f c1034fM2914g = AbstractC1074v.m2914g(AbstractC1593j.m3757O(abstractC1797c));
                try {
                    this.f6159d = c1034fM2914g;
                    Object objM3118z2 = c1203b2.m3118z(c1211jM3107m, i8, andIncrement, this);
                    if (objM3118z2 == c0239s) {
                        mo2865b(c1211jM3107m, i8);
                    } else {
                        if (objM3118z2 == c0239s2) {
                            if (andIncrement < c1203b2.m3110p()) {
                                c1211jM3107m.m3625a();
                            }
                            C1211j c1211j2 = (C1211j) C1203b.f6166i.get(c1203b2);
                            while (true) {
                                if (c1203b2.m3111r(C1203b.f6161d.get(c1203b2), true)) {
                                    C1034f c1034f = this.f6159d;
                                    AbstractC2326h.m5096b(c1034f);
                                    this.f6159d = null;
                                    this.f6158c = AbstractC1205d.f6183l;
                                    Throwable thM3108n2 = c1203b.m3108n();
                                    if (thM3108n2 == null) {
                                        c1034f.mo2562g(Boolean.FALSE);
                                    } else {
                                        c1034f.mo2562g(AbstractC0836a.m2506t(thM3108n2));
                                    }
                                } else {
                                    long andIncrement2 = C1203b.f6162e.getAndIncrement(c1203b2);
                                    long j9 = AbstractC1205d.f6173b;
                                    long j10 = andIncrement2 / j9;
                                    int i9 = (int) (andIncrement2 % j9);
                                    if (c1211j2.f6884e != j10) {
                                        C1211j c1211jM3107m2 = c1203b2.m3107m(j10, c1211j2);
                                        if (c1211jM3107m2 != null) {
                                            c1211j2 = c1211jM3107m2;
                                        }
                                    }
                                    Object objM3118z3 = c1203b2.m3118z(c1211j2, i9, andIncrement2, this);
                                    if (objM3118z3 == AbstractC1205d.f6184m) {
                                        mo2865b(c1211j2, i9);
                                        break;
                                    }
                                    if (objM3118z3 == AbstractC1205d.f6186o) {
                                        if (andIncrement2 < c1203b2.m3110p()) {
                                            c1211j2.m3625a();
                                        }
                                    } else {
                                        if (objM3118z3 == AbstractC1205d.f6185n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c1211j2.m3625a();
                                        this.f6158c = objM3118z3;
                                        this.f6159d = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        } else {
                            c1211jM3107m.m3625a();
                            this.f6158c = objM3118z2;
                            this.f6159d = null;
                            bool = Boolean.TRUE;
                        }
                        c1034fM2914g.m2879y(bool, c1034fM2914g.f5692e, null);
                    }
                    Object objM2872q = c1034fM2914g.m2872q();
                    EnumC1729a enumC1729a = EnumC1729a.f7419c;
                    return objM2872q;
                } catch (Throwable th) {
                    c1034fM2914g.m2878x();
                    throw th;
                }
            }
            if (andIncrement < c1203b.m3110p()) {
                c1211jM3107m.m3625a();
            }
            c1211j = c1211jM3107m;
        }
    }

    @Override // p071i6.InterfaceC1057m1
    /* renamed from: b */
    public final void mo2865b(C1211j c1211j, int i7) {
        C1034f c1034f = this.f6159d;
        if (c1034f != null) {
            c1034f.mo2865b(c1211j, i7);
        }
    }

    /* renamed from: c */
    public final Object m3091c() throws Throwable {
        Object obj = this.f6158c;
        C0239s c0239s = AbstractC1205d.f6187p;
        if (obj == c0239s) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f6158c = c0239s;
        if (obj != AbstractC1205d.f6183l) {
            return obj;
        }
        Throwable thM3108n = this.f6160e.m3108n();
        if (thM3108n == null) {
            thM3108n = new C1212k("Channel was closed");
        }
        int i7 = AbstractC1527u.f6885a;
        throw thM3108n;
    }
}
