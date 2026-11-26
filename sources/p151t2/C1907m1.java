package p151t2;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.p008ui.platform.C0170o2;
import com.sekolah.cbt.R;
import java.util.List;
import p027d2.C0703g;
import p068i3.C1006a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.m1 */
/* loaded from: classes.dex */
public final class C1907m1 extends AbstractC1916p1 {

    /* renamed from: e */
    public static final PathInterpolator f7832e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f */
    public static final C1006a f7833f = new C1006a(0);

    /* renamed from: g */
    public static final DecelerateInterpolator f7834g = new DecelerateInterpolator();

    /* renamed from: e */
    public static void m4332e(View view) {
        C0703g c0703gM4337j = m4337j(view);
        if (c0703gM4337j != null) {
            ((View) c0703gM4337j.f4430d).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                m4332e(viewGroup.getChildAt(i7));
            }
        }
    }

    /* renamed from: f */
    public static void m4333f(View view, WindowInsets windowInsets, boolean z6) {
        C0703g c0703gM4337j = m4337j(view);
        if (c0703gM4337j != null) {
            c0703gM4337j.f4429c = windowInsets;
            if (!z6) {
                View view2 = (View) c0703gM4337j.f4430d;
                int[] iArr = (int[]) c0703gM4337j.f4431e;
                view2.getLocationOnScreen(iArr);
                z6 = true;
                c0703gM4337j.f4427a = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                m4333f(viewGroup.getChildAt(i7), windowInsets, z6);
            }
        }
    }

    /* renamed from: g */
    public static void m4334g(View view, C1879e2 c1879e2, List list) {
        C0703g c0703gM4337j = m4337j(view);
        if (c0703gM4337j != null) {
            c0703gM4337j.m2248b(c1879e2, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                m4334g(viewGroup.getChildAt(i7), c1879e2, list);
            }
        }
    }

    /* renamed from: h */
    public static void m4335h(View view, C0170o2 c0170o2) {
        C0703g c0703gM4337j = m4337j(view);
        if (c0703gM4337j != null) {
            View view2 = (View) c0703gM4337j.f4430d;
            int[] iArr = (int[]) c0703gM4337j.f4431e;
            view2.getLocationOnScreen(iArr);
            int i7 = c0703gM4337j.f4427a - iArr[1];
            c0703gM4337j.f4428b = i7;
            view2.setTranslationY(i7);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m4335h(viewGroup.getChildAt(i8), c0170o2);
            }
        }
    }

    /* renamed from: i */
    public static WindowInsets m4336i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: j */
    public static C0703g m4337j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC1904l1) {
            return ((ViewOnApplyWindowInsetsListenerC1904l1) tag).f7827a;
        }
        return null;
    }
}
