package p102m6;

import java.util.concurrent.CancellationException;
import p094l6.C1392c;
import p094l6.InterfaceC1398f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.a */
/* loaded from: classes.dex */
public final class C1458a extends CancellationException {

    /* renamed from: c */
    public final transient InterfaceC1398f f6722c;

    public C1458a(C1392c c1392c) {
        super("Flow was aborted, no more elements needed");
        this.f6722c = c1392c;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
