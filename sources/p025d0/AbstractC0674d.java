package p025d0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.d */
/* loaded from: classes.dex */
public abstract class AbstractC0674d implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final AbstractC0685o[] f4302c;

    /* renamed from: d */
    public int f4303d;

    /* renamed from: e */
    public boolean f4304e = true;

    public AbstractC0674d(C0684n c0684n, AbstractC0685o[] abstractC0685oArr) {
        this.f4302c = abstractC0685oArr;
        abstractC0685oArr[0].m2219a(c0684n.f4322d, Integer.bitCount(c0684n.f4319a) * 2, 0);
        this.f4303d = 0;
        m2187a();
    }

    /* renamed from: a */
    public final void m2187a() {
        int i7 = this.f4303d;
        AbstractC0685o[] abstractC0685oArr = this.f4302c;
        AbstractC0685o abstractC0685o = abstractC0685oArr[i7];
        if (abstractC0685o.f4325e < abstractC0685o.f4324d) {
            return;
        }
        while (-1 < i7) {
            int iM2188b = m2188b(i7);
            if (iM2188b == -1) {
                AbstractC0685o abstractC0685o2 = abstractC0685oArr[i7];
                int i8 = abstractC0685o2.f4325e;
                Object[] objArr = abstractC0685o2.f4323c;
                if (i8 < objArr.length) {
                    int length = objArr.length;
                    abstractC0685o2.f4325e = i8 + 1;
                    iM2188b = m2188b(i7);
                }
            }
            if (iM2188b != -1) {
                this.f4303d = iM2188b;
                return;
            }
            if (i7 > 0) {
                AbstractC0685o abstractC0685o3 = abstractC0685oArr[i7 - 1];
                int i9 = abstractC0685o3.f4325e;
                int length2 = abstractC0685o3.f4323c.length;
                abstractC0685o3.f4325e = i9 + 1;
            }
            abstractC0685oArr[i7].m2219a(C0684n.f4318e.f4322d, 0, 0);
            i7--;
        }
        this.f4304e = false;
    }

    /* renamed from: b */
    public final int m2188b(int i7) {
        AbstractC0685o[] abstractC0685oArr = this.f4302c;
        AbstractC0685o abstractC0685o = abstractC0685oArr[i7];
        int i8 = abstractC0685o.f4325e;
        if (i8 < abstractC0685o.f4324d) {
            return i7;
        }
        Object[] objArr = abstractC0685o.f4323c;
        if (i8 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i8];
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>", obj);
        C0684n c0684n = (C0684n) obj;
        if (i7 == 6) {
            AbstractC0685o abstractC0685o2 = abstractC0685oArr[i7 + 1];
            Object[] objArr2 = c0684n.f4322d;
            abstractC0685o2.m2219a(objArr2, objArr2.length, 0);
        } else {
            abstractC0685oArr[i7 + 1].m2219a(c0684n.f4322d, Integer.bitCount(c0684n.f4319a) * 2, 0);
        }
        return m2188b(i7 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4304e;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f4304e) {
            throw new NoSuchElementException();
        }
        Object next = this.f4302c[this.f4303d].next();
        m2187a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
