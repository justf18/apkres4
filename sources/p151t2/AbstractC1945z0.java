package p151t2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p158u2.C1988h;
import p158u2.InterfaceC2005y;
import p177x2.C2154u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.z0 */
/* loaded from: classes.dex */
public abstract class AbstractC1945z0 {

    /* renamed from: a */
    public static WeakHashMap f7889a;

    /* renamed from: b */
    public static Field f7890b;

    /* renamed from: c */
    public static boolean f7891c;

    /* renamed from: d */
    public static final int[] f7892d;

    /* renamed from: e */
    public static final C1873d0 f7893e;

    /* renamed from: f */
    public static final ViewTreeObserverOnGlobalLayoutListenerC1881f0 f7894f;

    static {
        new AtomicInteger(1);
        f7889a = null;
        f7891c = false;
        f7892d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f7893e = new C1873d0();
        f7894f = new ViewTreeObserverOnGlobalLayoutListenerC1881f0();
    }

    /* renamed from: a */
    public static C1886g1 m4459a(View view) {
        if (f7889a == null) {
            f7889a = new WeakHashMap();
        }
        C1886g1 c1886g1 = (C1886g1) f7889a.get(view);
        if (c1886g1 != null) {
            return c1886g1;
        }
        C1886g1 c1886g12 = new C1886g1(view);
        f7889a.put(view, c1886g12);
        return c1886g12;
    }

    /* renamed from: b */
    public static C1879e2 m4460b(View view, C1879e2 c1879e2) {
        WindowInsets windowInsetsM4260g = c1879e2.m4260g();
        if (windowInsetsM4260g != null) {
            WindowInsets windowInsetsM4321a = AbstractC1903l0.m4321a(view, windowInsetsM4260g);
            if (!windowInsetsM4321a.equals(windowInsetsM4260g)) {
                return C1879e2.m4254h(view, windowInsetsM4321a);
            }
        }
        return c1879e2;
    }

