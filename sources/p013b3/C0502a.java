package p013b3;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import p134r.C1732b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b3.a */
/* loaded from: classes.dex */
public final class C0502a extends C1732b {

    /* renamed from: e */
    public final /* synthetic */ AbstractC0503b f2819e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0502a(AbstractC0503b abstractC0503b) {
        super(9);
        this.f2819e = abstractC0503b;
    }

    @Override // p134r.C1732b
    /* renamed from: r */
    public final C1994n mo1692r(int i7) {
        return new C1994n(AccessibilityNodeInfo.obtain(this.f2819e.m1705v(i7).f7995a));
    }

    @Override // p134r.C1732b
    /* renamed from: s */
    public final C1994n mo1693s(int i7) {
        AbstractC0503b abstractC0503b = this.f2819e;
        int i8 = i7 == 2 ? abstractC0503b.f2830m : abstractC0503b.f2831n;
        if (i8 == Integer.MIN_VALUE) {
            return null;
        }
        return mo1692r(i8);
    }

    @Override // p134r.C1732b
    /* renamed from: w */
    public final boolean mo1694w(int i7, int i8, Bundle bundle) {
        int i9;
        AbstractC0503b abstractC0503b = this.f2819e;
        View view = abstractC0503b.f2828k;
        if (i7 == -1) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            return AbstractC1889h0.m4279j(view, i8, bundle);
        }
        if (i8 == 1) {
            return abstractC0503b.m1695A(i7);
        }
        if (i8 == 2) {
            return abstractC0503b.m1697n(i7);
        }
        if (i8 != 64) {
            if (i8 != 128) {
                return abstractC0503b.mo1706w(i7, i8, bundle);
            }
            if (abstractC0503b.f2830m != i7) {
                return false;
            }
            abstractC0503b.f2830m = Integer.MIN_VALUE;
            view.invalidate();
            abstractC0503b.m1696B(i7, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = abstractC0503b.f2827j;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i9 = abstractC0503b.f2830m) == i7) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            abstractC0503b.f2830m = Integer.MIN_VALUE;
            view.invalidate();
            abstractC0503b.m1696B(i9, 65536);
        }
        abstractC0503b.f2830m = i7;
        view.invalidate();
        abstractC0503b.m1696B(i7, 32768);
        return true;
    }
}
