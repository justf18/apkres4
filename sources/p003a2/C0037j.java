package p003a2;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.j */
/* loaded from: classes.dex */
public final class C0037j extends AbstractC0038k {

    /* renamed from: f */
    public boolean f69f;

    @Override // p003a2.AbstractC0038k
    /* renamed from: c */
    public final void mo119c(View view, float f7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(m122a(f7));
            return;
        }
        if (this.f69f) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f69f = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(m122a(f7)));
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
