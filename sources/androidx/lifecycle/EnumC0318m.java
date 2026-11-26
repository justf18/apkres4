package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.m */
/* loaded from: classes.dex */
public final class EnumC0318m {
    private static final /* synthetic */ EnumC0318m[] $VALUES;
    public static final C0314k Companion;
    public static final EnumC0318m ON_ANY;
    public static final EnumC0318m ON_CREATE;
    public static final EnumC0318m ON_DESTROY;
    public static final EnumC0318m ON_PAUSE;
    public static final EnumC0318m ON_RESUME;
    public static final EnumC0318m ON_START;
    public static final EnumC0318m ON_STOP;

    static {
        EnumC0318m enumC0318m = new EnumC0318m("ON_CREATE", 0);
        ON_CREATE = enumC0318m;
        EnumC0318m enumC0318m2 = new EnumC0318m("ON_START", 1);
        ON_START = enumC0318m2;
        EnumC0318m enumC0318m3 = new EnumC0318m("ON_RESUME", 2);
        ON_RESUME = enumC0318m3;
        EnumC0318m enumC0318m4 = new EnumC0318m("ON_PAUSE", 3);
        ON_PAUSE = enumC0318m4;
        EnumC0318m enumC0318m5 = new EnumC0318m("ON_STOP", 4);
        ON_STOP = enumC0318m5;
        EnumC0318m enumC0318m6 = new EnumC0318m("ON_DESTROY", 5);
        ON_DESTROY = enumC0318m6;
        EnumC0318m enumC0318m7 = new EnumC0318m("ON_ANY", 6);
        ON_ANY = enumC0318m7;
        $VALUES = new EnumC0318m[]{enumC0318m, enumC0318m2, enumC0318m3, enumC0318m4, enumC0318m5, enumC0318m6, enumC0318m7};
        Companion = new C0314k();
    }

    public static EnumC0318m valueOf(String str) {
        return (EnumC0318m) Enum.valueOf(EnumC0318m.class, str);
    }

    public static EnumC0318m[] values() {
        return (EnumC0318m[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final EnumC0320n m1034a() {
        switch (AbstractC0316l.f1763a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0320n.f1773e;
            case 3:
            case 4:
                return EnumC0320n.f1774f;
            case 5:
                return EnumC0320n.f1775g;
            case 6:
                return EnumC0320n.f1771c;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
