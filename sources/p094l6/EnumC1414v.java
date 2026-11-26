package p094l6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.v */
/* loaded from: classes.dex */
public final class EnumC1414v {

    /* renamed from: c */
    public static final EnumC1414v f6684c;

    /* renamed from: d */
    public static final EnumC1414v f6685d;

    /* renamed from: e */
    public static final EnumC1414v f6686e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC1414v[] f6687f;

    static {
        EnumC1414v enumC1414v = new EnumC1414v("START", 0);
        f6684c = enumC1414v;
        EnumC1414v enumC1414v2 = new EnumC1414v("STOP", 1);
        f6685d = enumC1414v2;
        EnumC1414v enumC1414v3 = new EnumC1414v("STOP_AND_RESET_REPLAY_CACHE", 2);
        f6686e = enumC1414v3;
        f6687f = new EnumC1414v[]{enumC1414v, enumC1414v2, enumC1414v3};
    }

    public static EnumC1414v valueOf(String str) {
        return (EnumC1414v) Enum.valueOf(EnumC1414v.class, str);
    }

    public static EnumC1414v[] values() {
        return (EnumC1414v[]) f6687f.clone();
    }
}
