package p176x1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.d */
/* loaded from: classes.dex */
public final class EnumC2124d {

    /* renamed from: c */
    public static final EnumC2124d f8532c;

    /* renamed from: d */
    public static final EnumC2124d f8533d;

    /* renamed from: e */
    public static final EnumC2124d f8534e;

    /* renamed from: f */
    public static final EnumC2124d f8535f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC2124d[] f8536g;

    static {
        EnumC2124d enumC2124d = new EnumC2124d("FIXED", 0);
        f8532c = enumC2124d;
        EnumC2124d enumC2124d2 = new EnumC2124d("WRAP_CONTENT", 1);
        f8533d = enumC2124d2;
        EnumC2124d enumC2124d3 = new EnumC2124d("MATCH_CONSTRAINT", 2);
        f8534e = enumC2124d3;
        EnumC2124d enumC2124d4 = new EnumC2124d("MATCH_PARENT", 3);
        f8535f = enumC2124d4;
        f8536g = new EnumC2124d[]{enumC2124d, enumC2124d2, enumC2124d3, enumC2124d4};
    }

    public static EnumC2124d valueOf(String str) {
        return (EnumC2124d) Enum.valueOf(EnumC2124d.class, str);
    }

    public static EnumC2124d[] values() {
        return (EnumC2124d[]) f8536g.clone();
    }
}
