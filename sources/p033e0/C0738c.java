package p033e0;

import androidx.compose.p008ui.platform.C0140h0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;
import p055g6.C0880e;
import p055g6.C0881f;
import p055g6.C0887l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e0.c */
/* loaded from: classes.dex */
public final class C0738c implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final /* synthetic */ int f4743c;

    /* renamed from: d */
    public int f4744d;

    /* renamed from: e */
    public Object f4745e;

    /* renamed from: f */
    public final Object f4746f;

    public C0738c(Object obj, Map map) {
        this.f4743c = 0;
        this.f4745e = obj;
        this.f4746f = map;
    }

    /* renamed from: a */
    public void m2311a() {
        boolean z6;
        Object next;
        Iterator it = (Iterator) this.f4746f;
        do {
            z6 = false;
            if (!it.hasNext()) {
                this.f4744d = 0;
                return;
            } else {
                next = it.next();
                if (next == null) {
                    z6 = true;
                }
            }
        } while (z6);
        this.f4745e = next;
        this.f4744d = 1;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, y5.c] */
    /* renamed from: b */
    public void m2312b() {
        Object objInvoke;
        C0881f c0881f = (C0881f) this.f4746f;
        if (this.f4744d == -2) {
            objInvoke = ((C0140h0) c0881f.f5307b).f786d;
        } else {
            ?? r02 = c0881f.f5308c;
            Object obj = this.f4745e;
            AbstractC2326h.m5096b(obj);
            objInvoke = r02.invoke(obj);
        }
        this.f4745e = objInvoke;
        this.f4744d = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4743c) {
            case 0:
                if (this.f4744d < ((Map) this.f4746f).size()) {
                }
                break;
            case 1:
                if (this.f4744d == -1) {
                    m2311a();
                }
                if (this.f4744d == 1) {
                }
                break;
            default:
                if (this.f4744d < 0) {
                    m2312b();
                }
                if (this.f4744d == 1) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4743c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f4745e;
                this.f4744d++;
                Object obj2 = ((Map) this.f4746f).get(obj);
                if (obj2 != null) {
                    this.f4745e = ((C0736a) obj2).f4738b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                if (this.f4744d == -1) {
                    m2311a();
                }
                if (this.f4744d == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f4745e;
                this.f4745e = null;
                this.f4744d = -1;
                return obj3;
            default:
                if (this.f4744d < 0) {
                    m2312b();
                }
                if (this.f4744d == 0) {
                    throw new NoSuchElementException();
                }
                Object obj4 = this.f4745e;
                AbstractC2326h.m5097c("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj4);
                this.f4744d = -1;
                return obj4;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4743c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0738c(C0880e c0880e) {
        this.f4743c = 1;
        this.f4746f = new C0887l((C0881f) c0880e.f5305b);
        this.f4744d = -1;
    }

    public C0738c(C0881f c0881f) {
        this.f4743c = 2;
        this.f4746f = c0881f;
        this.f4744d = -2;
    }
}
