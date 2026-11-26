package p127q0;

import androidx.compose.p008ui.platform.C0127e2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.d */
/* loaded from: classes.dex */
public final class C1678d {

    /* renamed from: a */
    public static final float[] f7248a;

    /* renamed from: b */
    public static final float[] f7249b;

    /* renamed from: c */
    public static final C1689o f7250c;

    /* renamed from: d */
    public static final C1684j f7251d;

    /* renamed from: e */
    public static final C1689o f7252e;

    /* renamed from: f */
    public static final C1685k f7253f;

    /* renamed from: g */
    public static final AbstractC1677c[] f7254g;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f7248a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f7249b = fArr2;
        C1690p c1690p = new C1690p(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1690p c1690p2 = new C1690p(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1691q c1691q = AbstractC1683i.f7268d;
        C1689o c1689o = new C1689o("sRGB IEC61966-2.1", fArr, c1691q, c1690p, 0);
        f7250c = c1689o;
        C1689o c1689o2 = new C1689o("sRGB IEC61966-2.1 (Linear)", fArr, c1691q, 1.0d, 0.0f, 1.0f, 1);
        C1689o c1689o3 = new C1689o("scRGB-nl IEC 61966-2-2:2003", fArr, c1691q, null, new C0127e2(3), new C0127e2(4), -0.799f, 2.399f, c1690p, 2);
        C1689o c1689o4 = new C1689o("scRGB IEC 61966-2-2:2003", fArr, c1691q, 1.0d, -0.5f, 7.499f, 3);
        C1689o c1689o5 = new C1689o("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c1691q, new C1690p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        C1689o c1689o6 = new C1689o("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c1691q, new C1690p(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        C1689o c1689o7 = new C1689o("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C1691q(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        C1689o c1689o8 = new C1689o("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c1691q, c1690p, 7);
        C1689o c1689o9 = new C1689o("NTSC (1953)", fArr2, AbstractC1683i.f7265a, new C1690p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        C1689o c1689o10 = new C1689o("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c1691q, new C1690p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        C1689o c1689o11 = new C1689o("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c1691q, 2.2d, 0.0f, 1.0f, 10);
        C1689o c1689o12 = new C1689o("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC1683i.f7266b, new C1690p(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        C1691q c1691q2 = AbstractC1683i.f7267c;
        C1689o c1689o13 = new C1689o("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c1691q2, 1.0d, -65504.0f, 65504.0f, 12);
        C1689o c1689o14 = new C1689o("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c1691q2, 1.0d, -65504.0f, 65504.0f, 13);
        C1684j c1684j = new C1684j(14, 1, AbstractC1676b.f7241b, "Generic XYZ");
        long j7 = AbstractC1676b.f7242c;
        C1684j c1684j2 = new C1684j(15, 0, j7, "Generic L*a*b*");
        f7251d = c1684j2;
        C1689o c1689o15 = new C1689o("None", fArr, c1691q, c1690p2, 16);
        f7252e = c1689o15;
        C1685k c1685k = new C1685k(17, "Oklab", j7);
        f7253f = c1685k;
        f7254g = new AbstractC1677c[]{c1689o, c1689o2, c1689o3, c1689o4, c1689o5, c1689o6, c1689o7, c1689o8, c1689o9, c1689o10, c1689o11, c1689o12, c1689o13, c1689o14, c1684j, c1684j2, c1689o15, c1685k};
    }
}
