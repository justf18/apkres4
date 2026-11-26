package p063h6;

import java.io.Serializable;
import java.util.regex.Pattern;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h6.c */
/* loaded from: classes.dex */
public final class C0969c implements Serializable {

    /* renamed from: c */
    public final Pattern f5523c;

    public C0969c(String str) {
        Pattern patternCompile = Pattern.compile(str);
        AbstractC2326h.m5098d("compile(...)", patternCompile);
        this.f5523c = patternCompile;
    }

    public final String toString() {
        String string = this.f5523c.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }
}
