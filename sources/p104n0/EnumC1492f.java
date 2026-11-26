package p104n0;

import androidx.fragment.app.C0277p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n0.f */
/* loaded from: classes.dex */
public final class EnumC1492f {

    /* renamed from: c */
    public static final EnumC1492f f6805c;

    /* renamed from: d */
    public static final EnumC1492f f6806d;

    /* renamed from: e */
    public static final EnumC1492f f6807e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC1492f[] f6808f;

    static {
        EnumC1492f enumC1492f = new EnumC1492f("Active", 0);
        f6805c = enumC1492f;
        EnumC1492f enumC1492f2 = new EnumC1492f("ActiveParent", 1);
        f6806d = enumC1492f2;
        EnumC1492f enumC1492f3 = new EnumC1492f("Captured", 2);
        EnumC1492f enumC1492f4 = new EnumC1492f("Inactive", 3);
        f6807e = enumC1492f4;
        f6808f = new EnumC1492f[]{enumC1492f, enumC1492f2, enumC1492f3, enumC1492f4};
    }

    public static EnumC1492f valueOf(String str) {
        return (EnumC1492f) Enum.valueOf(EnumC1492f.class, str);
    }

    public static EnumC1492f[] values() {
        return (EnumC1492f[]) f6808f.clone();
    }

    /* renamed from: a */
    public final boolean m3584a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                throw new C0277p();
            }
        }
        return true;
    }
}
