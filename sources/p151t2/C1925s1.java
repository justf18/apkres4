package p151t2;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.s1 */
/* loaded from: classes.dex */
public final class C1925s1 extends AbstractC1934v1 {

    /* renamed from: e */
    public static Field f7856e = null;

    /* renamed from: f */
    public static boolean f7857f = false;

    /* renamed from: g */
    public static Constructor f7858g = null;

    /* renamed from: h */
    public static boolean f7859h = false;

    /* renamed from: c */
    public WindowInsets f7860c;

    /* renamed from: d */
    public C1353c f7861d;

    public C1925s1() {
        this.f7860c = m4419i();
    }

    /* renamed from: i */
    private static WindowInsets m4419i() {
        if (!f7857f) {
            try {
                f7856e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f7857f = true;
        }
        Field field = f7856e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f7859h) {
            try {
                f7858g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f7859h = true;
        }
        Constructor constructor = f7858g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: b */
    public C1879e2 mo4420b() {
        m4450a();
        C1879e2 c1879e2M4254h = C1879e2.m4254h(null, this.f7860c);
        C1353c[] c1353cArr = this.f7869b;
        C1867b2 c1867b2 = c1879e2M4254h.f7805a;
        c1867b2.mo4232o(c1353cArr);
        c1867b2.mo4234q(this.f7861d);
        return c1879e2M4254h;
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: e */
    public void mo4421e(C1353c c1353c) {
        this.f7861d = c1353c;
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: g */
    public void mo4422g(C1353c c1353c) {
        WindowInsets windowInsets = this.f7860c;
        if (windowInsets != null) {
            this.f7860c = windowInsets.replaceSystemWindowInsets(c1353c.f6529a, c1353c.f6530b, c1353c.f6531c, c1353c.f6532d);
        }
    }

    public C1925s1(C1879e2 c1879e2) {
        super(c1879e2);
        this.f7860c = c1879e2.m4260g();
    }
}
