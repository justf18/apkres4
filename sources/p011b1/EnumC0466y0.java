package p011b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.y0 */
/* loaded from: classes.dex */
public final class EnumC0466y0 {

    /* renamed from: c */
    public static final EnumC0466y0 f2559c;

    /* renamed from: d */
    public static final EnumC0466y0 f2560d;

    /* renamed from: e */
    public static final EnumC0466y0 f2561e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC0466y0[] f2562f;

    static {
        EnumC0466y0 enumC0466y0 = new EnumC0466y0("ContinueTraversal", 0);
        f2559c = enumC0466y0;
        EnumC0466y0 enumC0466y02 = new EnumC0466y0("SkipSubtreeAndContinueTraversal", 1);
        f2560d = enumC0466y02;
        EnumC0466y0 enumC0466y03 = new EnumC0466y0("CancelTraversal", 2);
        f2561e = enumC0466y03;
        f2562f = new EnumC0466y0[]{enumC0466y0, enumC0466y02, enumC0466y03};
    }

    public static EnumC0466y0 valueOf(String str) {
        return (EnumC0466y0) Enum.valueOf(EnumC0466y0.class, str);
    }

    public static EnumC0466y0[] values() {
        return (EnumC0466y0[]) f2562f.clone();
    }
}
