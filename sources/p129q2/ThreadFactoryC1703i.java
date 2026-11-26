package p129q2;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.i */
/* loaded from: classes.dex */
public final class ThreadFactoryC1703i implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C1702h(runnable);
    }
}
