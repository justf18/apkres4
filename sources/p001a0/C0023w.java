package p001a0;

import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.w */
/* loaded from: classes.dex */
public final class C0023w {

    /* renamed from: a */
    public int f44a;

    /* renamed from: b */
    public int f45b;

    /* renamed from: c */
    public int f46c;

    /* renamed from: d */
    public Object f47d;

    /* renamed from: a */
    public void m99a(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i9 = this.f46c;
        int i10 = i9 * 2;
        int[] iArr = (int[]) this.f47d;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f47d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i10 >= iArr.length) {
            int[] iArr3 = new int[i9 * 4];
            this.f47d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.f47d;
        iArr4[i10] = i7;
        iArr4[i10 + 1] = i8;
        this.f46c++;
    }

    /* renamed from: b */
    public void m100b(RecyclerView recyclerView, boolean z6) {
        this.f46c = 0;
        int[] iArr = (int[]) this.f47d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC0386p0 abstractC0386p0 = recyclerView.f1891o;
        if (recyclerView.f1889n == null || abstractC0386p0 == null || !abstractC0386p0.f2125i) {
            return;
        }
        if (z6) {
            if (!recyclerView.f1873f.m1239j()) {
                abstractC0386p0.mo1130i(recyclerView.f1889n.getItemCount(), this);
            }
        } else if (!recyclerView.m1153L()) {
            abstractC0386p0.mo1129h(this.f44a, this.f45b, recyclerView.f1878h0, this);
        }
        int i7 = this.f46c;
        if (i7 > abstractC0386p0.f2126j) {
            abstractC0386p0.f2126j = i7;
            abstractC0386p0.f2127k = z6;
            recyclerView.f1869d.m1390k();
        }
    }

    /* renamed from: c */
    public int m101c(int i7) {
        return ((C0024x) this.f47d).f50c[this.f45b + i7];
    }

    /* renamed from: d */
    public Object m102d(int i7) {
        return ((C0024x) this.f47d).f52e[this.f46c + i7];
    }
}
