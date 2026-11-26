package p110n6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p071i6.AbstractC1020a0;
import p071i6.AbstractC1042h1;
import p071i6.AbstractC1047j0;
import p071i6.AbstractC1055m;
import p071i6.AbstractC1064q;
import p071i6.AbstractC1074v;
import p071i6.C1052l;
import p093l5.AbstractC1383f;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p139r5.AbstractC1797c;
import p139r5.InterfaceC1798d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.g */
/* loaded from: classes.dex */
public final class C1513g extends AbstractC1020a0 implements InterfaceC1798d, InterfaceC1634d {

    /* renamed from: j */
    public static final AtomicReferenceFieldUpdater f6856j = AtomicReferenceFieldUpdater.newUpdater(C1513g.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: f */
    public final AbstractC1064q f6857f;

    /* renamed from: g */
    public final AbstractC1797c f6858g;

    /* renamed from: h */
    public Object f6859h;

    /* renamed from: i */
    public final Object f6860i;

    public C1513g(AbstractC1064q abstractC1064q, AbstractC1797c abstractC1797c) {
        super(-1);
        this.f6857f = abstractC1064q;
        this.f6858g = abstractC1797c;
        this.f6859h = AbstractC1507a.f6846c;
        this.f6860i = AbstractC1507a.m3622k(abstractC1797c.mo2561d());
    }

    @Override // p139r5.InterfaceC1798d
    /* renamed from: a */
    public final InterfaceC1798d mo2864a() {
        AbstractC1797c abstractC1797c = this.f6858g;
        if (abstractC1797c != null) {
            return abstractC1797c;
        }
        return null;
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: c */
    public final void mo2847c(Object obj, CancellationException cancellationException) {
        if (obj instanceof AbstractC1055m) {
            throw null;
        }
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return this.f6858g.mo2561d();
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        AbstractC1797c abstractC1797c = this.f6858g;
        InterfaceC1639i interfaceC1639iMo2561d = abstractC1797c.mo2561d();
        Throwable thM3392a = AbstractC1383f.m3392a(obj);
        Object c1052l = thM3392a == null ? obj : new C1052l(thM3392a, false);
        AbstractC1064q abstractC1064q = this.f6857f;
        if (abstractC1064q.mo2901I()) {
            this.f6859h = c1052l;
            this.f5692e = 0;
            abstractC1064q.mo665H(interfaceC1639iMo2561d, this);
            return;
        }
        AbstractC1047j0 abstractC1047j0M2885a = AbstractC1042h1.m2885a();
        if (abstractC1047j0M2885a.f5721e >= 4294967296L) {
            this.f6859h = c1052l;
            this.f5692e = 0;
            abstractC1047j0M2885a.m2893K(this);
            return;
        }
        abstractC1047j0M2885a.m2894M(true);
        try {
            InterfaceC1639i interfaceC1639iMo2561d2 = abstractC1797c.mo2561d();
            Object objM3623l = AbstractC1507a.m3623l(interfaceC1639iMo2561d2, this.f6860i);
            try {
                abstractC1797c.mo2562g(obj);
                while (abstractC1047j0M2885a.m2895O()) {
                }
            } finally {
                AbstractC1507a.m3617f(interfaceC1639iMo2561d2, objM3623l);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: j */
    public final Object mo2852j() {
        Object obj = this.f6859h;
        this.f6859h = AbstractC1507a.f6846c;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f6857f + ", " + AbstractC1074v.m2921n(this.f6858g) + ']';
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: e */
    public final InterfaceC1634d mo2848e() {
        return this;
    }
}
