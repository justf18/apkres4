package p014b4;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.e */
/* loaded from: classes.dex */
public final class C0510e extends AbstractC1593j {

    /* renamed from: k */
    public final /* synthetic */ int f2866k;

    /* renamed from: l */
    public final /* synthetic */ BottomAppBar f2867l;

    public C0510e(BottomAppBar bottomAppBar, int i7) {
        this.f2867l = bottomAppBar;
        this.f2866k = i7;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: U */
    public final void mo1731U(FloatingActionButton floatingActionButton) {
        int i7 = BottomAppBar.f3152x0;
        floatingActionButton.setTranslationX(this.f2867l.m1844E(this.f2866k));
        floatingActionButton.m1967l(new C0509d(), true);
    }
}
