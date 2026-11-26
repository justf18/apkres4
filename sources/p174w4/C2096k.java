package p174w4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.k */
/* loaded from: classes.dex */
public final class C2096k extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f8331a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2097l f8332b;

    public /* synthetic */ C2096k(AbstractC2097l abstractC2097l, int i7) {
        this.f8331a = i7;
        this.f8332b = abstractC2097l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8331a) {
            case 1:
                super.onAnimationEnd(animator);
                AbstractC2097l abstractC2097l = this.f8332b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = abstractC2097l.f8339h;
                if (arrayList != null && !abstractC2097l.f8340i) {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((C2088c) obj).m4638a(abstractC2097l);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f8331a) {
            case 0:
                super.onAnimationStart(animator);
                AbstractC2097l abstractC2097l = this.f8332b;
                ArrayList arrayList = abstractC2097l.f8339h;
                if (arrayList != null && !abstractC2097l.f8340i) {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((C2088c) obj).m4639b(abstractC2097l);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
