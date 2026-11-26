package p087l;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p151t2.InterfaceC1890h1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.a */
/* loaded from: classes.dex */
public final class C1220a implements InterfaceC1890h1 {

    /* renamed from: a */
    public boolean f6201a;

    /* renamed from: b */
    public int f6202b;

    /* renamed from: c */
    public final View f6203c;

    public C1220a(FloatingActionButton floatingActionButton) {
        this.f6201a = false;
        this.f6202b = 0;
        this.f6203c = floatingActionButton;
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: a */
    public void mo2354a() {
        if (this.f6201a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f6203c;
        actionBarContextView.f243h = null;
        super/*android.view.View*/.setVisibility(this.f6202b);
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: b */
    public void mo2962b(View view) {
        this.f6201a = true;
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: c */
    public void mo2387c() {
        super/*android.view.View*/.setVisibility(0);
        this.f6201a = false;
    }

    public C1220a(ActionBarContextView actionBarContextView) {
        this.f6203c = actionBarContextView;
        this.f6201a = false;
    }
}
