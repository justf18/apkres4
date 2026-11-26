package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.recyclerview.widget.C0343b;
import p048g.AbstractC0836a;
import p080k.ViewTreeObserverOnGlobalLayoutListenerC1145d;
import p087l.AbstractC1241e0;
import p087l.AbstractC1246f0;
import p087l.C1231c0;
import p087l.C1256h0;
import p087l.C1271k0;
import p087l.InterfaceC1276l0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: k */
    public static final int[] f347k = {R.attr.spinnerMode};

    /* renamed from: c */
    public final C0343b f348c;

    /* renamed from: d */
    public final Context f349d;

    /* renamed from: e */
    public final C1231c0 f350e;

    /* renamed from: f */
    public SpinnerAdapter f351f;

    /* renamed from: g */
    public final boolean f352g;

    /* renamed from: h */
    public final InterfaceC1276l0 f353h;

    /* renamed from: i */
    public int f354i;

    /* renamed from: j */
    public final Rect f355j;

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final int m220a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i7 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f355j;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        return interfaceC1276l0 != null ? interfaceC1276l0.mo3161a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        return interfaceC1276l0 != null ? interfaceC1276l0.mo3170n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f353h != null ? this.f354i : super.getDropDownWidth();
    }

    public final InterfaceC1276l0 getInternalPopup() {
        return this.f353h;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        return interfaceC1276l0 != null ? interfaceC1276l0.mo3163d() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f349d;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        return interfaceC1276l0 != null ? interfaceC1276l0.mo3171o() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 == null || !interfaceC1276l0.mo3162b()) {
            return;
        }
        interfaceC1276l0.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (this.f353h == null || View.MeasureSpec.getMode(i7) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m220a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i7)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C1271k0 c1271k0 = (C1271k0) parcelable;
        super.onRestoreInstanceState(c1271k0.getSuperState());
        if (!c1271k0.f6322c || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1145d(3, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C1271k0 c1271k0 = new C1271k0(super.onSaveInstanceState());
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        c1271k0.f6322c = interfaceC1276l0 != null && interfaceC1276l0.mo3162b();
        return c1271k0;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1231c0 c1231c0 = this.f350e;
        if (c1231c0 == null || !c1231c0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 == null) {
            return super.performClick();
        }
        if (interfaceC1276l0.mo3162b()) {
            return true;
        }
        interfaceC1276l0.mo3169m(AbstractC1241e0.m3152b(this), AbstractC1241e0.m3151a(this));
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i7) {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 == null) {
            super.setDropDownHorizontalOffset(i7);
        } else {
            interfaceC1276l0.mo3167k(i7);
            interfaceC1276l0.mo3168l(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i7) {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 != null) {
            interfaceC1276l0.mo3166j(i7);
        } else {
            super.setDropDownVerticalOffset(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i7) {
        if (this.f353h != null) {
            this.f354i = i7;
        } else {
            super.setDropDownWidth(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 != null) {
            interfaceC1276l0.mo3165i(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i7) {
        setPopupBackgroundDrawable(AbstractC0836a.m2463H(getPopupContext(), i7));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 != null) {
            interfaceC1276l0.mo3164g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f348c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f352g) {
            this.f351f = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC1276l0 interfaceC1276l0 = this.f353h;
        if (interfaceC1276l0 != null) {
            Context context = this.f349d;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C1256h0 c1256h0 = new C1256h0();
            c1256h0.f6266c = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c1256h0.f6267d = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC1246f0.m3160a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC1276l0.mo3172p(c1256h0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r12, android.util.AttributeSet r13, int r14) throws java.lang.Throwable {
        /*
            r11 = this;
            r11.<init>(r12, r13, r14)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r11.f355j = r0
            android.content.Context r0 = r11.getContext()
            p087l.AbstractC1337y2.m3270a(r11, r0)
            int[] r0 = p032e.AbstractC0735a.f4734x
            androidx.emoji2.text.u r1 = androidx.emoji2.text.C0241u.m845P(r12, r13, r0, r14)
            java.lang.Object r2 = r1.f1450e
            android.content.res.TypedArray r2 = (android.content.res.TypedArray) r2
            androidx.recyclerview.widget.b r3 = new androidx.recyclerview.widget.b
            r3.<init>(r11)
            r11.f348c = r3
            r3 = 4
            r4 = 0
            int r3 = r2.getResourceId(r3, r4)
            if (r3 == 0) goto L32
            j.e r5 = new j.e
            r5.<init>(r12, r3)
            r11.f349d = r5
            goto L34
        L32:
            r11.f349d = r12
        L34:
            r3 = -1
            r5 = 0
            int[] r6 = androidx.appcompat.widget.AppCompatSpinner.f347k     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            android.content.res.TypedArray r6 = r12.obtainStyledAttributes(r13, r6, r14, r4)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            boolean r7 = r6.hasValue(r4)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L58
            if (r7 == 0) goto L4a
            int r3 = r6.getInt(r4, r4)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L58
            goto L4a
        L47:
            r12 = move-exception
            r5 = r6
            goto L52
        L4a:
            r6.recycle()
            goto L5b
        L4e:
            r12 = move-exception
            goto L52
        L50:
            r6 = r5
            goto L58
        L52:
            if (r5 == 0) goto L57
            r5.recycle()
        L57:
            throw r12
        L58:
            if (r6 == 0) goto L5b
            goto L4a
        L5b:
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L95
            if (r3 == r7) goto L62
            goto La2
        L62:
            l.j0 r3 = new l.j0
            android.content.Context r8 = r11.f349d
            r3.<init>(r11, r8, r13, r14)
            android.content.Context r8 = r11.f349d
            androidx.emoji2.text.u r0 = androidx.emoji2.text.C0241u.m845P(r8, r13, r0, r14)
            java.lang.Object r8 = r0.f1450e
            android.content.res.TypedArray r8 = (android.content.res.TypedArray) r8
            r9 = 3
            r10 = -2
            int r8 = r8.getLayoutDimension(r9, r10)
            r11.f354i = r8
            android.graphics.drawable.Drawable r8 = r0.m847A(r7)
            r3.m3280i(r8)
            java.lang.String r6 = r2.getString(r6)
            r3.f6285E = r6
            r0.m863S()
            r11.f353h = r3
            l.c0 r0 = new l.c0
            r0.<init>(r11, r11, r3)
            r11.f350e = r0
            goto La2
        L95:
            l.g0 r0 = new l.g0
            r0.<init>(r11)
            r11.f353h = r0
            java.lang.String r3 = r2.getString(r6)
            r0.f6251e = r3
        La2:
            java.lang.CharSequence[] r0 = r2.getTextArray(r4)
            if (r0 == 0) goto Lb9
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r12, r3, r0)
            r12 = 2131427444(0x7f0b0074, float:1.8476504E38)
            r2.setDropDownViewResource(r12)
            r11.setAdapter(r2)
        Lb9:
            r1.m863S()
            r11.f352g = r7
            android.widget.SpinnerAdapter r12 = r11.f351f
            if (r12 == 0) goto Lc7
            r11.setAdapter(r12)
            r11.f351f = r5
        Lc7:
            androidx.recyclerview.widget.b r12 = r11.f348c
            r12.m1240k(r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
