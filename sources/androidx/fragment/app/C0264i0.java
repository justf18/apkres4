package androidx.fragment.app;

import androidx.lifecycle.AbstractC0321n0;
import java.util.HashMap;
import java.util.Iterator;
import p015b5.C0525f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.i0 */
/* loaded from: classes.dex */
public final class C0264i0 extends AbstractC0321n0 {

    /* renamed from: j */
    public static final C0525f f1578j = new C0525f(7);

    /* renamed from: g */
    public final boolean f1582g;

    /* renamed from: d */
    public final HashMap f1579d = new HashMap();

    /* renamed from: e */
    public final HashMap f1580e = new HashMap();

    /* renamed from: f */
    public final HashMap f1581f = new HashMap();

    /* renamed from: h */
    public boolean f1583h = false;

    /* renamed from: i */
    public boolean f1584i = false;

    public C0264i0(boolean z6) {
        this.f1582g = z6;
    }

    @Override // androidx.lifecycle.AbstractC0321n0
    /* renamed from: b */
    public final void mo959b() {
        if (AbstractC0258f0.m910z(3)) {
            toString();
        }
        this.f1583h = true;
    }

    /* renamed from: c */
    public final void m960c(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (this.f1584i || this.f1579d.remove(abstractComponentCallbacksC0279q.f1668g) == null || !AbstractC0258f0.m910z(2)) {
            return;
        }
        abstractComponentCallbacksC0279q.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0264i0.class == obj.getClass()) {
            C0264i0 c0264i0 = (C0264i0) obj;
            if (this.f1579d.equals(c0264i0.f1579d) && this.f1580e.equals(c0264i0.f1580e) && this.f1581f.equals(c0264i0.f1581f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1581f.hashCode() + ((this.f1580e.hashCode() + (this.f1579d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f1579d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f1580e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f1581f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
