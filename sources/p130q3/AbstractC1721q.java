package p130q3;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import p087l.C1329w2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.q */
/* loaded from: classes.dex */
public abstract class AbstractC1721q {

    /* renamed from: a */
    public static final C1722r f7394a;

    /* renamed from: b */
    public static final C1329w2 f7395b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f7394a = new C1723s();
        } else {
            f7394a = new C1722r();
        }
        f7395b = new C1329w2(Float.class, "translationAlpha", 10);
        new C1329w2(Rect.class, "clipBounds", 11);
    }

    /* renamed from: a */
    public static void m4017a(View view, int i7, int i8, int i9, int i10) {
        f7394a.mo4018s0(view, i7, i8, i9, i10);
    }
}
