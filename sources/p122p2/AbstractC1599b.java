package p122p2;

import android.os.Build;
import java.util.Locale;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1599b {
    static {
        int i7 = Build.VERSION.SDK_INT;
        C1598a c1598a = C1598a.f7014a;
        if (i7 >= 30) {
            c1598a.m3822a(30);
        }
        if (i7 >= 30) {
            c1598a.m3822a(31);
        }
        if (i7 >= 30) {
            c1598a.m3822a(33);
        }
        if (i7 >= 30) {
            c1598a.m3822a(1000000);
        }
    }

    /* renamed from: a */
    public static final boolean m3823a() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            return true;
        }
        if (i7 < 32) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        AbstractC2326h.m5098d("CODENAME", str);
        if ("REL".equals(str)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        AbstractC2326h.m5098d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase);
        String upperCase2 = "Tiramisu".toUpperCase(locale);
        AbstractC2326h.m5098d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase2);
        return upperCase.compareTo(upperCase2) >= 0;
    }
}
