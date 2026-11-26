package p187z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.e1 */
/* loaded from: classes.dex */
public final class EnumC2228e1 {

    /* renamed from: c */
    public static final EnumC2228e1 f9113c;

    /* renamed from: d */
    public static final EnumC2228e1 f9114d;

    /* renamed from: e */
    public static final EnumC2228e1 f9115e;

    /* renamed from: f */
    public static final EnumC2228e1 f9116f;

    /* renamed from: g */
    public static final EnumC2228e1 f9117g;

    /* renamed from: h */
    public static final EnumC2228e1 f9118h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC2228e1[] f9119i;

    static {
        EnumC2228e1 enumC2228e1 = new EnumC2228e1("ShutDown", 0);
        f9113c = enumC2228e1;
        EnumC2228e1 enumC2228e12 = new EnumC2228e1("ShuttingDown", 1);
        f9114d = enumC2228e12;
        EnumC2228e1 enumC2228e13 = new EnumC2228e1("Inactive", 2);
        f9115e = enumC2228e13;
        EnumC2228e1 enumC2228e14 = new EnumC2228e1("InactivePendingWork", 3);
        f9116f = enumC2228e14;
        EnumC2228e1 enumC2228e15 = new EnumC2228e1("Idle", 4);
        f9117g = enumC2228e15;
        EnumC2228e1 enumC2228e16 = new EnumC2228e1("PendingWork", 5);
        f9118h = enumC2228e16;
        f9119i = new EnumC2228e1[]{enumC2228e1, enumC2228e12, enumC2228e13, enumC2228e14, enumC2228e15, enumC2228e16};
    }

    public static EnumC2228e1 valueOf(String str) {
        return (EnumC2228e1) Enum.valueOf(EnumC2228e1.class, str);
    }

    public static EnumC2228e1[] values() {
        return (EnumC2228e1[]) f9119i.clone();
    }
}
