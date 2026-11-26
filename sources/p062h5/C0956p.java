package p062h5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.p */
/* loaded from: classes.dex */
public final class C0956p extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f5458a;

    /* renamed from: b */
    public final /* synthetic */ TextView f5459b;

    /* renamed from: c */
    public final /* synthetic */ int f5460c;

    /* renamed from: d */
    public final /* synthetic */ TextView f5461d;

    /* renamed from: e */
    public final /* synthetic */ C0958r f5462e;

    public C0956p(C0958r c0958r, int i7, TextView textView, int i8, TextView textView2) {
        this.f5462e = c0958r;
        this.f5458a = i7;
        this.f5459b = textView;
        this.f5460c = i8;
        this.f5461d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AppCompatTextView appCompatTextView;
        int i7 = this.f5458a;
        C0958r c0958r = this.f5462e;
        c0958r.f5479n = i7;
        c0958r.f5477l = null;
        TextView textView = this.f5459b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f5460c == 1 && (appCompatTextView = c0958r.f5483r) != null) {
                appCompatTextView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f5461d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f5461d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
