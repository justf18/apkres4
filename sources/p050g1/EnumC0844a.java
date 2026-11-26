package p050g1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g1.a */
/* loaded from: classes.dex */
public final class EnumC0844a {

    /* renamed from: c */
    public static final EnumC0844a f5211c;

    /* renamed from: d */
    public static final EnumC0844a f5212d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC0844a[] f5213e;

    static {
        EnumC0844a enumC0844a = new EnumC0844a("On", 0);
        f5211c = enumC0844a;
        EnumC0844a enumC0844a2 = new EnumC0844a("Off", 1);
        f5212d = enumC0844a2;
        f5213e = new EnumC0844a[]{enumC0844a, enumC0844a2, new EnumC0844a("Indeterminate", 2)};
    }

    public static EnumC0844a valueOf(String str) {
        return (EnumC0844a) Enum.valueOf(EnumC0844a.class, str);
    }

    public static EnumC0844a[] values() {
        return (EnumC0844a[]) f5213e.clone();
    }
}
