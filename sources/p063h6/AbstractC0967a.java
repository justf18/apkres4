package p063h6;

import java.nio.charset.Charset;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h6.a */
/* loaded from: classes.dex */
public abstract class AbstractC0967a {

    /* renamed from: a */
    public static final Charset f5515a;

    /* renamed from: b */
    public static volatile Charset f5516b;

    /* renamed from: c */
    public static volatile Charset f5517c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC2326h.m5098d("forName(...)", charsetForName);
        f5515a = charsetForName;
        AbstractC2326h.m5098d("forName(...)", Charset.forName("UTF-16"));
        AbstractC2326h.m5098d("forName(...)", Charset.forName("UTF-16BE"));
        AbstractC2326h.m5098d("forName(...)", Charset.forName("UTF-16LE"));
        AbstractC2326h.m5098d("forName(...)", Charset.forName("US-ASCII"));
        AbstractC2326h.m5098d("forName(...)", Charset.forName("ISO-8859-1"));
    }
}
