package p071i6;

import java.util.concurrent.CancellationException;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.k */
/* loaded from: classes.dex */
public final class C1049k {

    /* renamed from: a */
    public final Object f5725a;

    /* renamed from: b */
    public final C1029d0 f5726b;

    /* renamed from: c */
    public final InterfaceC2210c f5727c;

    /* renamed from: d */
    public final Object f5728d;

    /* renamed from: e */
    public final Throwable f5729e;

    public C1049k(Object obj, C1029d0 c1029d0, InterfaceC2210c interfaceC2210c, Object obj2, Throwable th) {
        this.f5725a = obj;
        this.f5726b = c1029d0;
        this.f5727c = interfaceC2210c;
        this.f5728d = obj2;
        this.f5729e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    /* renamed from: a */
    public static C1049k m2897a(C1049k c1049k, C1029d0 c1029d0, CancellationException cancellationException, int i7) {
        Object obj = c1049k.f5725a;
        if ((i7 & 2) != 0) {
            c1029d0 = c1049k.f5726b;
        }
        C1029d0 c1029d02 = c1029d0;
        InterfaceC2210c interfaceC2210c = c1049k.f5727c;
        Object obj2 = c1049k.f5728d;
        CancellationException cancellationException2 = cancellationException;
        if ((i7 & 16) != 0) {
            cancellationException2 = c1049k.f5729e;
        }
        return new C1049k(obj, c1029d02, interfaceC2210c, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049k)) {
            return false;
        }
        C1049k c1049k = (C1049k) obj;
        return AbstractC2326h.m5095a(this.f5725a, c1049k.f5725a) && AbstractC2326h.m5095a(this.f5726b, c1049k.f5726b) && AbstractC2326h.m5095a(this.f5727c, c1049k.f5727c) && AbstractC2326h.m5095a(this.f5728d, c1049k.f5728d) && AbstractC2326h.m5095a(this.f5729e, c1049k.f5729e);
    }

    public final int hashCode() {
        Object obj = this.f5725a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C1029d0 c1029d0 = this.f5726b;
        int iHashCode2 = (iHashCode + (c1029d0 == null ? 0 : c1029d0.hashCode())) * 31;
        InterfaceC2210c interfaceC2210c = this.f5727c;
        int iHashCode3 = (iHashCode2 + (interfaceC2210c == null ? 0 : interfaceC2210c.hashCode())) * 31;
        Object obj2 = this.f5728d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f5729e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f5725a + ", cancelHandler=" + this.f5726b + ", onCancellation=" + this.f5727c + ", idempotentResume=" + this.f5728d + ", cancelCause=" + this.f5729e + ')';
    }

    public /* synthetic */ C1049k(Object obj, C1029d0 c1029d0, InterfaceC2210c interfaceC2210c, CancellationException cancellationException, int i7) {
        this(obj, (i7 & 2) != 0 ? null : c1029d0, (i7 & 4) != 0 ? null : interfaceC2210c, (Object) null, (i7 & 16) != 0 ? null : cancellationException);
    }
}
