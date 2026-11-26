package androidx.activity;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p013b3.C0505d;
import p021c5.C0563g;
import p028d3.C0721c;
import p028d3.C0723e;
import p040f.C0776i0;
import p080k.MenuC1157m;
import p087l.C1287n1;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p177x2.AbstractC2142i;
import p177x2.C2134a;
import p177x2.ViewOnTouchListenerC2141h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.k */
/* loaded from: classes.dex */
public final class RunnableC0071k implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f144c;

    /* renamed from: d */
    public final /* synthetic */ Object f145d;

    public /* synthetic */ RunnableC0071k(int i7, Object obj) {
        this.f144c = i7;
        this.f145d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewM787d;
        int width;
        int i7 = this.f144c;
        Object obj = this.f145d;
        switch (i7) {
            case 0:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e7) {
                    if (!TextUtils.equals(e7.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e7;
                    }
                    return;
                } catch (NullPointerException e8) {
                    if (!TextUtils.equals(e8.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e8;
                    }
                    return;
                }
            case 1:
                ((C0505d) obj).m1724o(0);
                return;
            case 2:
                C0723e c0723e = (C0723e) obj;
                DrawerLayout drawerLayout = c0723e.f4628n;
                int i8 = c0723e.f4626l.f2852o;
                int i9 = c0723e.f4625k;
                boolean z6 = i9 == 3;
                if (z6) {
                    viewM787d = drawerLayout.m787d(3);
                    width = (viewM787d != null ? -viewM787d.getWidth() : 0) + i8;
                } else {
                    viewM787d = drawerLayout.m787d(5);
                    width = drawerLayout.getWidth() - i8;
                }
                if (viewM787d != null) {
                    if (((!z6 || viewM787d.getLeft() >= width) && (z6 || viewM787d.getLeft() <= width)) || drawerLayout.m789f(viewM787d) != 0) {
                        return;
                    }
                    C0721c c0721c = (C0721c) viewM787d.getLayoutParams();
                    c0723e.f4626l.m1727r(viewM787d, width, viewM787d.getTop());
                    c0721c.f4618c = true;
                    drawerLayout.invalidate();
                    View viewM787d2 = drawerLayout.m787d(i9 == 3 ? 5 : 3);
                    if (viewM787d2 != null) {
                        drawerLayout.m785b(viewM787d2, true);
                    }
                    if (drawerLayout.f1386t) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        drawerLayout.getChildAt(i10).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.f1386t = true;
                    return;
                }
                return;
            case 3:
                C0563g c0563g = (C0563g) obj;
                c0563g.f3045c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c0563g.f3047e;
                C0505d c0505d = bottomSheetBehavior.f3202O;
                if (c0505d != null && c0505d.m1716g()) {
                    c0563g.m1790a(c0563g.f3044b);
                    return;
                } else {
                    if (bottomSheetBehavior.f3201N == 2) {
                        bottomSheetBehavior.m1862J(c0563g.f3044b);
                        return;
                    }
                    return;
                }
            case 4:
                C0776i0 c0776i0 = (C0776i0) obj;
                Window.Callback callback = c0776i0.f4906b;
                Menu menuM2352p = c0776i0.m2352p();
                MenuC1157m menuC1157m = menuM2352p instanceof MenuC1157m ? (MenuC1157m) menuM2352p : null;
                if (menuC1157m != null) {
                    menuC1157m.m3042y();
                }
                try {
                    menuM2352p.clear();
                    if (!callback.onCreatePanelMenu(0, menuM2352p) || !callback.onPreparePanel(0, null, menuM2352p)) {
                        menuM2352p.clear();
                    }
                    if (menuC1157m != null) {
                        menuC1157m.m3041x();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (menuC1157m != null) {
                        menuC1157m.m3041x();
                    }
                    throw th;
                }
            case 5:
                CheckableImageButton checkableImageButton = ((TextInputLayout) obj).f3892e.f5438i;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 6:
                C1287n1 c1287n1 = (C1287n1) obj;
                c1287n1.f6368n = null;
                c1287n1.drawableStateChanged();
                return;
            case 7:
                ((Toolbar) obj).m267v();
                return;
            case 8:
                ViewPager viewPager = (ViewPager) obj;
                viewPager.setScrollState(0);
                viewPager.m1410j();
                return;
            case 9:
                ViewOnTouchListenerC2141h viewOnTouchListenerC2141h = (ViewOnTouchListenerC2141h) obj;
                C1287n1 c1287n12 = viewOnTouchListenerC2141h.f8708e;
                C2134a c2134a = viewOnTouchListenerC2141h.f8706c;
                if (viewOnTouchListenerC2141h.f8720q) {
                    if (viewOnTouchListenerC2141h.f8718o) {
                        viewOnTouchListenerC2141h.f8718o = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c2134a.f8698e = jCurrentAnimationTimeMillis;
                        c2134a.f8700g = -1L;
                        c2134a.f8699f = jCurrentAnimationTimeMillis;
                        c2134a.f8701h = 0.5f;
                    }
                    if ((c2134a.f8700g > 0 && AnimationUtils.currentAnimationTimeMillis() > c2134a.f8700g + c2134a.f8702i) || !viewOnTouchListenerC2141h.m4769e()) {
                        viewOnTouchListenerC2141h.f8720q = false;
                        return;
                    }
                    if (viewOnTouchListenerC2141h.f8719p) {
                        viewOnTouchListenerC2141h.f8719p = false;
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                        c1287n12.onTouchEvent(motionEventObtain2);
                        motionEventObtain2.recycle();
                    }
                    if (c2134a.f8699f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM4751a = c2134a.m4751a(jCurrentAnimationTimeMillis2);
                    long j7 = jCurrentAnimationTimeMillis2 - c2134a.f8699f;
                    c2134a.f8699f = jCurrentAnimationTimeMillis2;
                    AbstractC2142i.m4771b(viewOnTouchListenerC2141h.f8722s, (int) (j7 * ((fM4751a * 4.0f) + ((-4.0f) * fM4751a * fM4751a)) * c2134a.f8697d));
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1889h0.m4282m(c1287n12, this);
                    return;
                }
                return;
            default:
                Carousel carousel = (Carousel) obj;
                carousel.f1012q.setProgress(0.0f);
                carousel.getClass();
                carousel.getClass();
                int i11 = carousel.f1011p;
                throw null;
        }
    }
}
