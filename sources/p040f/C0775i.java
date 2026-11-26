package p040f;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p107n3.C1501d;
import p107n3.InterfaceC1500c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.i */
/* loaded from: classes.dex */
public final class C0775i implements InterfaceC1500c {

    /* renamed from: a */
    public final /* synthetic */ int f4903a;

    /* renamed from: b */
    public final Object f4904b;

    public C0775i(C1501d c1501d) {
        this.f4903a = 1;
        this.f4904b = new LinkedHashSet();
        c1501d.m3597c("androidx.savedstate.Restarter", this);
    }

    @Override // p107n3.InterfaceC1500c
    /* renamed from: a */
    public final Bundle mo139a() {
        switch (this.f4903a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f4904b).getDelegate().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f4904b));
                return bundle2;
        }
    }

    public C0775i(AppCompatActivity appCompatActivity) {
        this.f4903a = 0;
        this.f4904b = appCompatActivity;
    }
}
