package p087l;

import android.os.LocaleList;
import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC1296p0 {
    /* renamed from: a */
    public static LocaleList m3210a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* renamed from: b */
    public static void m3211b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
