package p113o1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o1.c */
/* loaded from: classes.dex */
public abstract class AbstractC1541c {

    /* renamed from: a */
    public static final float f6925a;

    /* renamed from: b */
    public static final float f6926b;

    /* renamed from: c */
    public static final float f6927c;

    static {
        m3672a(0.0f);
        m3672a(0.5f);
        f6925a = 0.5f;
        m3672a(-1.0f);
        f6926b = -1.0f;
        m3672a(1.0f);
        f6927c = 1.0f;
    }

    /* renamed from: a */
    public static void m3672a(float f7) {
        if ((0.0f > f7 || f7 > 1.0f) && f7 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
