package p080k;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActivityChooserView;
import p087l.AbstractViewOnTouchListenerC1302q1;
import p087l.C1245f;
import p087l.C1250g;
import p087l.C1260i;
import p087l.C1270k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.b */
/* loaded from: classes.dex */
public final class C1141b extends AbstractViewOnTouchListenerC1302q1 {

    /* renamed from: l */
    public final /* synthetic */ int f5925l;

    /* renamed from: m */
    public final /* synthetic */ View f5926m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1141b(View view, View view2, int i7) {
        super(view2);
        this.f5925l = i7;
        this.f5926m = view;
    }

    @Override // p087l.AbstractViewOnTouchListenerC1302q1
    /* renamed from: b */
    public final InterfaceC1146d0 mo2989b() {
        C1245f c1245f;
        switch (this.f5925l) {
            case 0:
                AbstractC1143c abstractC1143c = ((ActionMenuItemView) this.f5926m).f203o;
                if (abstractC1143c == null || (c1245f = ((C1250g) abstractC1143c).f6248a.f6318w) == null) {
                    return null;
                }
                return c1245f.m3054a();
            case 1:
                C1245f c1245f2 = ((C1260i) this.f5926m).f6271f.f6317v;
                if (c1245f2 == null) {
                    return null;
                }
                return c1245f2.m3054a();
            default:
                return ((ActivityChooserView) this.f5926m).getListPopupWindow();
        }
    }

    @Override // p087l.AbstractViewOnTouchListenerC1302q1
    /* renamed from: c */
    public final boolean mo2990c() {
        InterfaceC1146d0 interfaceC1146d0Mo2989b;
        switch (this.f5925l) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f5926m;
                InterfaceC1156l interfaceC1156l = actionMenuItemView.f201m;
                return interfaceC1156l != null && interfaceC1156l.mo187a(actionMenuItemView.f198j) && (interfaceC1146d0Mo2989b = mo2989b()) != null && interfaceC1146d0Mo2989b.mo2992b();
            case 1:
                ((C1260i) this.f5926m).f6271f.m3190n();
                return true;
            default:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.f5926m;
                if (activityChooserView.m217b() || !activityChooserView.f308m) {
                    return true;
                }
                activityChooserView.f298c.getClass();
                throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    @Override // p087l.AbstractViewOnTouchListenerC1302q1
    /* renamed from: d */
    public boolean mo2991d() {
        switch (this.f5925l) {
            case 1:
                C1270k c1270k = ((C1260i) this.f5926m).f6271f;
                if (c1270k.f6319x != null) {
                    return false;
                }
                c1270k.m3188e();
                return true;
            case 2:
                ((ActivityChooserView) this.f5926m).m216a();
                return true;
            default:
                return super.mo2991d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1141b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f5925l = 0;
        this.f5926m = actionMenuItemView;
    }
}
