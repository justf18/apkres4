package p043f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import p035e2.AbstractC0740a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f2.e */
/* loaded from: classes.dex */
public final class C0821e extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC0818b f5136a;

    /* renamed from: b */
    public boolean f5137b;

    /* renamed from: c */
    public final int f5138c;

    /* renamed from: d */
    public int f5139d;

    /* renamed from: e */
    public final int f5140e;

    /* renamed from: f */
    public final int f5141f;

    /* renamed from: g */
    public final int f5142g;

    /* renamed from: h */
    public int f5143h;

    /* renamed from: i */
    public int f5144i;

    /* renamed from: j */
    public int f5145j;

    /* renamed from: k */
    public View f5146k;

    /* renamed from: l */
    public View f5147l;

    /* renamed from: m */
    public boolean f5148m;

    /* renamed from: n */
    public boolean f5149n;

    /* renamed from: o */
    public boolean f5150o;

    /* renamed from: p */
    public final Rect f5151p;

    public C0821e() {
        super(-2, -2);
        this.f5137b = false;
        this.f5138c = 0;
        this.f5139d = 0;
        this.f5140e = -1;
        this.f5141f = -1;
        this.f5142g = 0;
        this.f5143h = 0;
        this.f5151p = new Rect();
    }

    /* renamed from: a */
    public final boolean m2437a(int i7) {
        if (i7 == 0) {
            return this.f5148m;
        }
        if (i7 != 1) {
            return false;
        }
        return this.f5149n;
    }

    public C0821e(Context context, AttributeSet attributeSet) throws NoSuchMethodException, SecurityException {
        AbstractC0818b abstractC0818b;
        super(context, attributeSet);
        this.f5137b = false;
        this.f5138c = 0;
        this.f5139d = 0;
        this.f5140e = -1;
        this.f5141f = -1;
        this.f5142g = 0;
        this.f5143h = 0;
        this.f5151p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0740a.f4749b);
        this.f5138c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f5141f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f5139d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f5140e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f5142g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f5143h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f5137b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f1271v;
            if (TextUtils.isEmpty(string)) {
                abstractC0818b = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1271v;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1273x;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1272w);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0818b = (AbstractC0818b) constructor.newInstance(context, attributeSet);
                } catch (Exception e7) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e7);
                }
            }
            this.f5136a = abstractC0818b;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0818b abstractC0818b2 = this.f5136a;
        if (abstractC0818b2 != null) {
            abstractC0818b2.mo1874g(this);
        }
    }

    public C0821e(C0821e c0821e) {
        super((ViewGroup.MarginLayoutParams) c0821e);
        this.f5137b = false;
        this.f5138c = 0;
        this.f5139d = 0;
        this.f5140e = -1;
        this.f5141f = -1;
        this.f5142g = 0;
        this.f5143h = 0;
        this.f5151p = new Rect();
    }

    public C0821e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f5137b = false;
        this.f5138c = 0;
        this.f5139d = 0;
        this.f5140e = -1;
        this.f5141f = -1;
        this.f5142g = 0;
        this.f5143h = 0;
        this.f5151p = new Rect();
    }

    public C0821e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f5137b = false;
        this.f5138c = 0;
        this.f5139d = 0;
        this.f5140e = -1;
        this.f5141f = -1;
        this.f5142g = 0;
        this.f5143h = 0;
        this.f5151p = new Rect();
    }
}
