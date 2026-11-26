package p085k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.compose.p008ui.platform.C0170o2;
import p121p1.AbstractC1593j;
import p123p4.AbstractC1628r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k5.b */
/* loaded from: classes.dex */
public final class C1199b extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f6148a = 1;

    /* renamed from: b */
    public final /* synthetic */ boolean f6149b;

    /* renamed from: c */
    public final /* synthetic */ Object f6150c;

    /* renamed from: d */
    public final /* synthetic */ Object f6151d;

    public C1199b(boolean z6, View view, View view2) {
        this.f6149b = z6;
        this.f6150c = view;
        this.f6151d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6148a) {
            case 0:
                View view = (View) this.f6151d;
                if (!this.f6149b) {
                    ((View) this.f6150c).setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                    break;
                }
                break;
            default:
                AbstractC1628r abstractC1628r = (AbstractC1628r) this.f6151d;
                abstractC1628r.f7114r = 0;
                abstractC1628r.f7108l = null;
                C0170o2 c0170o2 = (C0170o2) this.f6150c;
                if (c0170o2 != null) {
                    ((AbstractC1593j) c0170o2.f862d).mo1730W();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f6148a) {
            case 0:
                View view = (View) this.f6151d;
                if (this.f6149b) {
                    ((View) this.f6150c).setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                    break;
                }
                break;
            default:
                AbstractC1628r abstractC1628r = (AbstractC1628r) this.f6151d;
                abstractC1628r.f7118v.m1974a(0, this.f6149b);
                abstractC1628r.f7114r = 2;
                abstractC1628r.f7108l = animator;
                break;
        }
    }

    public C1199b(AbstractC1628r abstractC1628r, boolean z6, C0170o2 c0170o2) {
        this.f6151d = abstractC1628r;
        this.f6149b = z6;
        this.f6150c = c0170o2;
    }
}
