package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.emoji2.text.AbstractC0227g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.z */
/* loaded from: classes.dex */
public final class C0405z extends AbstractC0227g {

    /* renamed from: d */
    public final /* synthetic */ int f2213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0405z(AbstractC0386p0 abstractC0386p0, int i7) {
        super(abstractC0386p0);
        this.f2213d = i7;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: b */
    public final int mo811b(View view) {
        int right;
        int i7;
        switch (this.f2213d) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                right = view.getRight() + ((C0388q0) view.getLayoutParams()).f2138b.right;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                right = view.getBottom() + ((C0388q0) view.getLayoutParams()).f2138b.bottom;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).bottomMargin;
                break;
        }
        return right + i7;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: c */
    public final int mo812c(View view) {
        int measuredWidth;
        int i7;
        switch (this.f2213d) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                Rect rect = ((C0388q0) view.getLayoutParams()).f2138b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                Rect rect2 = ((C0388q0) view.getLayoutParams()).f2138b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0388q02).topMargin;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).bottomMargin;
                break;
        }
        return measuredWidth + i7;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: d */
    public final int mo813d(View view) {
        int measuredHeight;
        int i7;
        switch (this.f2213d) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                Rect rect = ((C0388q0) view.getLayoutParams()).f2138b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0388q0).topMargin;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                Rect rect2 = ((C0388q0) view.getLayoutParams()).f2138b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0388q02).leftMargin;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).rightMargin;
                break;
        }
        return measuredHeight + i7;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: e */
    public final int mo814e(View view) {
        int left;
        int i7;
        switch (this.f2213d) {
            case 0:
                C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                left = view.getLeft() - ((C0388q0) view.getLayoutParams()).f2138b.left;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin;
                break;
            default:
                C0388q0 c0388q02 = (C0388q0) view.getLayoutParams();
                ((AbstractC0386p0) this.f1415b).getClass();
                left = view.getTop() - ((C0388q0) view.getLayoutParams()).f2138b.top;
                i7 = ((ViewGroup.MarginLayoutParams) c0388q02).topMargin;
                break;
        }
        return left - i7;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: f */
    public final int mo815f() {
        switch (this.f2213d) {
            case 0:
                return ((AbstractC0386p0) this.f1415b).f2130n;
            default:
                return ((AbstractC0386p0) this.f1415b).f2131o;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: g */
    public final int mo816g() {
        int i7;
        int iM1346D;
        switch (this.f2213d) {
            case 0:
                AbstractC0386p0 abstractC0386p0 = (AbstractC0386p0) this.f1415b;
                i7 = abstractC0386p0.f2130n;
                iM1346D = abstractC0386p0.m1346D();
                break;
            default:
                AbstractC0386p0 abstractC0386p02 = (AbstractC0386p0) this.f1415b;
                i7 = abstractC0386p02.f2131o;
                iM1346D = abstractC0386p02.m1344B();
                break;
        }
        return i7 - iM1346D;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: h */
    public final int mo817h() {
        switch (this.f2213d) {
            case 0:
                return ((AbstractC0386p0) this.f1415b).m1346D();
            default:
                return ((AbstractC0386p0) this.f1415b).m1344B();
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: i */
    public final int mo818i() {
        switch (this.f2213d) {
            case 0:
                return ((AbstractC0386p0) this.f1415b).f2128l;
            default:
                return ((AbstractC0386p0) this.f1415b).f2129m;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: j */
    public final int mo819j() {
        switch (this.f2213d) {
            case 0:
                return ((AbstractC0386p0) this.f1415b).f2129m;
            default:
                return ((AbstractC0386p0) this.f1415b).f2128l;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: k */
    public final int mo820k() {
        switch (this.f2213d) {
            case 0:
                return ((AbstractC0386p0) this.f1415b).m1345C();
            default:
                return ((AbstractC0386p0) this.f1415b).m1347E();
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: l */
    public final int mo821l() {
        int iM1345C;
        int iM1346D;
        switch (this.f2213d) {
            case 0:
                AbstractC0386p0 abstractC0386p0 = (AbstractC0386p0) this.f1415b;
                iM1345C = abstractC0386p0.f2130n - abstractC0386p0.m1345C();
                iM1346D = abstractC0386p0.m1346D();
                break;
            default:
                AbstractC0386p0 abstractC0386p02 = (AbstractC0386p0) this.f1415b;
                iM1345C = abstractC0386p02.f2131o - abstractC0386p02.m1347E();
                iM1346D = abstractC0386p02.m1344B();
                break;
        }
        return iM1345C - iM1346D;
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: m */
    public final int mo822m(View view) {
        switch (this.f2213d) {
            case 0:
                AbstractC0386p0 abstractC0386p0 = (AbstractC0386p0) this.f1415b;
                Rect rect = (Rect) this.f1416c;
                abstractC0386p0.m1348I(view, rect);
                return rect.right;
            default:
                AbstractC0386p0 abstractC0386p02 = (AbstractC0386p0) this.f1415b;
                Rect rect2 = (Rect) this.f1416c;
                abstractC0386p02.m1348I(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: n */
    public final int mo823n(View view) {
        switch (this.f2213d) {
            case 0:
                AbstractC0386p0 abstractC0386p0 = (AbstractC0386p0) this.f1415b;
                Rect rect = (Rect) this.f1416c;
                abstractC0386p0.m1348I(view, rect);
                return rect.left;
            default:
                AbstractC0386p0 abstractC0386p02 = (AbstractC0386p0) this.f1415b;
                Rect rect2 = (Rect) this.f1416c;
                abstractC0386p02.m1348I(view, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0227g
    /* renamed from: o */
    public final void mo824o(int i7) {
        switch (this.f2213d) {
            case 0:
                ((AbstractC0386p0) this.f1415b).mo1207M(i7);
                break;
            default:
                ((AbstractC0386p0) this.f1415b).mo1209N(i7);
                break;
        }
    }
}
