package p126q;

import java.util.Arrays;
import p101m5.AbstractC1444j;
import p134r.AbstractC1731a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.u */
/* loaded from: classes.dex */
public final class C1674u implements Cloneable {

    /* renamed from: c */
    public /* synthetic */ int[] f7235c;

    /* renamed from: d */
    public /* synthetic */ Object[] f7236d;

    /* renamed from: e */
    public /* synthetic */ int f7237e;

    public C1674u(int i7) {
        int i8;
        int i9 = 4;
        while (true) {
            i8 = 40;
            if (i9 >= 32) {
                break;
            }
            int i10 = (1 << i9) - 12;
            if (40 <= i10) {
                i8 = i10;
                break;
            }
            i9++;
        }
        int i11 = i8 / 4;
        this.f7235c = new int[i11];
        this.f7236d = new Object[i11];
    }

    /* renamed from: a */
    public final void m3941a(int i7, Object obj) {
        int i8 = this.f7237e;
        if (i8 != 0 && i7 <= this.f7235c[i8 - 1]) {
            m3944d(i7, obj);
            return;
        }
        if (i8 >= this.f7235c.length) {
            int i9 = (i8 + 1) * 4;
            int i10 = 4;
            while (true) {
                if (i10 >= 32) {
                    break;
                }
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
                i10++;
            }
            int i12 = i9 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f7235c, i12);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f7235c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7236d, i12);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7236d = objArrCopyOf;
        }
        this.f7235c[i8] = i7;
        this.f7236d[i8] = obj;
        this.f7237e = i8 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1674u clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>", objClone);
        C1674u c1674u = (C1674u) objClone;
        c1674u.f7235c = (int[]) this.f7235c.clone();
        c1674u.f7236d = (Object[]) this.f7236d.clone();
        return c1674u;
    }

    /* renamed from: c */
    public final Object m3943c(int i7) {
        Object obj;
        int iM4022a = AbstractC1731a.m4022a(this.f7237e, i7, this.f7235c);
        if (iM4022a < 0 || (obj = this.f7236d[iM4022a]) == AbstractC1664k.f7200b) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public final void m3944d(int i7, Object obj) {
        int iM4022a = AbstractC1731a.m4022a(this.f7237e, i7, this.f7235c);
        if (iM4022a >= 0) {
            this.f7236d[iM4022a] = obj;
            return;
        }
        int i8 = ~iM4022a;
        int i9 = this.f7237e;
        if (i8 < i9) {
            Object[] objArr = this.f7236d;
            if (objArr[i8] == AbstractC1664k.f7200b) {
                this.f7235c[i8] = i7;
                objArr[i8] = obj;
                return;
            }
        }
        if (i9 >= this.f7235c.length) {
            int i10 = (i9 + 1) * 4;
            int i11 = 4;
            while (true) {
                if (i11 >= 32) {
                    break;
                }
                int i12 = (1 << i11) - 12;
                if (i10 <= i12) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            int i13 = i10 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f7235c, i13);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f7235c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7236d, i13);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7236d = objArrCopyOf;
        }
        int i14 = this.f7237e;
        if (i14 - i8 != 0) {
            int[] iArr = this.f7235c;
            int i15 = i8 + 1;
            AbstractC1444j.m3472X(i15, i8, i14, iArr, iArr);
            Object[] objArr2 = this.f7236d;
            AbstractC1444j.m3473Y(objArr2, objArr2, i15, i8, this.f7237e);
        }
        this.f7235c[i8] = i7;
        this.f7236d[i8] = obj;
        this.f7237e++;
    }

    public final String toString() {
        int i7 = this.f7237e;
        if (i7 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i7 * 28);
        sb.append('{');
        int i8 = this.f7237e;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(this.f7235c[i9]);
            sb.append('=');
            Object obj = this.f7236d[i9];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC2326h.m5098d("buffer.toString()", string);
        return string;
    }
}
