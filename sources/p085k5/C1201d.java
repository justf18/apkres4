package p085k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;
import p130q3.AbstractC1721q;
import p130q3.C1722r;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k5.d */
/* loaded from: classes.dex */
public final class C1201d extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f6155a;

    /* renamed from: b */
    public final View f6156b;

    /* renamed from: c */
    public boolean f6157c;

    public C1201d(View view, boolean z6) {
        this.f6155a = 0;
        this.f6157c = z6;
        this.f6156b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6155a) {
            case 0:
                if (!this.f6157c) {
                    this.f6156b.setVisibility(4);
                    break;
                }
                break;
            default:
                C1722r c1722r = AbstractC1721q.f7394a;
                View view = this.f6156b;
                c1722r.mo3813m0(view, 1.0f);
                if (this.f6157c) {
                    view.setLayerType(0, null);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i7 = this.f6155a;
        View view = this.f6156b;
        switch (i7) {
            case 0:
                if (this.f6157c) {
                    view.setVisibility(0);
                    break;
                }
                break;
            default:
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1889h0.m4277h(view) && view.getLayerType() == 0) {
                    this.f6157c = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
        }
    }

    public C1201d(View view) {
        this.f6155a = 1;
        this.f6157c = false;
        this.f6156b = view;
    }
}
