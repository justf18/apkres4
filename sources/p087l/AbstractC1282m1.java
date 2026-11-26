package p087l;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.m1 */
/* loaded from: classes.dex */
public abstract class AbstractC1282m1 {

    /* renamed from: a */
    public static final Field f6349a;

    static {
        Field declaredField = null;
        try {
            declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e7) {
            e7.printStackTrace();
        }
        f6349a = declaredField;
    }
}
