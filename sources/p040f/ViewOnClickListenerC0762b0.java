package p040f;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.b0 */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0762b0 implements View.OnClickListener {

    /* renamed from: c */
    public final View f4826c;

    /* renamed from: d */
    public final String f4827d;

    /* renamed from: e */
    public Method f4828e;

    /* renamed from: f */
    public Context f4829f;

    public ViewOnClickListenerC0762b0(View view, String str) {
        this.f4826c = view;
        this.f4827d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        Method method;
        if (this.f4828e == null) {
            View view2 = this.f4826c;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f4827d;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = HttpUrl.FRAGMENT_ENCODE_SET;
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    throw new IllegalStateException("Could not find method " + str2 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + str);
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f4828e = method;
                        this.f4829f = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f4828e.invoke(this.f4829f, view);
        } catch (IllegalAccessException e7) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e7);
        } catch (InvocationTargetException e8) {
            throw new IllegalStateException("Could not execute method for android:onClick", e8);
        }
    }
}
