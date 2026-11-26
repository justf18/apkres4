package com.google.android.material.bottomappbar;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sekolah.cbt.R;
import p043f2.C0821e;
import p138r4.AbstractC1769e0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC0574a implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ BottomAppBar.Behavior f3181a;

    public ViewOnLayoutChangeListenerC0574a(BottomAppBar.Behavior behavior) {
        this.f3181a = behavior;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        BottomAppBar.Behavior behavior = this.f3181a;
        Rect rect = behavior.f3177l;
        BottomAppBar bottomAppBar = (BottomAppBar) behavior.f3178m.get();
        if (bottomAppBar != null) {
            int i15 = bottomAppBar.f3160g0;
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    rect.set(0, 0, floatingActionButton.getMeasuredWidth(), floatingActionButton.getMeasuredHeight());
                    floatingActionButton.m1965j(rect);
                    int iHeight = rect.height();
                    bottomAppBar.m1849J(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f2964e.mo1734a(new RectF(rect)));
                    height = iHeight;
                }
                C0821e c0821e = (C0821e) view.getLayoutParams();
                if (behavior.f3179n == 0) {
                    if (bottomAppBar.f3159f0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c0821e).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c0821e).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0821e).rightMargin = bottomAppBar.getRightInset();
                    if (AbstractC1769e0.m4091l(view)) {
                        ((ViewGroup.MarginLayoutParams) c0821e).leftMargin += i15;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0821e).rightMargin += i15;
                    }
                }
                int i16 = BottomAppBar.f3152x0;
                bottomAppBar.m1848I();
                return;
            }
        }
        view.removeOnLayoutChangeListener(this);
    }
}
