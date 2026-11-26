package p121p1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.k */
/* loaded from: classes.dex */
public final class EnumC1594k {

    /* renamed from: c */
    public static final EnumC1594k f7007c;

    /* renamed from: d */
    public static final EnumC1594k f7008d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC1594k[] f7009e;

    static {
        EnumC1594k enumC1594k = new EnumC1594k("Ltr", 0);
        f7007c = enumC1594k;
        EnumC1594k enumC1594k2 = new EnumC1594k("Rtl", 1);
        f7008d = enumC1594k2;
        f7009e = new EnumC1594k[]{enumC1594k, enumC1594k2};
    }

    public static EnumC1594k valueOf(String str) {
        return (EnumC1594k) Enum.valueOf(EnumC1594k.class, str);
    }

    public static EnumC1594k[] values() {
        return (EnumC1594k[]) f7009e.clone();
    }
}
