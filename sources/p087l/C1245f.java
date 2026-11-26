package p087l;

import android.content.Context;
import android.view.View;
import com.sekolah.cbt.R;
import p001a0.C0001a;
import p080k.AbstractC1165u;
import p080k.C1168x;
import p080k.MenuC1157m;
import p080k.SubMenuC1150f0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.f */
/* loaded from: classes.dex */
public final class C1245f extends C1168x {

    /* renamed from: l */
    public final /* synthetic */ int f6237l = 0;

    /* renamed from: m */
    public final /* synthetic */ C1270k f6238m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1245f(C1270k c1270k, Context context, MenuC1157m menuC1157m, View view) {
        super(context, menuC1157m, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f6238m = c1270k;
        this.f6070f = 8388613;
        C0001a c0001a = c1270k.f6321z;
        this.f6072h = c0001a;
        AbstractC1165u abstractC1165u = this.f6073i;
        if (abstractC1165u != null) {
            abstractC1165u.mo2998i(c0001a);
        }
    }

    @Override // p080k.C1168x
    /* renamed from: c */
    public final void mo3056c() {
        switch (this.f6237l) {
            case 0:
                C1270k c1270k = this.f6238m;
                c1270k.f6318w = null;
                c1270k.f6297A = 0;
                super.mo3056c();
                break;
            default:
                C1270k c1270k2 = this.f6238m;
                MenuC1157m menuC1157m = c1270k2.f6300e;
                if (menuC1157m != null) {
                    menuC1157m.m3028c(true);
                }
                c1270k2.f6317v = null;
                super.mo3056c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1245f(C1270k c1270k, Context context, SubMenuC1150f0 subMenuC1150f0, View view) {
        super(context, subMenuC1150f0, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f6238m = c1270k;
        if ((subMenuC1150f0.f5956A.f6051x & 32) != 32) {
            View view2 = c1270k.f6307l;
            this.f6069e = view2 == null ? (View) c1270k.f6305j : view2;
        }
        C0001a c0001a = c1270k.f6321z;
        this.f6072h = c0001a;
        AbstractC1165u abstractC1165u = this.f6073i;
        if (abstractC1165u != null) {
            abstractC1165u.mo2998i(c0001a);
        }
    }
}
