package p081k0;

import p011b1.AbstractC0446o0;
import p011b1.C0448p0;
import p011b1.InterfaceC0421c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k0.c */
/* loaded from: classes.dex */
public abstract class AbstractC1173c implements InterfaceC0421c {

    /* renamed from: d */
    public int f6080d;

    /* renamed from: f */
    public AbstractC1173c f6082f;

    /* renamed from: g */
    public AbstractC1173c f6083g;

    /* renamed from: h */
    public C0448p0 f6084h;

    /* renamed from: i */
    public AbstractC0446o0 f6085i;

    /* renamed from: j */
    public boolean f6086j;

    /* renamed from: k */
    public boolean f6087k;

    /* renamed from: l */
    public boolean f6088l;

    /* renamed from: m */
    public boolean f6089m;

    /* renamed from: n */
    public boolean f6090n;

    /* renamed from: c */
    public final AbstractC1173c f6079c = this;

    /* renamed from: e */
    public int f6081e = -1;

    /* renamed from: c */
    public final void m3059c() {
        if (this.f6090n) {
            throw new IllegalStateException("node attached multiple times");
        }
        if (this.f6085i == null) {
            throw new IllegalStateException("attach invoked on a node without a coordinator");
        }
        this.f6090n = true;
        this.f6088l = true;
    }

    /* renamed from: d */
    public final void m3060d() {
        if (!this.f6090n) {
            throw new IllegalStateException("Cannot detach a node that is not attached");
        }
        if (this.f6088l) {
            throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f6089m) {
            throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.f6090n = false;
    }

    /* renamed from: i */
    public final void m3062i() {
        if (!this.f6090n) {
            throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.f6088l) {
            throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.f6088l = false;
        mo1450e();
        this.f6089m = true;
    }

    /* renamed from: j */
    public final void m3063j() {
        if (!this.f6090n) {
            throw new IllegalStateException("node detached multiple times");
        }
        if (this.f6085i == null) {
            throw new IllegalStateException("detach invoked on a node without a coordinator");
        }
        if (!this.f6089m) {
            throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f6089m = false;
        mo1451g();
    }

    /* renamed from: e */
    public void mo1450e() {
    }

    /* renamed from: g */
    public void mo1451g() {
    }

    /* renamed from: h */
    public void mo3061h() {
    }
}
