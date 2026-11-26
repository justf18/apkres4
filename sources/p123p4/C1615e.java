package p123p4;

import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.e */
/* loaded from: classes.dex */
public final class C1615e implements InterfaceC1619i {

    /* renamed from: c */
    public final /* synthetic */ int f7049c;

    /* renamed from: d */
    public final /* synthetic */ ExtendedFloatingActionButton f7050d;

    public /* synthetic */ C1615e(ExtendedFloatingActionButton extendedFloatingActionButton, int i7) {
        this.f7049c = i7;
        this.f7050d = extendedFloatingActionButton;
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: a */
    public final int mo592a() {
        switch (this.f7049c) {
            case 0:
                return this.f7050d.getCollapsedSize();
            default:
                return this.f7050d.getMeasuredHeight();
        }
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: b */
    public final int mo593b() {
        switch (this.f7049c) {
            case 0:
                return this.f7050d.getCollapsedSize();
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.f7050d;
                return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.f3473B + extendedFloatingActionButton.f3474C;
        }
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: f */
    public final int mo597f() {
        switch (this.f7049c) {
            case 0:
                return this.f7050d.getCollapsedPadding();
            default:
                return this.f7050d.f3474C;
        }
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: j */
    public final int mo599j() {
        switch (this.f7049c) {
            case 0:
                return this.f7050d.getCollapsedPadding();
            default:
                return this.f7050d.f3473B;
        }
    }

    @Override // p123p4.InterfaceC1619i
    /* renamed from: m */
    public final ViewGroup.LayoutParams mo601m() {
        switch (this.f7049c) {
            case 0:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.f7050d;
                return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
            default:
                return new ViewGroup.LayoutParams(-2, -2);
        }
    }
}
