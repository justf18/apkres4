package p025d0;

import java.util.Iterator;
import java.util.Map;
import p101m5.AbstractC1441g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.j */
/* loaded from: classes.dex */
public final class C0680j extends AbstractC1441g {

    /* renamed from: c */
    public final /* synthetic */ int f4313c;

    /* renamed from: d */
    public final C0673c f4314d;

    public /* synthetic */ C0680j(C0673c c0673c, int i7) {
        this.f4313c = i7;
        this.f4314d = c0673c;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        switch (this.f4313c) {
            case 0:
                C0673c c0673c = this.f4314d;
                c0673c.getClass();
                return c0673c.f4301d;
            default:
                C0673c c0673c2 = this.f4314d;
                c0673c2.getClass();
                return c0673c2.f4301d;
        }
    }

    @Override // p101m5.AbstractC1435a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f4313c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C0673c c0673c = this.f4314d;
                Object obj2 = c0673c.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c0673c.containsKey(entry.getKey());
            default:
                return this.f4314d.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4313c) {
            case 0:
                C0684n c0684n = this.f4314d.f4300c;
                AbstractC0685o[] abstractC0685oArr = new AbstractC0685o[8];
                for (int i7 = 0; i7 < 8; i7++) {
                    abstractC0685oArr[i7] = new C0686p(0);
                }
                return new C0681k(c0684n, abstractC0685oArr);
            default:
                C0684n c0684n2 = this.f4314d.f4300c;
                AbstractC0685o[] abstractC0685oArr2 = new AbstractC0685o[8];
                for (int i8 = 0; i8 < 8; i8++) {
                    abstractC0685oArr2[i8] = new C0686p(1);
                }
                return new C0681k(c0684n2, abstractC0685oArr2);
        }
    }
}
