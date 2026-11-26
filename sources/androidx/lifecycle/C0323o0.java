package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.o0 */
/* loaded from: classes.dex */
public class C0323o0 implements InterfaceC0327q0 {

    /* renamed from: c */
    public static final C0323o0 f1780c = new C0323o0();

    /* renamed from: d */
    public static final C0323o0 f1781d = new C0323o0();

    /* renamed from: e */
    public static C0323o0 f1782e;

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: b */
    public AbstractC0321n0 mo1033b(Class cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            AbstractC2326h.m5098d("{\n                modelC…wInstance()\n            }", objNewInstance);
            return (AbstractC0321n0) objNewInstance;
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        }
    }
}
