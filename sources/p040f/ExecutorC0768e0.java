package p040f;

import androidx.compose.p008ui.platform.RunnableC0120d0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.e0 */
/* loaded from: classes.dex */
public final class ExecutorC0768e0 implements Executor {

    /* renamed from: c */
    public final Object f4859c = new Object();

    /* renamed from: d */
    public final ArrayDeque f4860d = new ArrayDeque();

    /* renamed from: e */
    public final ExecutorC0770f0 f4861e;

    /* renamed from: f */
    public Runnable f4862f;

    public ExecutorC0768e0(ExecutorC0770f0 executorC0770f0) {
        this.f4861e = executorC0770f0;
    }

    /* renamed from: a */
    public final void m2339a() {
        synchronized (this.f4859c) {
            try {
                Runnable runnable = (Runnable) this.f4860d.poll();
                this.f4862f = runnable;
                if (runnable != null) {
                    this.f4861e.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f4859c) {
            try {
                this.f4860d.add(new RunnableC0120d0(7, this, runnable));
                if (this.f4862f == null) {
                    m2339a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
