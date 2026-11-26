package p151t2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p027d2.C0703g;
import p090l2.C1353c;
import p100m4.AbstractC1434a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.n1 */
/* loaded from: classes.dex */
public final class C1910n1 extends WindowInsetsAnimation$Callback {

    /* renamed from: a */
    public final C0703g f7837a;

    /* renamed from: b */
    public List f7838b;

    /* renamed from: c */
    public ArrayList f7839c;

    /* renamed from: d */
    public final HashMap f7840d;

    public C1910n1(C0703g c0703g) {
        super(0);
        this.f7840d = new HashMap();
        this.f7837a = c0703g;
    }

    /* renamed from: a */
    public final C1919q1 m4364a(WindowInsetsAnimation windowInsetsAnimation) {
        C1919q1 c1919q1 = (C1919q1) this.f7840d.get(windowInsetsAnimation);
        if (c1919q1 == null) {
            c1919q1 = new C1919q1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c1919q1.f7851a = new C1913o1(windowInsetsAnimation);
            }
            this.f7840d.put(windowInsetsAnimation, c1919q1);
        }
        return c1919q1;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        m4364a(windowInsetsAnimation);
        ((View) this.f7837a.f4430d).setTranslationY(0.0f);
        this.f7840d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        m4364a(windowInsetsAnimation);
        C0703g c0703g = this.f7837a;
        View view = (View) c0703g.f4430d;
        int[] iArr = (int[]) c0703g.f4431e;
        view.getLocationOnScreen(iArr);
        c0703g.f4427a = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f7839c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f7839c = arrayList2;
            this.f7838b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationM3447k = AbstractC1434a.m3447k(list.get(size));
            C1919q1 c1919q1M4364a = m4364a(windowInsetsAnimationM3447k);
            c1919q1M4364a.f7851a.mo4372d(windowInsetsAnimationM3447k.getFraction());
            this.f7839c.add(c1919q1M4364a);
        }
        C1879e2 c1879e2M4254h = C1879e2.m4254h(null, windowInsets);
        this.f7837a.m2248b(c1879e2M4254h, this.f7838b);
        return c1879e2M4254h.m4260g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        m4364a(windowInsetsAnimation);
        C1353c c1353cM3333c = C1353c.m3333c(bounds.getLowerBound());
        C1353c c1353cM3333c2 = C1353c.m3333c(bounds.getUpperBound());
        C0703g c0703g = this.f7837a;
        View view = (View) c0703g.f4430d;
        int[] iArr = (int[]) c0703g.f4431e;
        view.getLocationOnScreen(iArr);
        int i7 = c0703g.f4427a - iArr[1];
        c0703g.f4428b = i7;
        view.setTranslationY(i7);
        AbstractC1434a.m3450n();
        return AbstractC1434a.m3445i(c1353cM3333c.m3334d(), c1353cM3333c2.m3334d());
    }
}
