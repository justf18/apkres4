package p025d0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import p000a.AbstractC0000a;
import p049g0.C0840d;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.e */
/* loaded from: classes.dex */
public class C0675e extends AbstractC0674d {

    /* renamed from: f */
    public final C0840d f4305f;

    /* renamed from: g */
    public Object f4306g;

    /* renamed from: h */
    public boolean f4307h;

    /* renamed from: i */
    public int f4308i;

    public C0675e(C0840d c0840d, AbstractC0685o[] abstractC0685oArr) {
        super(c0840d.f5201d, abstractC0685oArr);
        this.f4305f = c0840d;
        this.f4308i = c0840d.f5203f;
    }

    /* renamed from: c */
    public final void m2189c(int i7, C0684n c0684n, Object obj, int i8) {
        int i9 = i8 * 5;
        AbstractC0685o[] abstractC0685oArr = this.f4302c;
        if (i9 <= 30) {
            int iM7Q = 1 << AbstractC0000a.m7Q(i7, i9);
            if (c0684n.m2203h(iM7Q)) {
                abstractC0685oArr[i8].m2219a(c0684n.f4322d, Integer.bitCount(c0684n.f4319a) * 2, c0684n.m2201f(iM7Q));
                this.f4303d = i8;
                return;
            } else {
                int iM2214t = c0684n.m2214t(iM7Q);
                C0684n c0684nM2213s = c0684n.m2213s(iM2214t);
                abstractC0685oArr[i8].m2219a(c0684n.f4322d, Integer.bitCount(c0684n.f4319a) * 2, iM2214t);
                m2189c(i7, c0684nM2213s, obj, i8 + 1);
                return;
            }
        }
        AbstractC0685o abstractC0685o = abstractC0685oArr[i8];
        Object[] objArr = c0684n.f4322d;
        abstractC0685o.m2219a(objArr, objArr.length, 0);
        while (true) {
            AbstractC0685o abstractC0685o2 = abstractC0685oArr[i8];
            if (AbstractC2326h.m5095a(abstractC0685o2.f4323c[abstractC0685o2.f4325e], obj)) {
                this.f4303d = i8;
                return;
            } else {
                abstractC0685oArr[i8].f4325e += 2;
            }
        }
    }

    @Override // p025d0.AbstractC0674d, java.util.Iterator
    public final Object next() {
        if (this.f4305f.f5203f != this.f4308i) {
            throw new ConcurrentModificationException();
        }
        if (!this.f4304e) {
            throw new NoSuchElementException();
        }
        AbstractC0685o abstractC0685o = this.f4302c[this.f4303d];
        this.f4306g = abstractC0685o.f4323c[abstractC0685o.f4325e];
        this.f4307h = true;
        return super.next();
    }

    @Override // p025d0.AbstractC0674d, java.util.Iterator
    public final void remove() {
        if (!this.f4307h) {
            throw new IllegalStateException();
        }
        boolean z6 = this.f4304e;
        C0840d c0840d = this.f4305f;
        if (!z6) {
            AbstractC2334p.m5109c(c0840d).remove(this.f4306g);
        } else {
            if (!z6) {
                throw new NoSuchElementException();
            }
            AbstractC0685o abstractC0685o = this.f4302c[this.f4303d];
            Object obj = abstractC0685o.f4323c[abstractC0685o.f4325e];
            AbstractC2334p.m5109c(c0840d).remove(this.f4306g);
            m2189c(obj != null ? obj.hashCode() : 0, c0840d.f5201d, obj, 0);
        }
        this.f4306g = null;
        this.f4307h = false;
        this.f4308i = c0840d.f5203f;
    }
}
