package p087l;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.j1 */
/* loaded from: classes.dex */
public abstract class AbstractC1267j1 {

    /* renamed from: a */
    public static final Method f6290a;

    /* renamed from: b */
    public static final Method f6291b;

    /* renamed from: c */
    public static final Method f6292c;

    /* renamed from: d */
    public static final boolean f6293d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f6290a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f6291b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f6292c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f6293d = true;
        } catch (NoSuchMethodException e7) {
            e7.printStackTrace();
        }
    }
}
