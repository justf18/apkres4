package p122p2;

import java.util.Locale;
import p136r2.AbstractC1738c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p2.h */
/* loaded from: classes.dex */
public abstract class AbstractC1605h {

    /* renamed from: a */
    public static final Locale[] f7018a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    /* renamed from: a */
    public static Locale m3829a(String str) {
        return Locale.forLanguageTag(str);
    }

    /* renamed from: b */
    public static boolean m3830b(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (locale.getLanguage().equals(locale2.getLanguage())) {
            Locale[] localeArr = f7018a;
            int length = localeArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    int length2 = localeArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            String strM4044c = AbstractC1738c.m4044c(AbstractC1738c.m4042a(AbstractC1738c.m4043b(locale)));
                            if (!strM4044c.isEmpty()) {
                                return strM4044c.equals(AbstractC1738c.m4044c(AbstractC1738c.m4042a(AbstractC1738c.m4043b(locale2))));
                            }
                            String country = locale.getCountry();
                            if (country.isEmpty() || country.equals(locale2.getCountry())) {
                                return true;
                            }
                        } else {
                            if (localeArr[i8].equals(locale2)) {
                                break;
                            }
                            i8++;
                        }
                    }
                } else {
                    if (localeArr[i7].equals(locale)) {
                        break;
                    }
                    i7++;
                }
            }
        }
        return false;
    }
}
