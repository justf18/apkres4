package p110n6;

import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.f */
/* loaded from: classes.dex */
public final class C1512f extends RuntimeException {

    /* renamed from: c */
    public final transient InterfaceC1639i f6855c;

    public C1512f(InterfaceC1639i interfaceC1639i) {
        this.f6855c = interfaceC1639i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f6855c.toString();
    }
}