    /* renamed from: c */
    public static boolean m4461c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C1942y0.f7882d;
        C1942y0 c1942y0 = (C1942y0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (c1942y0 == null) {
            c1942y0 = new C1942y0();
            c1942y0.f7883a = null;
            c1942y0.f7884b = null;
            c1942y0.f7885c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c1942y0);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = c1942y0.f7883a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C1942y0.f7882d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (c1942y0.f7883a == null) {
                            c1942y0.f7883a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C1942y0.f7882d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                c1942y0.f7883a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    c1942y0.f7883a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View viewM4457a = c1942y0.m4457a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewM4457a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (c1942y0.f7884b == null) {
                    c1942y0.f7884b = new SparseArray();
                }
                c1942y0.f7884b.put(keyCode, new WeakReference(viewM4457a));
            }
        }
        return viewM4457a != null;
    }

    /* renamed from: d */
    public static View.AccessibilityDelegate m4462d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC1927t0.m4431a(view);
        }
        if (f7891c) {
            return null;
        }
        if (f7890b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f7890b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f7891c = true;
                return null;
            }
        }
        try {
            Object obj = f7890b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f7891c = true;
            return null;
        }
    }

    /* renamed from: e */
    public static CharSequence m4463e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = AbstractC1924s0.m4410b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    /* renamed from: f */
    public static ArrayList m4464f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: g */
    public static String[] m4465g(AppCompatEditText appCompatEditText) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC1933v0.m4447a(appCompatEditText) : (String[]) appCompatEditText.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* renamed from: h */
    public static C1895i2 m4466h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return AbstractC1930u0.m4442c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new C1895i2(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static void m4467i(int i7, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z6 = m4463e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (AbstractC1900k0.m4314a(view) != 0 || z6) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z6 ? 32 : 2048);
                AbstractC1900k0.m4320g(accessibilityEventObtain, i7);
                if (z6) {
                    accessibilityEventObtain.getText().add(m4463e(view));
                    if (AbstractC1889h0.m4272c(view) == 0) {
                        AbstractC1889h0.m4288s(view, 1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i7 != 32) {
                if (view.getParent() != null) {
                    try {
                        AbstractC1900k0.m4318e(view.getParent(), view, view, i7);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            AbstractC1900k0.m4320g(accessibilityEventObtain2, i7);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(m4463e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* renamed from: j */
    public static C1879e2 m4468j(View view, C1879e2 c1879e2) {
        WindowInsets windowInsetsM4260g = c1879e2.m4260g();
        if (windowInsetsM4260g != null) {
            WindowInsets windowInsetsM4322b = AbstractC1903l0.m4322b(view, windowInsetsM4260g);
            if (!windowInsetsM4322b.equals(windowInsetsM4260g)) {
                return C1879e2.m4254h(view, windowInsetsM4322b);
            }
        }
        return c1879e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static C1888h m4469k(View view, C1888h c1888h) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c1888h);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC1933v0.m4448b(view, c1888h);
        }
        InterfaceC1938x interfaceC1938x = (InterfaceC1938x) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC1941y interfaceC1941y = f7893e;
        if (interfaceC1938x == null) {
            if (view instanceof InterfaceC1941y) {
                interfaceC1941y = (InterfaceC1941y) view;
            }
            return interfaceC1941y.mo219a(c1888h);
        }
        C1888h c1888hM4802a = ((C2154u) interfaceC1938x).m4802a(view, c1888h);
        if (c1888hM4802a == null) {
            return null;
        }
        if (view instanceof InterfaceC1941y) {
            interfaceC1941y = (InterfaceC1941y) view;
        }
        return interfaceC1941y.mo219a(c1888hM4802a);
    }

    /* renamed from: l */
    public static void m4470l(int i7, View view) {
        m4471m(i7, view);
        m4467i(0, view);
    }

    /* renamed from: m */
    public static void m4471m(int i7, View view) {
        ArrayList arrayListM4464f = m4464f(view);
        for (int i8 = 0; i8 < arrayListM4464f.size(); i8++) {
            if (((C1988h) arrayListM4464f.get(i8)).m4503a() == i7) {
                arrayListM4464f.remove(i8);
                return;
            }
        }
    }

    /* renamed from: n */
    public static void m4472n(View view, C1988h c1988h, String str, InterfaceC2005y interfaceC2005y) {
        if (interfaceC2005y == null && str == null) {
            m4470l(c1988h.m4503a(), view);
            return;
        }
        C1988h c1988h2 = new C1988h(null, c1988h.f7990b, str, interfaceC2005y, c1988h.f7991c);
        View.AccessibilityDelegate accessibilityDelegateM4462d = m4462d(view);
        C1868c c1868c = accessibilityDelegateM4462d == null ? null : accessibilityDelegateM4462d instanceof C1860a ? ((C1860a) accessibilityDelegateM4462d).f7790a : new C1868c(accessibilityDelegateM4462d);
        if (c1868c == null) {
            c1868c = new C1868c();
        }
        m4474p(view, c1868c);
        m4471m(c1988h2.m4503a(), view);
        m4464f(view).add(c1988h2);
        m4467i(0, view);
    }

    /* renamed from: o */
    public static void m4473o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1927t0.m4434d(view, context, iArr, attributeSet, typedArray, i7, 0);
        }
    }

    /* renamed from: p */
    public static void m4474p(View view, C1868c c1868c) {
        if (c1868c == null && (m4462d(view) instanceof C1860a)) {
            c1868c = new C1868c();
        }
        if (AbstractC1889h0.m4272c(view) == 0) {
            AbstractC1889h0.m4288s(view, 1);
        }
        view.setAccessibilityDelegate(c1868c == null ? null : c1868c.f7797d);
    }

    /* renamed from: q */
    public static void m4475q(View view, CharSequence charSequence) {
        new C1877e0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).m2442d(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC1881f0 viewTreeObserverOnGlobalLayoutListenerC1881f0 = f7894f;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC1881f0.f7812c.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1881f0);
            AbstractC1889h0.m4284o(view.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1881f0);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC1881f0.f7812c.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1881f0);
            if (AbstractC1900k0.m4315b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1881f0);
            }
        }
    }
}
