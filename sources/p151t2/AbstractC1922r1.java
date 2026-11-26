package p151t2;

import android.view.View;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.r1 */
/* loaded from: classes.dex */
public abstract class AbstractC1922r1 {

    /* renamed from: a */
    public static final Field f7852a;

    /* renamed from: b */
    public static final Field f7853b;

    /* renamed from: c */
    public static final Field f7854c;

    /* renamed from: d */
    public static final boolean f7855d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f7852a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f7853b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f7854c = declaredField3;
            declaredField3.setAccessible(true);
            f7855d = true;
        } catch (ReflectiveOperationException e7) {
            e7.getMessage();
        }
    }
}
