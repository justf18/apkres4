package p062h5;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.activity.RunnableC0064d;
import com.google.android.material.datepicker.ViewOnClickListenerC0590n;
import com.google.android.material.textfield.TextInputLayout;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p005a4.C0047a;
import p029d4.C0727d;
import p045f4.C0829b;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1994n;
import p158u2.InterfaceC1984d;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.j */
/* loaded from: classes.dex */
public final class C0950j extends AbstractC0955o {

    /* renamed from: e */
    public final int f5414e;

    /* renamed from: f */
    public final int f5415f;

    /* renamed from: g */
    public final TimeInterpolator f5416g;

    /* renamed from: h */
    public AutoCompleteTextView f5417h;

    /* renamed from: i */
    public final ViewOnClickListenerC0590n f5418i;

    /* renamed from: j */
    public final ViewOnFocusChangeListenerC0941a f5419j;

    /* renamed from: k */
    public final C0727d f5420k;

    /* renamed from: l */
    public boolean f5421l;

    /* renamed from: m */
    public boolean f5422m;

    /* renamed from: n */
    public boolean f5423n;

    /* renamed from: o */
    public long f5424o;

    /* renamed from: p */
    public AccessibilityManager f5425p;

    /* renamed from: q */
    public ValueAnimator f5426q;

    /* renamed from: r */
    public ValueAnimator f5427r;

    public C0950j(C0954n c0954n) {
        super(c0954n);
        this.f5418i = new ViewOnClickListenerC0590n(2, this);
        this.f5419j = new ViewOnFocusChangeListenerC0941a(this, 1);
        this.f5420k = new C0727d(1, this);
        this.f5424o = Long.MAX_VALUE;
        this.f5415f = AbstractC1593j.m3771e0(c0954n.getContext(), R.attr.motionDurationShort3, 67);
        this.f5414e = AbstractC1593j.m3771e0(c0954n.getContext(), R.attr.motionDurationShort3, 50);
        this.f5416g = AbstractC1593j.m3772f0(c0954n.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC2156a.f8730a);
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: a */
    public final void mo2640a() {
        if (this.f5425p.isTouchExplorationEnabled() && this.f5417h.getInputType() != 0 && !this.f5457d.hasFocus()) {
            this.f5417h.dismissDropDown();
        }
        this.f5417h.post(new RunnableC0064d(13, this));
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: c */
    public final int mo2641c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: d */
    public final int mo2642d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: e */
    public final View.OnFocusChangeListener mo2643e() {
        return this.f5419j;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: f */
    public final View.OnClickListener mo2644f() {
        return this.f5418i;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: h */
    public final InterfaceC1984d mo2653h() {
        return this.f5420k;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: i */
    public final boolean mo2654i(int i7) {
        return i7 != 0;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: k */
    public final boolean mo2655k() {
        return this.f5423n;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: l */
    public final void mo2646l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f5417h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC0948h(0, this));
        this.f5417h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: h5.i
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C0950j c0950j = this.f5413a;
                c0950j.f5422m = true;
                c0950j.f5424o = System.currentTimeMillis();
                c0950j.m2658s(false);
            }
        });
        this.f5417h.setThreshold(0);
        TextInputLayout textInputLayout = this.f5454a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f5425p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4288s(this.f5457d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: m */
    public final void mo2656m(C1994n c1994n) {
        if (this.f5417h.getInputType() == 0) {
            c1994n.m4540i(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26 ? c1994n.f7995a.isShowingHintText() : c1994n.m4536e(4)) {
            c1994n.m4544m(null);
        }
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: n */
    public final void mo2657n(AccessibilityEvent accessibilityEvent) {
        if (this.f5425p.isEnabled() && this.f5417h.getInputType() == 0) {
            boolean z6 = accessibilityEvent.getEventType() == 32768 && this.f5423n && !this.f5417h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z6) {
                m2659t();
                this.f5422m = true;
                this.f5424o = System.currentTimeMillis();
            }
        }
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: q */
    public final void mo2648q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5416g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f5415f);
        int i7 = 1;
        valueAnimatorOfFloat.addUpdateListener(new C0829b(i7, this));
        this.f5427r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f5414e);
        valueAnimatorOfFloat2.addUpdateListener(new C0829b(i7, this));
        this.f5426q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new C0047a(4, this));
        this.f5425p = (AccessibilityManager) this.f5456c.getSystemService("accessibility");
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: r */
    public final void mo2649r() {
        AutoCompleteTextView autoCompleteTextView = this.f5417h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f5417h.setOnDismissListener(null);
        }
    }

    /* renamed from: s */
    public final void m2658s(boolean z6) {
        if (this.f5423n != z6) {
            this.f5423n = z6;
            this.f5427r.cancel();
            this.f5426q.start();
        }
    }

    /* renamed from: t */
    public final void m2659t() {
        if (this.f5417h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f5424o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f5422m = false;
        }
        if (this.f5422m) {
            this.f5422m = false;
            return;
        }
        m2658s(!this.f5423n);
        if (!this.f5423n) {
            this.f5417h.dismissDropDown();
        } else {
            this.f5417h.requestFocus();
            this.f5417h.showDropDown();
        }
    }
}
