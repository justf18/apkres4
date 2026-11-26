package p140r6;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.d */
/* loaded from: classes.dex */
public final class C1808d extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C1814g c1814gM4129a;
        while (true) {
            try {
                C1814g.Companion.getClass();
                reentrantLock = C1814g.lock;
                reentrantLock.lock();
                try {
                    c1814gM4129a = C1806c.m4129a();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
            }
            if (c1814gM4129a == C1814g.head) {
                C1814g.head = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (c1814gM4129a != null) {
                    c1814gM4129a.timedOut();
                }
            }
        }
    }
}
