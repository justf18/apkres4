package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: c */
    public final boolean f3368c;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AbstractC0602z.m1951c(null);
        if (C0592p.m1940B(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.sekolah.cbt.R.id.cancel_button);
            setNextFocusRightId(com.sekolah.cbt.R.id.confirm_button);
        }
        this.f3368c = C0592p.m1940B(getContext(), com.sekolah.cbt.R.attr.nestedScrollable);
        AbstractC1945z0.m4474p(this, new C0583g(2));
    }

    /* renamed from: a */
    public final C0595s m1936a() {
        return (C0595s) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (C0595s) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((C0595s) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C0595s c0595s = (C0595s) super.getAdapter();
        c0595s.getClass();
        int iMax = Math.max(c0595s.m1946a(), getFirstVisiblePosition());
        int iMin = Math.min(c0595s.m1948c(), getLastVisiblePosition());
        c0595s.getItem(iMax);
        c0595s.getItem(iMin);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z6, int i7, Rect rect) {
        if (!z6) {
            super.onFocusChanged(false, i7, rect);
            return;
        }
        if (i7 == 33) {
            setSelection(((C0595s) super.getAdapter()).m1948c());
        } else if (i7 == 130) {
            setSelection(((C0595s) super.getAdapter()).m1946a());
        } else {
            super.onFocusChanged(true, i7, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (!super.onKeyDown(i7, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((C0595s) super.getAdapter()).m1946a()) {
            return true;
        }
        if (19 != i7) {
            return false;
        }
        setSelection(((C0595s) super.getAdapter()).m1946a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i7, int i8) {
        if (!this.f3368c) {
            super.onMeasure(i7, i8);
            return;
        }
        super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i7) {
        if (i7 < ((C0595s) super.getAdapter()).m1946a()) {
            super.setSelection(((C0595s) super.getAdapter()).m1946a());
        } else {
            super.setSelection(i7);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (C0595s) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C0595s)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C0595s.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
