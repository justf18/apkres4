package p080k;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.AppCompatSpinner;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p087l.AbstractC1236d0;
import p087l.AbstractC1241e0;
import p087l.C1243e2;
import p087l.C1266j0;
import p087l.C1270k;
import p138r4.AbstractC1769e0;
import p138r4.C1789u;
import p151t2.AbstractC1872d;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.d */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1145d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: c */
    public final /* synthetic */ int f5928c;

    /* renamed from: d */
    public final /* synthetic */ Object f5929d;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1145d(int i7, Object obj) {
        this.f5928c = i7;
        this.f5929d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C1270k c1270k;
        InterfaceC1169y interfaceC1169y;
        Activity activity;
        Rect rect;
        int i7 = this.f5928c;
        int i8 = 0;
        Object obj = this.f5929d;
        switch (i7) {
            case 0:
                ViewOnKeyListenerC1151g viewOnKeyListenerC1151g = (ViewOnKeyListenerC1151g) obj;
                ArrayList arrayList = viewOnKeyListenerC1151g.f5966j;
                if (viewOnKeyListenerC1151g.mo2992b() && arrayList.size() > 0 && !((C1149f) arrayList.get(0)).f5953a.f6493A) {
                    View view = viewOnKeyListenerC1151g.f5973q;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj2 = arrayList.get(i8);
                            i8++;
                            ((C1149f) obj2).f5953a.mo2993e();
                        }
                        break;
                    } else {
                        viewOnKeyListenerC1151g.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                ViewOnKeyListenerC1148e0 viewOnKeyListenerC1148e0 = (ViewOnKeyListenerC1148e0) obj;
                C1243e2 c1243e2 = viewOnKeyListenerC1148e0.f5940j;
                if (viewOnKeyListenerC1148e0.mo2992b() && !c1243e2.f6493A) {
                    View view2 = viewOnKeyListenerC1148e0.f5945o;
                    if (view2 != null && view2.isShown()) {
                        c1243e2.mo2993e();
                        break;
                    } else {
                        viewOnKeyListenerC1148e0.dismiss();
                        break;
                    }
                }
                break;
            case 2:
                ActivityChooserView activityChooserView = (ActivityChooserView) obj;
                if (activityChooserView.m217b()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.getListPopupWindow().dismiss();
                        break;
                    } else {
                        activityChooserView.getListPopupWindow().mo2993e();
                        AbstractC1872d abstractC1872d = activityChooserView.f304i;
                        if (abstractC1872d != null && (c1270k = abstractC1872d.f7801a) != null && (interfaceC1169y = c1270k.f6302g) != null) {
                            interfaceC1169y.mo82j(c1270k.f6300e);
                            break;
                        }
                    }
                }
                break;
            case 3:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().mo3162b()) {
                    appCompatSpinner.f353h.mo3169m(AbstractC1241e0.m3152b(appCompatSpinner), AbstractC1241e0.m3151a(appCompatSpinner));
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    AbstractC1236d0.m3149a(viewTreeObserver, this);
                    break;
                }
                break;
            case 4:
                C1266j0 c1266j0 = (C1266j0) obj;
                AppCompatSpinner appCompatSpinner2 = c1266j0.f6289I;
                c1266j0.getClass();
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (!AbstractC1900k0.m4315b(appCompatSpinner2) || !appCompatSpinner2.getGlobalVisibleRect(c1266j0.f6287G)) {
                    c1266j0.dismiss();
                    break;
                } else {
                    c1266j0.m3186s();
                    c1266j0.mo2993e();
                    break;
                }
                break;
            default:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.f3655m;
                navigationView.getLocationOnScreen(iArr);
                boolean z6 = iArr[1] == 0;
                C1789u c1789u = navigationView.f3653k;
                if (c1789u.f7678z != z6) {
                    c1789u.f7678z = z6;
                    int i9 = (c1789u.f7656d.getChildCount() <= 0 && c1789u.f7678z) ? c1789u.f7651B : 0;
                    NavigationMenuView navigationMenuView = c1789u.f7655c;
                    navigationMenuView.setPadding(0, i9, 0, navigationMenuView.getPaddingBottom());
                }
                navigationView.setDrawTopInsetForeground(z6 && navigationView.f3658p);
                int i10 = iArr[0];
                navigationView.setDrawLeftInsetForeground(i10 == 0 || navigationView.getWidth() + i10 == 0);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    int i11 = Build.VERSION.SDK_INT;
                    int i12 = AbstractC1769e0.f7623d;
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    if (i11 >= 30) {
                        rect = windowManager.getCurrentWindowMetrics().getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    navigationView.setDrawBottomInsetForeground((rect.height() - navigationView.getHeight() == iArr[1]) == true && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) == true && navigationView.f3659q);
                    navigationView.setDrawRightInsetForeground(rect.width() == iArr[0] || rect.width() - navigationView.getWidth() == iArr[0]);
                    break;
                }
                break;
        }
    }
}
