package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p043f2.AbstractC0818b;
import p085k5.ViewTreeObserverOnPreDrawListenerC1198a;
import p115o4.InterfaceC1547a;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends AbstractC0818b {

    /* renamed from: c */
    public int f3977c = 0;

    public ExpandableBehavior() {
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: f */
    public abstract boolean mo1822f(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p043f2.AbstractC0818b
    /* renamed from: h */
    public final boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (InterfaceC1547a) view2;
        boolean z6 = ((FloatingActionButton) obj).f3503q.f6201a;
        if (z6) {
            int i7 = this.f3977c;
            if (i7 != 0 && i7 != 2) {
                return false;
            }
        } else if (this.f3977c != 1) {
            return false;
        }
        this.f3977c = z6 ? 1 : 2;
        mo2074w((View) obj, view, z6, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        InterfaceC1547a interfaceC1547a;
        int i8;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(view)) {
            ArrayList arrayListM750o = coordinatorLayout.m750o(view);
            int size = arrayListM750o.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    interfaceC1547a = null;
                    break;
                }
                View view2 = (View) arrayListM750o.get(i9);
                if (mo1822f(view, view2)) {
                    interfaceC1547a = (InterfaceC1547a) view2;
                    break;
                }
                i9++;
            }
            if (interfaceC1547a != null) {
                boolean z6 = ((FloatingActionButton) interfaceC1547a).f3503q.f6201a;
                if (!z6 ? this.f3977c == 1 : !((i8 = this.f3977c) != 0 && i8 != 2)) {
                    int i10 = z6 ? 1 : 2;
                    this.f3977c = i10;
                    view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1198a(this, view, i10, interfaceC1547a));
                }
            }
        }
        return false;
    }

    /* renamed from: w */
    public abstract void mo2074w(View view, View view2, boolean z6, boolean z7);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
