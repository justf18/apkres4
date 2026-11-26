package p095m;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m.b */
/* loaded from: classes.dex */
public final class ThreadFactoryC1420b implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f6699a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f6699a.getAndIncrement());
        return thread;
    }
}
