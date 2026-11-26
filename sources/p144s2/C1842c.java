package p144s2;

import p164v1.C2025b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s2.c */
/* loaded from: classes.dex */
public class C1842c {

    /* renamed from: a */
    public final Object[] f7766a;

    /* renamed from: b */
    public int f7767b;

    public C1842c(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f7766a = new Object[i7];
    }

    /* renamed from: a */
    public Object mo4192a() {
        int i7 = this.f7767b;
        if (i7 <= 0) {
            return null;
        }
        int i8 = i7 - 1;
        Object[] objArr = this.f7766a;
        Object obj = objArr[i8];
        objArr[i8] = null;
        this.f7767b = i7 - 1;
        return obj;
    }

    /* renamed from: b */
    public void m4193b(C2025b c2025b) {
        int i7 = this.f7767b;
        Object[] objArr = this.f7766a;
        if (i7 < objArr.length) {
            objArr[i7] = c2025b;
            this.f7767b = i7 + 1;
        }
    }

    /* renamed from: c */
    public boolean mo4194c(Object obj) {
        int i7 = 0;
        while (true) {
            int i8 = this.f7767b;
            Object[] objArr = this.f7766a;
            if (i7 >= i8) {
                if (i8 >= objArr.length) {
                    return false;
                }
                objArr[i8] = obj;
                this.f7767b = i8 + 1;
                return true;
            }
            if (objArr[i7] == obj) {
                throw new IllegalStateException("Already in the pool!");
            }
            i7++;
        }
    }

    public C1842c() {
        this.f7766a = new Object[256];
    }
}
