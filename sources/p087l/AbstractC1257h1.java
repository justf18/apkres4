package p087l;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.h1 */
/* loaded from: classes.dex */
public abstract class AbstractC1257h1 {

    /* renamed from: a */
    public static final int[] f6268a = {R.attr.state_checked};

    /* renamed from: b */
    public static final int[] f6269b = new int[0];

    /* renamed from: c */
    public static final Rect f6270c = new Rect();

    /* renamed from: a */
    public static void m3181a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 29 || i7 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f6268a);
        } else {
            drawable.setState(f6269b);
        }
        drawable.setState(state);
    }

    /* renamed from: b */
    public static Rect m3182b(Drawable drawable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            Insets insetsM3173a = AbstractC1252g1.m3173a(drawable);
            return new Rect(insetsM3173a.left, insetsM3173a.top, insetsM3173a.right, insetsM3173a.bottom);
        }
        Drawable drawableM2493h0 = AbstractC0836a.m2493h0(drawable);
        if (i7 >= 29) {
            boolean z6 = AbstractC1247f1.f6239a;
        } else if (AbstractC1247f1.f6239a) {
            try {
                Object objInvoke = AbstractC1247f1.f6240b.invoke(drawableM2493h0, null);
                if (objInvoke != null) {
                    return new Rect(AbstractC1247f1.f6241c.getInt(objInvoke), AbstractC1247f1.f6242d.getInt(objInvoke), AbstractC1247f1.f6243e.getInt(objInvoke), AbstractC1247f1.f6244f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f6270c;
    }

    /* renamed from: c */
    public static PorterDuff.Mode m3183c(int i7, PorterDuff.Mode mode) {
        if (i7 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i7 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i7 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i7) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
