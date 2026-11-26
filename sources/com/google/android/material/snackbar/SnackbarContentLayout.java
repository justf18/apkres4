package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: c */
    public TextView f3770c;

    /* renamed from: d */
    public Button f3771d;

    /* renamed from: e */
    public int f3772e;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final boolean m2016a(int i7, int i8, int i9) {
        boolean z6;
        if (i7 != getOrientation()) {
            setOrientation(i7);
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f3770c.getPaddingTop() == i8 && this.f3770c.getPaddingBottom() == i9) {
            return z6;
        }
        TextView textView = this.f3770c;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1893i0.m4301g(textView)) {
            AbstractC1893i0.m4305k(textView, AbstractC1893i0.m4300f(textView), i8, AbstractC1893i0.m4299e(textView), i9);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i8, textView.getPaddingRight(), i9);
        return true;
    }

    public Button getActionView() {
        return this.f3771d;
    }

    public TextView getMessageView() {
        return this.f3770c;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f3770c = (TextView) findViewById(R.id.snackbar_text);
        this.f3771d = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) throws Resources.NotFoundException {
        super.onMeasure(i7, i8);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f3770c.getLayout();
        boolean z6 = layout != null && layout.getLineCount() > 1;
        if (!z6 || this.f3772e <= 0 || this.f3771d.getMeasuredWidth() <= this.f3772e) {
            if (!z6) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m2016a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m2016a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i7, i8);
    }

    public void setMaxInlineActionWidth(int i7) {
        this.f3772e = i7;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC1593j.m3772f0(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8731b);
    }
}
