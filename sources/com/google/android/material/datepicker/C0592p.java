package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m;
import com.google.android.material.internal.CheckableImageButton;
import com.sekolah.cbt.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p048g.AbstractC0836a;
import p090l2.AbstractC1351a;
import p092l4.ViewOnTouchListenerC1377a;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p151t2.AbstractC1894i1;
import p151t2.AbstractC1898j1;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1883f2;
import p151t2.C1887g2;
import p151t2.C1891h2;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes.dex */
public final class C0592p<S> extends DialogInterfaceOnCancelListenerC0271m {

    /* renamed from: A0 */
    public C0529j f3416A0;

    /* renamed from: B0 */
    public boolean f3417B0;

    /* renamed from: C0 */
    public CharSequence f3418C0;

    /* renamed from: D0 */
    public CharSequence f3419D0;

    /* renamed from: g0 */
    public final LinkedHashSet f3420g0;

    /* renamed from: h0 */
    public final LinkedHashSet f3421h0;

    /* renamed from: i0 */
    public int f3422i0;

    /* renamed from: j0 */
    public AbstractC0599w f3423j0;

    /* renamed from: k0 */
    public C0577b f3424k0;

    /* renamed from: l0 */
    public C0589m f3425l0;

    /* renamed from: m0 */
    public int f3426m0;

    /* renamed from: n0 */
    public CharSequence f3427n0;

    /* renamed from: o0 */
    public boolean f3428o0;

    /* renamed from: p0 */
    public int f3429p0;

    /* renamed from: q0 */
    public int f3430q0;

    /* renamed from: r0 */
    public CharSequence f3431r0;

    /* renamed from: s0 */
    public int f3432s0;

    /* renamed from: t0 */
    public CharSequence f3433t0;

    /* renamed from: u0 */
    public int f3434u0;

    /* renamed from: v0 */
    public CharSequence f3435v0;

    /* renamed from: w0 */
    public int f3436w0;

    /* renamed from: x0 */
    public CharSequence f3437x0;

    /* renamed from: y0 */
    public TextView f3438y0;

    /* renamed from: z0 */
    public CheckableImageButton f3439z0;

