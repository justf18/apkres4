package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import p076j3.C1125c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.p0 */
/* loaded from: classes.dex */
public final class C0325p0 extends C0323o0 {

    /* renamed from: g */
    public static C0325p0 f1783g;

    /* renamed from: f */
    public final Application f1784f;

    public C0325p0(Application application) {
        this.f1784f = application;
    }

    /* renamed from: a */
    public final AbstractC0321n0 m1040a(Class cls, Application application) {
        if (!AbstractC0294a.class.isAssignableFrom(cls)) {
            return super.mo1033b(cls);
        }
        try {
            AbstractC0321n0 abstractC0321n0 = (AbstractC0321n0) cls.getConstructor(Application.class).newInstance(application);
            AbstractC2326h.m5098d("{\n                try {\n…          }\n            }", abstractC0321n0);
            return abstractC0321n0;
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        }
    }

    @Override // androidx.lifecycle.C0323o0, androidx.lifecycle.InterfaceC0327q0
    /* renamed from: b */
    public final AbstractC0321n0 mo1033b(Class cls) {
        Application application = this.f1784f;
        if (application != null) {
            return m1040a(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: e */
    public final AbstractC0321n0 mo78e(Class cls, C1125c c1125c) {
        if (this.f1784f != null) {
            return mo1033b(cls);
        }
        Application application = (Application) c1125c.f5875a.get(C0323o0.f1780c);
        if (application != null) {
            return m1040a(cls, application);
        }
        if (AbstractC0294a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.mo1033b(cls);
    }
}
