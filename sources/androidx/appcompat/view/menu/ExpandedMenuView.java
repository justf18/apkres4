package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.emoji2.text.C0241u;
import p080k.C1159o;
import p080k.InterfaceC1142b0;
import p080k.InterfaceC1156l;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC1156l, InterfaceC1142b0, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public static final int[] f209d = {R.attr.background, R.attr.divider};

    /* renamed from: c */
    public MenuC1157m f210c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // p080k.InterfaceC1156l
    /* renamed from: a */
    public final boolean mo187a(C1159o c1159o) {
        return this.f210c.m3034q(c1159o, null, 0);
    }

    @Override // p080k.InterfaceC1142b0
    /* renamed from: c */
    public final void mo188c(MenuC1157m menuC1157m) {
        this.f210c = menuC1157m;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        mo187a((C1159o) getAdapter().getItem(i7));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, f209d, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0241uM845P.m847A(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0241uM845P.m847A(1));
        }
        c0241uM845P.m863S();
    }
}
