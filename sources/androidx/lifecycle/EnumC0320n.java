package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.n */
/* loaded from: classes.dex */
public final class EnumC0320n {

    /* renamed from: c */
    public static final EnumC0320n f1771c;

    /* renamed from: d */
    public static final EnumC0320n f1772d;

    /* renamed from: e */
    public static final EnumC0320n f1773e;

    /* renamed from: f */
    public static final EnumC0320n f1774f;

    /* renamed from: g */
    public static final EnumC0320n f1775g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC0320n[] f1776h;

    static {
        EnumC0320n enumC0320n = new EnumC0320n("DESTROYED", 0);
        f1771c = enumC0320n;
        EnumC0320n enumC0320n2 = new EnumC0320n("INITIALIZED", 1);
        f1772d = enumC0320n2;
        EnumC0320n enumC0320n3 = new EnumC0320n("CREATED", 2);
        f1773e = enumC0320n3;
        EnumC0320n enumC0320n4 = new EnumC0320n("STARTED", 3);
        f1774f = enumC0320n4;
        EnumC0320n enumC0320n5 = new EnumC0320n("RESUMED", 4);
        f1775g = enumC0320n5;
        f1776h = new EnumC0320n[]{enumC0320n, enumC0320n2, enumC0320n3, enumC0320n4, enumC0320n5};
    }

    public static EnumC0320n valueOf(String str) {
        return (EnumC0320n) Enum.valueOf(EnumC0320n.class, str);
    }

    public static EnumC0320n[] values() {
        return (EnumC0320n[]) f1776h.clone();
    }
}
