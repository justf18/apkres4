package p140r6;

import java.util.concurrent.TimeUnit;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.c */
/* loaded from: classes.dex */
public final class C1806c {
    /* renamed from: a */
    public static C1814g m4129a() throws InterruptedException {
        C1814g c1814g = C1814g.head;
        AbstractC2326h.m5096b(c1814g);
        C1814g c1814g2 = c1814g.next;
        if (c1814g2 == null) {
            long jNanoTime = System.nanoTime();
            C1814g.condition.await(C1814g.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            C1814g c1814g3 = C1814g.head;
            AbstractC2326h.m5096b(c1814g3);
            if (c1814g3.next != null || System.nanoTime() - jNanoTime < C1814g.IDLE_TIMEOUT_NANOS) {
                return null;
            }
            return C1814g.head;
        }
        long jAccess$remainingNanos = C1814g.access$remainingNanos(c1814g2, System.nanoTime());
        if (jAccess$remainingNanos > 0) {
            C1814g.condition.await(jAccess$remainingNanos, TimeUnit.NANOSECONDS);
            return null;
        }
        C1814g c1814g4 = C1814g.head;
        AbstractC2326h.m5096b(c1814g4);
        c1814g4.next = c1814g2.next;
        c1814g2.next = null;
        return c1814g2;
    }
}
