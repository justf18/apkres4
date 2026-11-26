package p071i6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.l */
/* loaded from: classes.dex */
public class C1052l {

    /* renamed from: b */
    public static final AtomicIntegerFieldUpdater f5731b = AtomicIntegerFieldUpdater.newUpdater(C1052l.class, "_handled");
    private volatile int _handled;

    /* renamed from: a */
    public final Throwable f5732a;

    public C1052l(Throwable th, boolean z6) {
        this.f5732a = th;
        this._handled = z6 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f5732a + ']';
    }
}
