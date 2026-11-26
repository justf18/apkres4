package p086k6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p071i6.AbstractC1074v;
import p071i6.C1034f;
import p071i6.InterfaceC1027c1;
import p071i6.InterfaceC1031e;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1521o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.d */
/* loaded from: classes.dex */
public abstract class AbstractC1205d {

    /* renamed from: a */
    public static final C1211j f6172a = new C1211j(-1, null, null, 0);

    /* renamed from: b */
    public static final int f6173b = AbstractC1507a.m3621j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* renamed from: c */
    public static final int f6174c = AbstractC1507a.m3621j(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* renamed from: d */
    public static final C0239s f6175d = new C0239s("BUFFERED", 1);

    /* renamed from: e */
    public static final C0239s f6176e = new C0239s("SHOULD_BUFFER", 1);

    /* renamed from: f */
    public static final C0239s f6177f = new C0239s("S_RESUMING_BY_RCV", 1);

    /* renamed from: g */
    public static final C0239s f6178g = new C0239s("RESUMING_BY_EB", 1);

    /* renamed from: h */
    public static final C0239s f6179h = new C0239s("POISONED", 1);

    /* renamed from: i */
    public static final C0239s f6180i = new C0239s("DONE_RCV", 1);

    /* renamed from: j */
    public static final C0239s f6181j = new C0239s("INTERRUPTED_SEND", 1);

    /* renamed from: k */
    public static final C0239s f6182k = new C0239s("INTERRUPTED_RCV", 1);

    /* renamed from: l */
    public static final C0239s f6183l = new C0239s("CHANNEL_CLOSED", 1);

    /* renamed from: m */
    public static final C0239s f6184m = new C0239s("SUSPEND", 1);

    /* renamed from: n */
    public static final C0239s f6185n = new C0239s("SUSPEND_NO_WAITER", 1);

    /* renamed from: o */
    public static final C0239s f6186o = new C0239s("FAILED", 1);

    /* renamed from: p */
    public static final C0239s f6187p = new C0239s("NO_RECEIVE_RESULT", 1);

    /* renamed from: q */
    public static final C0239s f6188q = new C0239s("CLOSE_HANDLER_CLOSED", 1);

    /* renamed from: r */
    public static final C0239s f6189r = new C0239s("CLOSE_HANDLER_INVOKED", 1);

    /* renamed from: s */
    public static final C0239s f6190s = new C0239s("NO_CLOSE_CAUSE", 1);

    /* renamed from: a */
    public static final boolean m3119a(InterfaceC1031e interfaceC1031e, Object obj, AbstractC1521o abstractC1521o) {
        C1034f c1034f = (C1034f) interfaceC1031e;
        c1034f.getClass();
        C0239s c0239s = AbstractC1074v.f5752a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1034f.f5704i;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(c1034f);
            if (!(obj2 instanceof InterfaceC1027c1)) {
                c0239s = null;
                break;
            }
            Object objM2862A = C1034f.m2862A((InterfaceC1027c1) obj2, obj, c1034f.f5692e, abstractC1521o);
            while (!atomicReferenceFieldUpdater.compareAndSet(c1034f, obj2, objM2862A)) {
                if (atomicReferenceFieldUpdater.get(c1034f) != obj2) {
                    break;
                }
            }
            if (!c1034f.m2877v()) {
                c1034f.m2870o();
            }
        }
        if (c0239s == null) {
            return false;
        }
        c1034f.m2871p(c1034f.f5692e);
        return true;
    }
}
