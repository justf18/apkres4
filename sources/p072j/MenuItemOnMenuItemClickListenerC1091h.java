package p072j;

import android.view.MenuItem;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.h */
/* loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC1091h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c */
    public static final Class[] f5797c = {MenuItem.class};

    /* renamed from: a */
    public Object f5798a;

    /* renamed from: b */
    public Method f5799b;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = this.f5798a;
        Method method = this.f5799b;
        try {
            if (method.getReturnType() == Boolean.TYPE) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e7) {
            throw new RuntimeException(e7);
        }
    }
}
