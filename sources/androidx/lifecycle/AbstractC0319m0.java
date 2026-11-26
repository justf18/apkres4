package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1447m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC0319m0 {

    /* renamed from: a */
    public static final List f1769a = AbstractC1447m.m3544V(Application.class, C0309h0.class);

    /* renamed from: b */
    public static final List f1770b = AbstractC1445k.m3484C(C0309h0.class);

    /* renamed from: a */
    public static final Constructor m1035a(Class cls, List list) throws SecurityException {
        AbstractC2326h.m5099e("signature", list);
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC2326h.m5098d("modelClass.constructors", constructors);
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC2326h.m5098d("constructor.parameterTypes", parameterTypes);
            List listM3481g0 = AbstractC1444j.m3481g0(parameterTypes);
            if (list.equals(listM3481g0)) {
                return constructor;
            }
            if (list.size() == listM3481g0.size() && listM3481g0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final AbstractC0321n0 m1036b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC0321n0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Failed to access " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e9.getCause());
        }
    }
}
