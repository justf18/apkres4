package p128q1;

import p126q.C1674u;
import p134r.AbstractC1731a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q1.b */
/* loaded from: classes.dex */
public abstract class AbstractC1693b {

    /* renamed from: a */
    public static volatile C1674u f7301a = new C1674u(0);

    /* renamed from: b */
    public static final Object[] f7302b;

    /* renamed from: c */
    public static final float f7303c;

    static {
        Object[] objArr = new Object[0];
        f7302b = objArr;
        f7303c = 1.05f;
        synchronized (objArr) {
            f7301a.m3944d((int) 115.0f, new C1694c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f7301a.m3944d((int) 130.0f, new C1694c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f7301a.m3944d((int) 150.0f, new C1694c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f7301a.m3944d((int) 180.0f, new C1694c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f7301a.m3944d((int) 200.0f, new C1694c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        float f7 = (f7301a.f7235c[0] / 100.0f) - 0.02f;
        f7303c = f7;
        if (f7 <= 1.0f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    /* renamed from: a */
    public static InterfaceC1692a m3966a(float f7) {
        if (f7 < f7303c) {
            return null;
        }
        int i7 = (int) (f7 * 100.0f);
        InterfaceC1692a interfaceC1692a = (InterfaceC1692a) f7301a.m3943c(i7);
        if (interfaceC1692a != null) {
            return interfaceC1692a;
        }
        C1674u c1674u = f7301a;
        int iM4022a = AbstractC1731a.m4022a(c1674u.f7237e, i7, c1674u.f7235c);
        if (iM4022a >= 0) {
            return (InterfaceC1692a) f7301a.f7236d[iM4022a];
        }
        int i8 = -(iM4022a + 1);
        int i9 = i8 - 1;
        if (i9 < 0 || i8 >= f7301a.f7237e) {
            C1694c c1694c = new C1694c(new float[]{1.0f}, new float[]{f7});
            m3967b(f7, c1694c);
            return c1694c;
        }
        float f8 = f7301a.f7235c[i9] / 100.0f;
        float f9 = f7301a.f7235c[i8] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f8 == f9 ? 0.0f : (f7 - f8) / (f9 - f8))) * 1.0f) + 0.0f;
        InterfaceC1692a interfaceC1692a2 = (InterfaceC1692a) f7301a.f7236d[i9];
        InterfaceC1692a interfaceC1692a3 = (InterfaceC1692a) f7301a.f7236d[i8];
        float[] fArr = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        float[] fArr2 = new float[9];
        for (int i10 = 0; i10 < 9; i10++) {
            float f10 = fArr[i10];
            float fMo3816a = interfaceC1692a2.mo3816a(f10);
            fArr2[i10] = ((interfaceC1692a3.mo3816a(f10) - fMo3816a) * fMax) + fMo3816a;
        }
        C1694c c1694c2 = new C1694c(fArr, fArr2);
        m3967b(f7, c1694c2);
        return c1694c2;
    }

    /* renamed from: b */
    public static void m3967b(float f7, C1694c c1694c) {
        synchronized (f7302b) {
            C1674u c1674uClone = f7301a.clone();
            c1674uClone.m3944d((int) (f7 * 100.0f), c1694c);
            f7301a = c1674uClone;
        }
    }
}
