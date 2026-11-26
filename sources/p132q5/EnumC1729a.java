package p132q5;

import p121p1.AbstractC1593j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q5.a */
/* loaded from: classes.dex */
public final class EnumC1729a {

    /* renamed from: c */
    public static final EnumC1729a f7419c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC1729a[] f7420d;

    static {
        EnumC1729a enumC1729a = new EnumC1729a("COROUTINE_SUSPENDED", 0);
        f7419c = enumC1729a;
        EnumC1729a[] enumC1729aArr = {enumC1729a, new EnumC1729a("UNDECIDED", 1), new EnumC1729a("RESUMED", 2)};
        f7420d = enumC1729aArr;
        AbstractC1593j.m3787r(enumC1729aArr);
    }

    public static EnumC1729a valueOf(String str) {
        return (EnumC1729a) Enum.valueOf(EnumC1729a.class, str);
    }

    public static EnumC1729a[] values() {
        return (EnumC1729a[]) f7420d.clone();
    }
}
