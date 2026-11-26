package p040f;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p075j2.AbstractC1120c;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p087l.AbstractC1309r3;
import p087l.InterfaceC1232c1;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1912o0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p151t2.InterfaceC1935w;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.q */
/* loaded from: classes.dex */
public final class C0789q implements InterfaceC1935w, InterfaceC1232c1, InterfaceC1169y {

    /* renamed from: c */
    public final /* synthetic */ int f4966c;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C0798z f4967d;

    public /* synthetic */ C0789q(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, int i7) {
        this.f4966c = i7;
        this.f4967d = layoutInflaterFactory2C0798z;
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: a */
    public void mo75a(MenuC1157m menuC1157m, boolean z6) {
        C0797y c0797y;
        switch (this.f4966c) {
            case 2:
                this.f4967d.m2413r(menuC1157m);
                break;
            default:
                MenuC1157m menuC1157mMo3014k = menuC1157m.mo3014k();
                int i7 = 0;
                boolean z7 = menuC1157mMo3014k != menuC1157m;
                if (z7) {
                    menuC1157m = menuC1157mMo3014k;
                }
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4967d;
                C0797y[] c0797yArr = layoutInflaterFactory2C0798z.f5014N;
                int length = c0797yArr != null ? c0797yArr.length : 0;
                while (true) {
                    if (i7 >= length) {
                        c0797y = null;
                    } else {
                        c0797y = c0797yArr[i7];
                        if (c0797y == null || c0797y.f4988h != menuC1157m) {
                            i7++;
                        }
                    }
                }
                if (c0797y != null) {
                    if (!z7) {
                        layoutInflaterFactory2C0798z.m2414s(c0797y, z6);
                        break;
                    } else {
                        layoutInflaterFactory2C0798z.m2412q(c0797y.f4981a, c0797y, menuC1157mMo3014k);
                        layoutInflaterFactory2C0798z.m2414s(c0797y, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: j */
    public boolean mo82j(MenuC1157m menuC1157m) {
        Window.Callback callback;
        switch (this.f4966c) {
            case 2:
                Window.Callback callback2 = this.f4967d.f5038n.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, menuC1157m);
                    break;
                }
                break;
            default:
                if (menuC1157m == menuC1157m.mo3014k()) {
                    LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4967d;
                    if (layoutInflaterFactory2C0798z.f5008H && (callback = layoutInflaterFactory2C0798z.f5038n.getCallback()) != null && !layoutInflaterFactory2C0798z.f5019S) {
                        callback.onMenuOpened(108, menuC1157m);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public C1879e2 mo84l(View view, C1879e2 c1879e2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z6;
        boolean z7;
        int iM4258d = c1879e2.m4258d();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4967d;
        Context context = layoutInflaterFactory2C0798z.f5037m;
        int iM4258d2 = c1879e2.m4258d();
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C0798z.f5048x;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z6 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C0798z.f5048x.getLayoutParams();
            if (layoutInflaterFactory2C0798z.f5048x.isShown()) {
                if (layoutInflaterFactory2C0798z.f5031e0 == null) {
                    layoutInflaterFactory2C0798z.f5031e0 = new Rect();
                    layoutInflaterFactory2C0798z.f5032f0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C0798z.f5031e0;
                Rect rect2 = layoutInflaterFactory2C0798z.f5032f0;
                rect.set(c1879e2.m4256b(), c1879e2.m4258d(), c1879e2.m4257c(), c1879e2.m4255a());
                ViewGroup viewGroup = layoutInflaterFactory2C0798z.f5003C;
                Method method = AbstractC1309r3.f6407a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception unused) {
                    }
                }
                int i7 = rect.top;
                int i8 = rect.left;
                int i9 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C0798z.f5003C;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                C1879e2 c1879e2M4365a = AbstractC1912o0.m4365a(viewGroup2);
                int iM4256b = c1879e2M4365a == null ? 0 : c1879e2M4365a.m4256b();
                int iM4257c = c1879e2M4365a == null ? 0 : c1879e2M4365a.m4257c();
                if (marginLayoutParams.topMargin == i7 && marginLayoutParams.leftMargin == i8 && marginLayoutParams.rightMargin == i9) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i7;
                    marginLayoutParams.leftMargin = i8;
                    marginLayoutParams.rightMargin = i9;
                    z7 = true;
                }
                if (i7 <= 0 || layoutInflaterFactory2C0798z.f5005E != null) {
                    View view2 = layoutInflaterFactory2C0798z.f5005E;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i10 = marginLayoutParams2.height;
                        int i11 = marginLayoutParams.topMargin;
                        if (i10 != i11 || marginLayoutParams2.leftMargin != iM4256b || marginLayoutParams2.rightMargin != iM4257c) {
                            marginLayoutParams2.height = i11;
                            marginLayoutParams2.leftMargin = iM4256b;
                            marginLayoutParams2.rightMargin = iM4257c;
                            layoutInflaterFactory2C0798z.f5005E.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C0798z.f5005E = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM4256b;
                    layoutParams.rightMargin = iM4257c;
                    layoutInflaterFactory2C0798z.f5003C.addView(layoutInflaterFactory2C0798z.f5005E, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C0798z.f5005E;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C0798z.f5005E;
                    view5.setBackgroundColor((AbstractC1889h0.m4276g(view5) & 8192) != 0 ? AbstractC1120c.m2976a(context, R.color.abc_decor_view_status_guard_light) : AbstractC1120c.m2976a(context, R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C0798z.f5010J && z) {
                    iM4258d2 = 0;
                }
                z6 = z;
                z = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z6 = false;
            } else {
                z6 = false;
                z = false;
            }
            if (z) {
                layoutInflaterFactory2C0798z.f5048x.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C0798z.f5005E;
        if (view6 != null) {
            view6.setVisibility(z6 ? 0 : 8);
        }
        return AbstractC1945z0.m4468j(view, iM4258d != iM4258d2 ? c1879e2.m4259f(c1879e2.m4256b(), iM4258d2, c1879e2.m4257c(), c1879e2.m4255a()) : c1879e2);
    }
}
