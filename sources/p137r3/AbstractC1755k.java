package p137r3;

import p048g.AbstractC0836a;
import p090l2.C1356f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.k */
/* loaded from: classes.dex */
public abstract class AbstractC1755k extends AbstractC1754j {

    /* renamed from: a */
    public C1356f[] f7493a;

    /* renamed from: b */
    public String f7494b;

    /* renamed from: c */
    public int f7495c;

    public AbstractC1755k() {
        this.f7493a = null;
        this.f7495c = 0;
    }

    public C1356f[] getPathData() {
        return this.f7493a;
    }

    public String getPathName() {
        return this.f7494b;
    }

    public void setPathData(C1356f[] c1356fArr) {
        C1356f[] c1356fArr2 = this.f7493a;
        boolean z6 = false;
        if (c1356fArr2 != null && c1356fArr != null && c1356fArr2.length == c1356fArr.length) {
            int i7 = 0;
            while (true) {
                if (i7 >= c1356fArr2.length) {
                    z6 = true;
                    break;
                }
                C1356f c1356f = c1356fArr2[i7];
                char c7 = c1356f.f6534a;
                C1356f c1356f2 = c1356fArr[i7];
                if (c7 != c1356f2.f6534a || c1356f.f6535b.length != c1356f2.f6535b.length) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        if (!z6) {
            this.f7493a = AbstractC0836a.m2457A(c1356fArr);
            return;
        }
        C1356f[] c1356fArr3 = this.f7493a;
        for (int i8 = 0; i8 < c1356fArr.length; i8++) {
            c1356fArr3[i8].f6534a = c1356fArr[i8].f6534a;
            int i9 = 0;
            while (true) {
                float[] fArr = c1356fArr[i8].f6535b;
                if (i9 < fArr.length) {
                    c1356fArr3[i8].f6535b[i9] = fArr[i9];
                    i9++;
                }
            }
        }
    }

    public AbstractC1755k(AbstractC1755k abstractC1755k) {
        this.f7493a = null;
        this.f7495c = 0;
        this.f7494b = abstractC1755k.f7494b;
        this.f7493a = AbstractC0836a.m2457A(abstractC1755k.f7493a);
    }
}
