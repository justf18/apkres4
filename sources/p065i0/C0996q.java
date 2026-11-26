package p065i0;

import androidx.compose.p008ui.platform.C0104a;
import androidx.compose.p008ui.platform.C0172p0;
import androidx.compose.p008ui.platform.C0175q;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p010b0.C0416h;
import p029d4.C0727d;
import p187z.AbstractC2253n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.q */
/* loaded from: classes.dex */
public final class C0996q {

    /* renamed from: a */
    public final C0175q f5589a;

    /* renamed from: c */
    public boolean f5591c;

    /* renamed from: g */
    public C0727d f5595g;

    /* renamed from: h */
    public C0995p f5596h;

    /* renamed from: b */
    public final AtomicReference f5590b = new AtomicReference(null);

    /* renamed from: d */
    public final C0104a f5592d = new C0104a(4, this);

    /* renamed from: e */
    public final C0172p0 f5593e = new C0172p0(11, this);

    /* renamed from: f */
    public final C0416h f5594f = new C0416h(new C0995p[16]);

    /* renamed from: i */
    public long f5597i = -1;

    public C0996q(C0175q c0175q) {
        this.f5589a = c0175q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final boolean m2792a(C0996q c0996q) {
        boolean z6;
        Set set;
        Set set2;
        synchronized (c0996q.f5594f) {
            z6 = c0996q.f5591c;
        }
        if (z6) {
            return false;
        }
        boolean z7 = false;
        while (true) {
            AtomicReference atomicReference = c0996q.f5590b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                listSubList = null;
                List listSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        AbstractC2253n.m4974p("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        listSubList = list.get(1);
                    } else if (list.size() > 2) {
                        listSubList = list.subList(1, list.size());
                    }
                }
                List list2 = listSubList;
                while (!atomicReference.compareAndSet(obj, list2)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z7;
            }
            synchronized (c0996q.f5594f) {
                C0416h c0416h = c0996q.f5594f;
                int i7 = c0416h.f2331e;
                if (i7 > 0) {
                    Object[] objArr = c0416h.f2329c;
                    int i8 = 0;
                    do {
                        z7 = ((C0995p) objArr[i8]).m2788c(set) || z7;
                        i8++;
                    } while (i8 < i7);
                }
            }
        }
    }
}
