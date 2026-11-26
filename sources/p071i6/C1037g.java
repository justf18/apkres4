package p071i6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.g */
/* loaded from: classes.dex */
public final class C1037g extends C1052l {

    /* renamed from: c */
    public static final AtomicIntegerFieldUpdater f5710c = AtomicIntegerFieldUpdater.newUpdater(C1037g.class, "_resumed");
    private volatile int _resumed;

    public C1037g(C1034f c1034f, Throwable th, boolean z6) {
        if (th == null) {
            th = new CancellationException("Continuation " + c1034f + " was cancelled normally");
        }
        super(th, z6);
        this._resumed = 0;
    }
}
