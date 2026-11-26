package p136r2;

import android.icu.util.ULocale;
import java.util.Locale;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r2.c */
/* loaded from: classes.dex */
public abstract class AbstractC1738c {
    /* renamed from: a */
    public static ULocale m4042a(Object obj) {
        return ULocale.addLikelySubtags((ULocale) obj);
    }

    /* renamed from: b */
    public static ULocale m4043b(Locale locale) {
        return ULocale.forLocale(locale);
    }

    /* renamed from: c */
    public static String m4044c(Object obj) {
        return ((ULocale) obj).getScript();
    }
}
