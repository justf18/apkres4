package p003a2;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.o */
/* loaded from: classes.dex */
public final class C0042o extends AbstractC0043p {

    /* renamed from: g */
    public boolean f81g;

    @Override // p003a2.AbstractC0043p
    /* renamed from: b */
    public final boolean mo123b(float f7, long j7, View view, C2069e c2069e) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        C0042o c0042o;
        if (view instanceof MotionLayout) {
            float fM125a = m125a(f7, j7, view, c2069e);
            c0042o = this;
            ((MotionLayout) view).setProgress(fM125a);
        } else {
            if (this.f81g) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f81g = true;
                method = null;
            }
            if (method != null) {
                try {
                    float fM125a2 = m125a(f7, j7, view, c2069e);
                    c0042o = this;
                    try {
                        method.invoke(view, Float.valueOf(fM125a2));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    c0042o = this;
                }
            } else {
                c0042o = this;
            }
        }
        return c0042o.f85d;
    }
}
