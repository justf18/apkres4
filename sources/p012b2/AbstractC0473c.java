package p012b2;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.c */
/* loaded from: classes.dex */
public abstract class AbstractC0473c {

    /* renamed from: a */
    public int f2585a = -1;

    /* renamed from: b */
    public int f2586b = -1;

    /* renamed from: c */
    public String f2587c = null;

    /* renamed from: d */
    public HashMap f2588d;

    /* renamed from: e */
    public static float m1636e(Number number) {
        return number instanceof Float ? ((Float) number).floatValue() : Float.parseFloat(number.toString());
    }

    /* renamed from: a */
    public abstract AbstractC0473c mo1637a();

    /* renamed from: b */
    public abstract void mo1638b(HashSet hashSet);

    /* renamed from: c */
    public abstract void mo1639c(Context context, AttributeSet attributeSet);

    /* renamed from: d */
    public void mo1640d(HashMap map) {
    }
}
