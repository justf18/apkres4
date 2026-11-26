package p012b2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.w */
/* loaded from: classes.dex */
public final class EnumC0498w {

    /* renamed from: c */
    public static final EnumC0498w f2775c;

    /* renamed from: d */
    public static final EnumC0498w f2776d;

    /* renamed from: e */
    public static final EnumC0498w f2777e;

    /* renamed from: f */
    public static final EnumC0498w f2778f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC0498w[] f2779g;

    static {
        EnumC0498w enumC0498w = new EnumC0498w("UNDEFINED", 0);
        f2775c = enumC0498w;
        EnumC0498w enumC0498w2 = new EnumC0498w("SETUP", 1);
        f2776d = enumC0498w2;
        EnumC0498w enumC0498w3 = new EnumC0498w("MOVING", 2);
        f2777e = enumC0498w3;
        EnumC0498w enumC0498w4 = new EnumC0498w("FINISHED", 3);
        f2778f = enumC0498w4;
        f2779g = new EnumC0498w[]{enumC0498w, enumC0498w2, enumC0498w3, enumC0498w4};
    }

    public static EnumC0498w valueOf(String str) {
        return (EnumC0498w) Enum.valueOf(EnumC0498w.class, str);
    }

    public static EnumC0498w[] values() {
        return (EnumC0498w[]) f2779g.clone();
    }
}
