package p040f;

import android.content.res.Configuration;
import android.os.LocaleList;
import p122p2.C1607j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.s */
/* loaded from: classes.dex */
public abstract class AbstractC0791s {
    /* renamed from: a */
    public static void m2388a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* renamed from: b */
    public static C1607j m2389b(Configuration configuration) {
        return C1607j.m3834a(configuration.getLocales().toLanguageTags());
    }

    /* renamed from: c */
    public static void m2390c(C1607j c1607j) {
        LocaleList.setDefault(LocaleList.forLanguageTags(c1607j.f7020a.f7021a.toLanguageTags()));
    }

    /* renamed from: d */
    public static void m2391d(Configuration configuration, C1607j c1607j) {
        configuration.setLocales(LocaleList.forLanguageTags(c1607j.f7020a.f7021a.toLanguageTags()));
    }
}
