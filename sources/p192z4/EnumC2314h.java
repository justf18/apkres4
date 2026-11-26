package p192z4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.h */
/* loaded from: classes.dex */
public final class EnumC2314h {

    /* renamed from: c */
    public static final EnumC2314h f9439c;

    /* renamed from: d */
    public static final EnumC2314h f9440d;

    /* renamed from: e */
    public static final EnumC2314h f9441e;

    /* renamed from: f */
    public static final EnumC2314h f9442f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC2314h[] f9443g;

    static {
        EnumC2314h enumC2314h = new EnumC2314h("HIDING", 0);
        f9439c = enumC2314h;
        EnumC2314h enumC2314h2 = new EnumC2314h("HIDDEN", 1);
        f9440d = enumC2314h2;
        EnumC2314h enumC2314h3 = new EnumC2314h("SHOWING", 2);
        f9441e = enumC2314h3;
        EnumC2314h enumC2314h4 = new EnumC2314h("SHOWN", 3);
        f9442f = enumC2314h4;
        f9443g = new EnumC2314h[]{enumC2314h, enumC2314h2, enumC2314h3, enumC2314h4};
    }

    public static EnumC2314h valueOf(String str) {
        return (EnumC2314h) Enum.valueOf(EnumC2314h.class, str);
    }

    public static EnumC2314h[] values() {
        return (EnumC2314h[]) f9443g.clone();
    }
}
