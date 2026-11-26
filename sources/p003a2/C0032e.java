package p003a2;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.e */
/* loaded from: classes.dex */
public final class C0032e extends AbstractC0033f {

    /* renamed from: d */
    public boolean f62d;

    @Override // p003a2.AbstractC0033f
    /* renamed from: d */
    public final void mo114d(View view, float f7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(m116a(f7));
            return;
        }
        if (this.f62d) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f62d = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(m116a(f7)));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
