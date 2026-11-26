package p147s6;

import java.io.EOFException;
import p063h6.AbstractC0967a;
import p140r6.C1820k;
import p140r6.C1835z;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s6.a */
/* loaded from: classes.dex */
public abstract class AbstractC1849a {

    /* renamed from: a */
    public static final byte[] f7781a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC0967a.f5515a);
        AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
        f7781a = bytes;
    }

    /* renamed from: a */
    public static final boolean m4204a(C1835z c1835z, int i7, byte[] bArr, int i8) {
        int i9 = c1835z.f7758c;
        byte[] bArr2 = c1835z.f7756a;
        for (int i10 = 1; i10 < i8; i10++) {
            if (i7 == i9) {
                c1835z = c1835z.f7761f;
                AbstractC2326h.m5096b(c1835z);
                bArr2 = c1835z.f7756a;
                i7 = c1835z.f7757b;
                i9 = c1835z.f7758c;
            }
            if (bArr2[i7] != bArr[i10]) {
                return false;
            }
            i7++;
        }
        return true;
    }

    /* renamed from: b */
    public static final String m4205b(C1820k c1820k, long j7) throws EOFException {
        if (j7 > 0) {
            long j8 = j7 - 1;
            if (c1820k.m4161i(j8) == 13) {
                String strM4177y = c1820k.m4177y(j8, AbstractC0967a.f5515a);
                c1820k.skip(2L);
                return strM4177y;
            }
        }
        String strM4177y2 = c1820k.m4177y(j7, AbstractC0967a.f5515a);
        c1820k.skip(1L);
        return strM4177y2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        return r9;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int m4206c(p140r6.C1820k r16, p140r6.C1831v r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p147s6.AbstractC1849a.m4206c(r6.k, r6.v, boolean):int");
    }
}