    public C0592p() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f3420g0 = new LinkedHashSet();
        this.f3421h0 = new LinkedHashSet();
    }

    /* renamed from: A */
    public static int m1939A(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarM1950b = AbstractC0602z.m1950b();
        calendarM1950b.set(5, 1);
        Calendar calendarM1949a = AbstractC0602z.m1949a(calendarM1950b);
        calendarM1949a.get(2);
        calendarM1949a.get(1);
        int maximum = calendarM1949a.getMaximum(7);
        calendarM1949a.getActualMaximum(5);
        calendarM1949a.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    /* renamed from: B */
    public static boolean m1940B(Context context, int i7) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC1593j.m3773g0(context, R.attr.materialCalendarStyle, C0589m.class.getCanonicalName()).data, new int[]{i7});
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z6;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: h */
    public final void mo963h(Bundle bundle) throws Resources.NotFoundException {
        super.mo963h(bundle);
        if (bundle == null) {
            bundle = this.f1669h;
        }
        this.f3422i0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f3424k0 = (C0577b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f3426m0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f3427n0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f3429p0 = bundle.getInt("INPUT_MODE_KEY");
        this.f3430q0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f3431r0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f3432s0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f3433t0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f3434u0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f3435v0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f3436w0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f3437x0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f3427n0;
        if (text == null) {
            text = m1001u().getResources().getText(this.f3426m0);
        }
        this.f3418C0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f3419D0 = text;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: i */
    public final View mo997i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.f3428o0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f3428o0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m1939A(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m1939A(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1900k0.m4319f(textView, 1);
        this.f3439z0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f3438y0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f3439z0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f3439z0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, AbstractC0836a.m2463H(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AbstractC0836a.m2463H(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f3439z0.setChecked(this.f3429p0 != 0);
        AbstractC1945z0.m4474p(this.f3439z0, null);
        CheckableImageButton checkableImageButton2 = this.f3439z0;
        this.f3439z0.setContentDescription(this.f3429p0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f3439z0.setOnClickListener(new ViewOnClickListenerC0590n(0, this));
        m1941z();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: m */
    public final void mo967m(Bundle bundle) {
        super.mo967m(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f3422i0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        C0577b c0577b = this.f3424k0;
        C0575a c0575a = new C0575a();
        int i7 = C0575a.f3369b;
        int i8 = C0575a.f3369b;
        long j7 = c0577b.f3372c.f3447h;
        long j8 = c0577b.f3373d.f3447h;
        c0575a.f3370a = Long.valueOf(c0577b.f3375f.f3447h);
        int i9 = c0577b.f3376g;
        C0580d c0580d = c0577b.f3374e;
        C0589m c0589m = this.f3425l0;
        C0594r c0594r = c0589m == null ? null : c0589m.f3402W;
        if (c0594r != null) {
            c0575a.f3370a = Long.valueOf(c0594r.f3447h);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", c0580d);
        C0594r c0594rM1943b = C0594r.m1943b(j7);
        C0594r c0594rM1943b2 = C0594r.m1943b(j8);
        C0580d c0580d2 = (C0580d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l7 = c0575a.f3370a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C0577b(c0594rM1943b, c0594rM1943b2, c0580d2, l7 == null ? null : C0594r.m1943b(l7.longValue()), i9));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f3426m0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f3427n0);
        bundle.putInt("INPUT_MODE_KEY", this.f3429p0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f3430q0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f3431r0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f3432s0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f3433t0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f3434u0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f3435v0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f3436w0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f3437x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: n */
    public final void mo968n() throws Resources.NotFoundException {
        C1883f2 c1887g2;
        C1883f2 c1887g22;
        super.mo968n();
        Dialog dialog = this.f1612c0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f3428o0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f3416A0);
            if (!this.f3417B0) {
                View viewFindViewById = m1002v().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListM2462G = AbstractC0836a.m2462G(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListM2462G != null ? Integer.valueOf(colorStateListM2462G.getDefaultColor()) : null;
                int i7 = Build.VERSION.SDK_INT;
                boolean z6 = false;
                boolean z7 = numValueOf == null || numValueOf.intValue() == 0;
                int iM2461F = AbstractC0836a.m2461F(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z7) {
                    numValueOf = Integer.valueOf(iM2461F);
                }
                if (i7 >= 30) {
                    AbstractC1898j1.m4310a(window, false);
                } else {
                    AbstractC1894i1.m4306a(window, false);
                }
                window.getContext();
                int iM3329e = i7 < 27 ? AbstractC1351a.m3329e(AbstractC0836a.m2461F(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iM3329e);
                boolean z8 = AbstractC0836a.m2468N(0) || AbstractC0836a.m2468N(numValueOf.intValue());
                C1732b c1732b = new C1732b(window.getDecorView());
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 30) {
                    C1891h2 c1891h2 = new C1891h2(window.getInsetsController(), c1732b);
                    c1891h2.f7819m = window;
                    c1887g2 = c1891h2;
                } else {
                    c1887g2 = i8 >= 26 ? new C1887g2(window, c1732b) : new C1883f2(window, c1732b);
                }
                c1887g2.mo3811i0(z8);
                boolean zM2468N = AbstractC0836a.m2468N(iM2461F);
                if (AbstractC0836a.m2468N(iM3329e) || (iM3329e == 0 && zM2468N)) {
                    z6 = true;
                }
                C1732b c1732b2 = new C1732b(window.getDecorView());
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 30) {
                    C1891h2 c1891h22 = new C1891h2(window.getInsetsController(), c1732b2);
                    c1891h22.f7819m = window;
                    c1887g22 = c1891h22;
                } else {
                    c1887g22 = i9 >= 26 ? new C1887g2(window, c1732b2) : new C1883f2(window, c1732b2);
                }
                c1887g22.mo3810h0(z6);
                C0591o c0591o = new C0591o(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1909n0.m4358u(viewFindViewById, c0591o);
                this.f3417B0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m1001u().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f3416A0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.f1612c0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new ViewOnTouchListenerC1377a(dialog2, rect));
        }
        m1001u();
        int i10 = this.f3422i0;
        if (i10 == 0) {
            m1941z();
            throw null;
        }
        m1941z();
        C0577b c0577b = this.f3424k0;
        C0589m c0589m = new C0589m();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c0577b);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", c0577b.f3375f);
        c0589m.m1004x(bundle);
        this.f3425l0 = c0589m;
        AbstractC0599w abstractC0599w = c0589m;
        if (this.f3429p0 == 1) {
            m1941z();
            C0577b c0577b2 = this.f3424k0;
            AbstractC0599w c0593q = new C0593q();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i10);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c0577b2);
            c0593q.m1004x(bundle2);
            abstractC0599w = c0593q;
        }
        this.f3423j0 = abstractC0599w;
        this.f3438y0.setText((this.f3429p0 == 1 && m1001u().getResources().getConfiguration().orientation == 2) ? this.f3419D0 : this.f3418C0);
        m1941z();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: o */
    public final void mo969o() {
        this.f3423j0.f3461T.clear();
        super.mo969o();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f3420g0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f3421h0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f1652G;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m
    /* renamed from: y */
    public final Dialog mo972y() {
        Context contextM1001u = m1001u();
        m1001u();
        int i7 = this.f3422i0;
        if (i7 == 0) {
            m1941z();
            throw null;
        }
        Dialog dialog = new Dialog(contextM1001u, i7);
        Context context = dialog.getContext();
        this.f3428o0 = m1940B(context, android.R.attr.windowFullscreen);
        this.f3416A0 = new C0529j(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC2085a.f8232B, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f3416A0.m1756k(context);
        this.f3416A0.m1758m(ColorStateList.valueOf(color));
        C0529j c0529j = this.f3416A0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        c0529j.m1757l(AbstractC1909n0.m4346i(decorView));
        return dialog;
    }

    /* renamed from: z */
    public final void m1941z() {
        if (this.f1669h.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }
}
