package p040f;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.emoji2.text.C0245y;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p072j.AbstractC1085b;
import p072j.AbstractC1096m;
import p072j.AbstractC1097n;
import p072j.AbstractC1098o;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.u */
/* loaded from: classes.dex */
public final class WindowCallbackC0793u implements Window.Callback {

    /* renamed from: c */
    public final Window.Callback f4970c;

    /* renamed from: d */
    public C0774h0 f4971d;

    /* renamed from: e */
    public boolean f4972e;

    /* renamed from: f */
    public boolean f4973f;

    /* renamed from: g */
    public boolean f4974g;

    /* renamed from: h */
    public final /* synthetic */ LayoutInflaterFactory2C0798z f4975h;

    public WindowCallbackC0793u(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, Window.Callback callback) {
        this.f4975h = layoutInflaterFactory2C0798z;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f4970c = callback;
    }

    /* renamed from: a */
    public final void m2395a(Window.Callback callback) {
        try {
            this.f4972e = true;
            callback.onContentChanged();
        } finally {
            this.f4972e = false;
        }
    }

    /* renamed from: b */
    public final boolean m2396b(int i7, Menu menu) {
        return this.f4970c.onMenuOpened(i7, menu);
    }

    /* renamed from: c */
    public final void m2397c(int i7, Menu menu) {
        this.f4970c.onPanelClosed(i7, menu);
    }

    /* renamed from: d */
    public final void m2398d(List list, Menu menu, int i7) {
        AbstractC1097n.m2967a(this.f4970c, list, menu, i7);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f4970c.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z6 = this.f4973f;
        Window.Callback callback = this.f4970c;
        return z6 ? callback.dispatchKeyEvent(keyEvent) : this.f4975h.m2415u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!this.f4970c.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4975h;
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            if (abstractC0759a == null || !abstractC0759a.mo2330i(keyCode, keyEvent)) {
                C0797y c0797y = layoutInflaterFactory2C0798z.f5015O;
                if (c0797y == null || !layoutInflaterFactory2C0798z.m2406F(c0797y, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C0798z.f5015O == null) {
                        C0797y c0797yM2420z = layoutInflaterFactory2C0798z.m2420z(0);
                        layoutInflaterFactory2C0798z.m2407G(c0797yM2420z, keyEvent);
                        boolean zM2406F = layoutInflaterFactory2C0798z.m2406F(c0797yM2420z, keyEvent.getKeyCode(), keyEvent);
                        c0797yM2420z.f4991k = false;
                        if (zM2406F) {
                        }
                    }
                    return false;
                }
                C0797y c0797y2 = layoutInflaterFactory2C0798z.f5015O;
                if (c0797y2 != null) {
                    c0797y2.f4992l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f4970c.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f4970c.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f4970c.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f4970c.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f4970c.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f4970c.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f4972e) {
            this.f4970c.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0 || (menu instanceof MenuC1157m)) {
            return this.f4970c.onCreatePanelMenu(i7, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i7) {
        C0774h0 c0774h0 = this.f4971d;
        if (c0774h0 != null) {
            View view = i7 == 0 ? new View(c0774h0.f4902c.f4905a.f6324a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f4970c.onCreatePanelView(i7);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f4970c.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        return this.f4970c.onMenuItemSelected(i7, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i7, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2396b(i7, menu);
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4975h;
        if (i7 == 108) {
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            if (abstractC0759a != null) {
                abstractC0759a.mo2324c(true);
            }
        } else {
            layoutInflaterFactory2C0798z.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i7, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f4974g) {
            this.f4970c.onPanelClosed(i7, menu);
            return;
        }
        m2397c(i7, menu);
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4975h;
        if (i7 == 108) {
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            if (abstractC0759a != null) {
                abstractC0759a.mo2324c(false);
                return;
            }
            return;
        }
        if (i7 == 0) {
            C0797y c0797yM2420z = layoutInflaterFactory2C0798z.m2420z(i7);
            if (c0797yM2420z.f4993m) {
                layoutInflaterFactory2C0798z.m2414s(c0797yM2420z, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z6) {
        AbstractC1098o.m2968a(this.f4970c, z6);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i7, View view, Menu menu) {
        MenuC1157m menuC1157m = menu instanceof MenuC1157m ? (MenuC1157m) menu : null;
        if (i7 == 0 && menuC1157m == null) {
            return false;
        }
        if (menuC1157m != null) {
            menuC1157m.f6021x = true;
        }
        C0774h0 c0774h0 = this.f4971d;
        if (c0774h0 != null && i7 == 0) {
            C0776i0 c0776i0 = c0774h0.f4902c;
            if (!c0776i0.f4908d) {
                c0776i0.f4905a.f6335l = true;
                c0776i0.f4908d = true;
            }
        }
        boolean zOnPreparePanel = this.f4970c.onPreparePanel(i7, view, menu);
        if (menuC1157m != null) {
            menuC1157m.f6021x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i7) {
        MenuC1157m menuC1157m = this.f4975h.m2420z(0).f4988h;
        if (menuC1157m != null) {
            m2398d(list, menuC1157m, i7);
        } else {
            m2398d(list, menu, i7);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC1096m.m2965a(this.f4970c, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f4970c.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z6) {
        this.f4970c.onWindowFocusChanged(z6);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i7 != 0) {
            return AbstractC1096m.m2966b(this.f4970c, callback, i7);
        }
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4975h;
        C0245y c0245y = new C0245y(layoutInflaterFactory2C0798z.f5037m, callback);
        AbstractC1085b abstractC1085bMo2386l = layoutInflaterFactory2C0798z.mo2386l(c0245y);
        if (abstractC1085bMo2386l != null) {
            return c0245y.m893b(abstractC1085bMo2386l);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f4970c.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
