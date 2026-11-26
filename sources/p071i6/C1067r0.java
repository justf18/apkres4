package p071i6;

import java.util.concurrent.CancellationException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.r0 */
/* loaded from: classes.dex */
public final class C1067r0 extends CancellationException {

    /* renamed from: c */
    public final transient C1081y0 f5749c;

    public C1067r0(String str, Throwable th, C1081y0 c1081y0) {
        super(str);
        this.f5749c = c1081y0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1067r0)) {
            return false;
        }
        C1067r0 c1067r0 = (C1067r0) obj;
        return AbstractC2326h.m5095a(c1067r0.getMessage(), getMessage()) && AbstractC2326h.m5095a(c1067r0.f5749c, this.f5749c) && AbstractC2326h.m5095a(c1067r0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC2326h.m5096b(message);
        int iHashCode = (this.f5749c.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f5749c;
    }
}
