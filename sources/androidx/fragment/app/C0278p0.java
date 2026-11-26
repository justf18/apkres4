package androidx.fragment.app;

import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0310i;
import androidx.lifecycle.InterfaceC0331s0;
import p107n3.C1501d;
import p107n3.C1502e;
import p107n3.InterfaceC1503f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.p0 */
/* loaded from: classes.dex */
public final class C0278p0 implements InterfaceC0310i, InterfaceC1503f, InterfaceC0331s0 {

    /* renamed from: c */
    public final C0329r0 f1642c;

    /* renamed from: d */
    public C0335v f1643d = null;

    /* renamed from: e */
    public C1502e f1644e = null;

    public C0278p0(C0329r0 c0329r0) {
        this.f1642c = c0329r0;
    }

    /* renamed from: a */
    public final void m990a(EnumC0318m enumC0318m) {
        this.f1643d.m1045e(enumC0318m);
    }

    /* renamed from: b */
    public final void m991b() {
        if (this.f1643d == null) {
            this.f1643d = new C0335v(this);
            this.f1644e = new C1502e(this);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0332t
    public final AbstractC0322o getLifecycle() {
        m991b();
        return this.f1643d;
    }

    @Override // p107n3.InterfaceC1503f
    public final C1501d getSavedStateRegistry() {
        m991b();
        return this.f1644e.f6826b;
    }

    @Override // androidx.lifecycle.InterfaceC0331s0
    public final C0329r0 getViewModelStore() {
        m991b();
        return this.f1642c;
    }
}
