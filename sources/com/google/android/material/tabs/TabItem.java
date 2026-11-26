package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.emoji2.text.C0241u;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: c */
    public final CharSequence f3778c;

    /* renamed from: d */
    public final Drawable f3779d;

    /* renamed from: e */
    public final int f3780e;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0241u c0241uM844O = C0241u.m844O(context, attributeSet, AbstractC2085a.f8262c0);
        TypedArray typedArray = (TypedArray) c0241uM844O.f1450e;
        this.f3778c = typedArray.getText(2);
        this.f3779d = c0241uM844O.m847A(0);
        this.f3780e = typedArray.getResourceId(1, 0);
        c0241uM844O.m863S();
    }
}
