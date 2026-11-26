package p129q2;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.widget.OverScroller;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import p005a4.RunnableC0049c;
import p151t2.AbstractC1889h0;
import p151t2.C1907m1;
import p151t2.C1919q1;
import p184y3.AbstractC2202g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.j */
/* loaded from: classes.dex */
public final class RunnableC1704j implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f7326c = 0;

    /* renamed from: d */
    public Object f7327d;

    /* renamed from: e */
    public Object f7328e;

    /* renamed from: f */
    public Object f7329f;

    public /* synthetic */ RunnableC1704j() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        OverScroller overScroller;
        switch (this.f7326c) {
            case 0:
                try {
                    objCall = ((CallableC1697c) this.f7327d).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.f7329f).post(new RunnableC0049c(8, (C1698d) this.f7328e, objCall));
                break;
            case 1:
                C1907m1.m4335h((View) this.f7327d, (C0170o2) this.f7328e);
                ((ValueAnimator) this.f7329f).start();
                break;
            default:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f7327d;
                AbstractC2202g abstractC2202g = (AbstractC2202g) this.f7329f;
                View view = (View) this.f7328e;
                if (view != null && (overScroller = abstractC2202g.f9062f) != null) {
                    if (!overScroller.computeScrollOffset()) {
                        AppBarLayout appBarLayout = (AppBarLayout) view;
                        ((AppBarLayout.BaseBehavior) abstractC2202g).m1809F(coordinatorLayout, appBarLayout);
                        if (appBarLayout.f3064n) {
                            appBarLayout.m1801e(appBarLayout.m1802f(AppBarLayout.BaseBehavior.m1804C(coordinatorLayout)));
                            break;
                        }
                    } else {
                        abstractC2202g.m4875A(coordinatorLayout, view, abstractC2202g.f9062f.getCurrY());
                        AbstractC1889h0.m4282m(view, this);
                        break;
                    }
                }
                break;
        }
    }

    public RunnableC1704j(AbstractC2202g abstractC2202g, CoordinatorLayout coordinatorLayout, View view) {
        this.f7329f = abstractC2202g;
        this.f7327d = coordinatorLayout;
        this.f7328e = view;
    }

    public RunnableC1704j(View view, C1919q1 c1919q1, C0170o2 c0170o2, ValueAnimator valueAnimator) {
        this.f7327d = view;
        this.f7328e = c0170o2;
        this.f7329f = valueAnimator;
    }
}
