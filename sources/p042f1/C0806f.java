package p042f1;

import androidx.compose.p008ui.platform.AbstractC0148j0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import p007a6.InterfaceC0051a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f1.f */
/* loaded from: classes.dex */
public final class C0806f implements Iterable, InterfaceC0051a {

    /* renamed from: c */
    public final LinkedHashMap f5080c = new LinkedHashMap();

    /* renamed from: d */
    public boolean f5081d;

    /* renamed from: e */
    public boolean f5082e;

    /* renamed from: a */
    public final Object m2421a(C0816p c0816p) {
        Object obj = this.f5080c.get(c0816p);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c0816p + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0806f)) {
            return false;
        }
        C0806f c0806f = (C0806f) obj;
        return AbstractC2326h.m5095a(this.f5080c, c0806f.f5080c) && this.f5081d == c0806f.f5081d && this.f5082e == c0806f.f5082e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5082e) + ((Boolean.hashCode(this.f5081d) + (this.f5080c.hashCode() * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f5080c.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f5081d) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (this.f5082e) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f5080c.entrySet()) {
            C0816p c0816p = (C0816p) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c0816p.f5132a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC0148j0.m461j(this) + "{ " + ((Object) sb) + " }";
    }
}
