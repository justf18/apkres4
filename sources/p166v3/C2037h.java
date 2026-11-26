package p166v3;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.C0345b1;
import androidx.recyclerview.widget.C0398v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.h */
/* loaded from: classes.dex */
public final class C2037h extends LinearLayoutManager {

    /* renamed from: E */
    public final /* synthetic */ ViewPager2 f8086E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2037h(ViewPager2 viewPager2) {
        super(1);
        this.f8086E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: A0 */
    public final void mo1094A0(C0345b1 c0345b1, int[] iArr) {
        ViewPager2 viewPager2 = this.f8086E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.mo1094A0(c0345b1, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: S */
    public final void mo1350S(C0398v0 c0398v0, C0345b1 c0345b1, C1994n c1994n) {
        super.mo1350S(c0398v0, c0345b1, c1994n);
        this.f8086E.f2311v.getClass();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: f0 */
    public final boolean mo1353f0(C0398v0 c0398v0, C0345b1 c0345b1, int i7, Bundle bundle) {
        this.f8086E.f2311v.getClass();
        return super.mo1353f0(c0398v0, c0345b1, i7, bundle);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k0 */
    public final boolean mo1358k0(RecyclerView recyclerView, View view, Rect rect, boolean z6, boolean z7) {
        return false;
    }
}
