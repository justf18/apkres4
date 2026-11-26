package p040f;

import android.app.LocaleManager;
import android.os.LocaleList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.n */
/* loaded from: classes.dex */
public abstract class AbstractC0785n {
    /* renamed from: a */
    public static LocaleList m2370a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* renamed from: b */
    public static void m2371b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
