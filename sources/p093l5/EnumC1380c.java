package p093l5;

import p121p1.AbstractC1593j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l5.c */
/* loaded from: classes.dex */
public final class EnumC1380c {

    /* renamed from: c */
    public static final /* synthetic */ EnumC1380c[] f6597c;

    static {
        EnumC1380c[] enumC1380cArr = {new EnumC1380c("SYNCHRONIZED", 0), new EnumC1380c("PUBLICATION", 1), new EnumC1380c("NONE", 2)};
        f6597c = enumC1380cArr;
        AbstractC1593j.m3787r(enumC1380cArr);
    }

    public static EnumC1380c valueOf(String str) {
        return (EnumC1380c) Enum.valueOf(EnumC1380c.class, str);
    }

    public static EnumC1380c[] values() {
        return (EnumC1380c[]) f6597c.clone();
    }
}
