package p102m6;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.l */
/* loaded from: classes.dex */
public final class C1469l extends CancellationException {

    /* renamed from: c */
    public final /* synthetic */ int f6752c = 1;

    public /* synthetic */ C1469l(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f6752c) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    public C1469l() {
        super("The coroutine scope left the composition");
    }
}
