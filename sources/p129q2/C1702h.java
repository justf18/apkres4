package p129q2;

import android.os.Process;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.h */
/* loaded from: classes.dex */
public final class C1702h extends Thread {

    /* renamed from: c */
    public final int f7325c;

    public C1702h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f7325c = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(this.f7325c);
        super.run();
    }
}
