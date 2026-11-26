package p145s3;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s3.a */
/* loaded from: classes.dex */
public abstract class AbstractC1844a {

    /* renamed from: a */
    public final C1659f f7769a;

    /* renamed from: b */
    public final C1659f f7770b;

    /* renamed from: c */
    public final C1659f f7771c;

    public AbstractC1844a(C1659f c1659f, C1659f c1659f2, C1659f c1659f3) {
        this.f7769a = c1659f;
        this.f7770b = c1659f2;
        this.f7771c = c1659f3;
    }

    /* renamed from: a */
    public abstract C1845b mo4195a();

    /* renamed from: b */
    public final Class m4196b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C1659f c1659f = this.f7771c;
        Class cls2 = (Class) c1659f.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c1659f.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: c */
    public final Method m4197c(String str) throws NoSuchMethodException, SecurityException {
        C1659f c1659f = this.f7769a;
        Method method = (Method) c1659f.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC1844a.class.getClassLoader()).getDeclaredMethod("read", AbstractC1844a.class);
        c1659f.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: d */
    public final Method m4198d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String name = cls.getName();
        C1659f c1659f = this.f7770b;
        Method method = (Method) c1659f.get(name);
        if (method != null) {
            return method;
        }
        Class clsM4196b = m4196b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM4196b.getDeclaredMethod("write", cls, AbstractC1844a.class);
        c1659f.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public abstract boolean mo4199e(int i7);

    /* renamed from: f */
    public final Parcelable m4200f(Parcelable parcelable, int i7) {
        if (!mo4199e(i7)) {
            return parcelable;
        }
        return ((C1845b) this).f7773e.readParcelable(C1845b.class.getClassLoader());
    }

    /* renamed from: g */
    public final InterfaceC1846c m4201g() {
        String string = ((C1845b) this).f7773e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (InterfaceC1846c) m4197c(string).invoke(null, mo4195a());
        } catch (ClassNotFoundException e7) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e7);
        } catch (IllegalAccessException e8) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e9);
        } catch (InvocationTargetException e10) {
            if (e10.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e10.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
        }
    }

    /* renamed from: h */
    public abstract void mo4202h(int i7);

    /* renamed from: i */
    public final void m4203i(InterfaceC1846c interfaceC1846c) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (interfaceC1846c == null) {
            ((C1845b) this).f7773e.writeString(null);
            return;
        }
        try {
            ((C1845b) this).f7773e.writeString(m4196b(interfaceC1846c.getClass()).getName());
            C1845b c1845bMo4195a = mo4195a();
            try {
                m4198d(interfaceC1846c.getClass()).invoke(null, interfaceC1846c, c1845bMo4195a);
                Parcel parcel = c1845bMo4195a.f7773e;
                int i7 = c1845bMo4195a.f7777i;
                if (i7 >= 0) {
                    int i8 = c1845bMo4195a.f7772d.get(i7);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i8);
                    parcel.writeInt(iDataPosition - i8);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e7) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e7);
            } catch (IllegalAccessException e8) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e8);
            } catch (NoSuchMethodException e9) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e9);
            } catch (InvocationTargetException e10) {
                if (!(e10.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
                }
                throw ((RuntimeException) e10.getCause());
            }
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException(interfaceC1846c.getClass().getSimpleName().concat(" does not have a Parcelizer"), e11);
        }
    }
}
