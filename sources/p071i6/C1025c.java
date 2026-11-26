package p071i6;

import java.util.concurrent.locks.LockSupport;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.c */
/* loaded from: classes.dex */
public final class C1025c extends AbstractC1019a {

    /* renamed from: f */
    public final Thread f5697f;

    /* renamed from: g */
    public final AbstractC1047j0 f5698g;

    public C1025c(InterfaceC1639i interfaceC1639i, Thread thread, AbstractC1047j0 abstractC1047j0) {
        super(interfaceC1639i, true);
        this.f5697f = thread;
        this.f5698g = abstractC1047j0;
    }

    @Override // p071i6.C1081y0
    /* renamed from: k */
    public final void mo2858k(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f5697f;
        if (AbstractC2326h.m5095a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
