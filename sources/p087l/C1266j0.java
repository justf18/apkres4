package p087l;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import p062h5.C0959s;
import p080k.ViewTreeObserverOnGlobalLayoutListenerC1145d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.j0 */
/* loaded from: classes.dex */
public final class C1266j0 extends C1340z1 implements InterfaceC1276l0 {

    /* renamed from: E */
    public CharSequence f6285E;

    /* renamed from: F */
    public C1256h0 f6286F;

    /* renamed from: G */
    public final Rect f6287G;

    /* renamed from: H */
    public int f6288H;

    /* renamed from: I */
    public final /* synthetic */ AppCompatSpinner f6289I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1266j0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f6289I = appCompatSpinner;
        this.f6287G = new Rect();
        this.f6509q = appCompatSpinner;
        this.f6493A = true;
        this.f6494B.setFocusable(true);
        this.f6510r = new C0959s(1, this);
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: g */
    public final void mo3164g(CharSequence charSequence) {
        this.f6285E = charSequence;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: k */
    public final void mo3167k(int i7) {
        this.f6288H = i7;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: m */
    public final void mo3169m(int i7, int i8) {
        ViewTreeObserver viewTreeObserver;
        C1334y c1334y = this.f6494B;
        boolean zIsShowing = c1334y.isShowing();
        m3186s();
        c1334y.setInputMethodMode(2);
        mo2993e();
        C1287n1 c1287n1 = this.f6497e;
        c1287n1.setChoiceMode(1);
        AbstractC1241e0.m3154d(c1287n1, i7);
        AbstractC1241e0.m3153c(c1287n1, i8);
        AppCompatSpinner appCompatSpinner = this.f6289I;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        C1287n1 c1287n12 = this.f6497e;
        if (c1334y.isShowing() && c1287n12 != null) {
            c1287n12.setListSelectionHidden(false);
            c1287n12.setSelection(selectedItemPosition);
            if (c1287n12.getChoiceMode() != 0) {
                c1287n12.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1145d viewTreeObserverOnGlobalLayoutListenerC1145d = new ViewTreeObserverOnGlobalLayoutListenerC1145d(4, this);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1145d);
        c1334y.setOnDismissListener(new C1261i0(this, viewTreeObserverOnGlobalLayoutListenerC1145d));
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: o */
    public final CharSequence mo3171o() {
        return this.f6285E;
    }

    @Override // p087l.C1340z1, p087l.InterfaceC1276l0
    /* renamed from: p */
    public final void mo3172p(ListAdapter listAdapter) {
        super.mo3172p(listAdapter);
        this.f6286F = (C1256h0) listAdapter;
    }

    /* renamed from: s */
    public final void m3186s() {
        int i7;
        AppCompatSpinner appCompatSpinner = this.f6289I;
        Rect rect = appCompatSpinner.f355j;
        C1334y c1334y = this.f6494B;
        Drawable background = c1334y.getBackground();
        if (background != null) {
            background.getPadding(rect);
            i7 = AbstractC1309r3.m3219a(appCompatSpinner) ? rect.right : -rect.left;
        } else {
            i7 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i8 = appCompatSpinner.f354i;
        if (i8 == -2) {
            int iM220a = appCompatSpinner.m220a(this.f6286F, c1334y.getBackground());
            int i9 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iM220a > i9) {
                iM220a = i9;
            }
            m3284r(Math.max(iM220a, (width - paddingLeft) - paddingRight));
        } else if (i8 == -1) {
            m3284r((width - paddingLeft) - paddingRight);
        } else {
            m3284r(i8);
        }
        this.f6500h = AbstractC1309r3.m3219a(appCompatSpinner) ? (((width - paddingRight) - this.f6499g) - this.f6288H) + i7 : paddingLeft + this.f6288H + i7;
    }
}
