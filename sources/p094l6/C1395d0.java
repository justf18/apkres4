package p094l6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p071i6.C1034f;
import p093l5.C1386i;
import p102m6.AbstractC1459b;
import p102m6.AbstractC1460c;
import p102m6.AbstractC1461d;
import p102m6.C1464g;
import p102m6.InterfaceC1471n;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.d0 */
/* loaded from: classes.dex */
public final class C1395d0 extends AbstractC1459b implements InterfaceC1408p, InterfaceC1396e, InterfaceC1471n {

    /* renamed from: h */
    public static final AtomicReferenceFieldUpdater f6627h = AtomicReferenceFieldUpdater.newUpdater(C1395d0.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: g */
    public int f6628g;

    public C1395d0(Object obj) {
        this._state = obj;
    }

    @Override // p094l6.InterfaceC1398f
    /* renamed from: b */
    public final Object mo662b(Object obj, InterfaceC1634d interfaceC1634d) {
        if (obj == null) {
            obj = AbstractC1460c.f6728b;
        }
        m3396h(null, obj);
        return C1386i.f6605a;
    }

    @Override // p102m6.AbstractC1459b
    /* renamed from: c */
    public final AbstractC1461d mo3393c() {
        return new C1397e0();
    }

    @Override // p102m6.AbstractC1459b
    /* renamed from: d */
    public final AbstractC1461d[] mo3394d() {
        return new C1397e0[2];
    }

    @Override // p102m6.InterfaceC1471n
    /* renamed from: g */
    public final InterfaceC1396e mo3395g(InterfaceC1639i interfaceC1639i, int i7, int i8) {
        return ((((i7 < 0 || i7 >= 2) && i7 != -2) || i8 != 2) && !((i7 == 0 || i7 == -3) && i8 == 1)) ? new C1464g(this, interfaceC1639i, i7, i8) : this;
    }

    @Override // p094l6.InterfaceC1391b0
    public final Object getValue() {
        C0239s c0239s = AbstractC1460c.f6728b;
        Object obj = f6627h.get(this);
        if (obj == c0239s) {
            return null;
        }
        return obj;
    }

    /* renamed from: h */
    public final boolean m3396h(Object obj, Object obj2) {
        int i7;
        AbstractC1461d[] abstractC1461dArr;
        C0239s c0239s;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6627h;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC2326h.m5095a(obj3, obj)) {
                return false;
            }
            if (AbstractC2326h.m5095a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i8 = this.f6628g;
            if ((i8 & 1) != 0) {
                this.f6628g = i8 + 2;
                return true;
            }
            int i9 = i8 + 1;
            this.f6628g = i9;
            AbstractC1461d[] abstractC1461dArr2 = this.f6723c;
            while (true) {
                C1397e0[] c1397e0Arr = (C1397e0[]) abstractC1461dArr2;
                if (c1397e0Arr != null) {
                    for (C1397e0 c1397e0 : c1397e0Arr) {
                        if (c1397e0 != null) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1397e0.f6629a;
                            while (true) {
                                Object obj4 = atomicReferenceFieldUpdater2.get(c1397e0);
                                if (obj4 != null && obj4 != (c0239s = AbstractC1412t.f6681c)) {
                                    C0239s c0239s2 = AbstractC1412t.f6680b;
                                    if (obj4 != c0239s2) {
                                        while (!atomicReferenceFieldUpdater2.compareAndSet(c1397e0, obj4, c0239s2)) {
                                            if (atomicReferenceFieldUpdater2.get(c1397e0) != obj4) {
                                                break;
                                            }
                                        }
                                        ((C1034f) obj4).mo2562g(C1386i.f6605a);
                                        break;
                                    }
                                    while (!atomicReferenceFieldUpdater2.compareAndSet(c1397e0, obj4, c0239s)) {
                                        if (atomicReferenceFieldUpdater2.get(c1397e0) != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i7 = this.f6628g;
                    if (i7 == i9) {
                        this.f6628g = i9 + 1;
                        return true;
                    }
                    abstractC1461dArr = this.f6723c;
                }
                abstractC1461dArr2 = abstractC1461dArr;
                i9 = i7;
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:58:0x00fc, B:59:0x00fd], limit reached: 66 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0093, B:36:0x0096, B:46:0x00b7, B:49:0x00ca, B:50:0x00e4, B:56:0x00f4, B:53:0x00eb, B:55:0x00f1, B:38:0x009c, B:42:0x00a3, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0093, B:36:0x0096, B:46:0x00b7, B:49:0x00ca, B:50:0x00e4, B:56:0x00f4, B:53:0x00eb, B:55:0x00f1, B:38:0x009c, B:42:0x00a3, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0093, B:36:0x0096, B:46:0x00b7, B:49:0x00ca, B:50:0x00e4, B:56:0x00f4, B:53:0x00eb, B:55:0x00f1, B:38:0x009c, B:42:0x00a3, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c9 -> B:28:0x007e). Please report as a decompilation issue!!! */
    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo81i(p094l6.InterfaceC1398f r17, p124p5.InterfaceC1634d r18) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p094l6.C1395d0.mo81i(l6.f, p5.d):java.lang.Object");
    }
}
