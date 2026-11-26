package p123p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import p001a0.C0001a;
import p121p1.AbstractC1593j;
import p178x3.C2160e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.b */
/* loaded from: classes.dex */
public abstract class AbstractC1612b {

    /* renamed from: a */
    public final Context f7025a;

    /* renamed from: b */
    public final ExtendedFloatingActionButton f7026b;

    /* renamed from: c */
    public final ArrayList f7027c = new ArrayList();

    /* renamed from: d */
    public final C0001a f7028d;

    /* renamed from: e */
    public C2160e f7029e;

    /* renamed from: f */
    public C2160e f7030f;

    public AbstractC1612b(ExtendedFloatingActionButton extendedFloatingActionButton, C0001a c0001a) {
        this.f7026b = extendedFloatingActionButton;
        this.f7025a = extendedFloatingActionButton.getContext();
        this.f7028d = c0001a;
    }

    /* renamed from: a */
    public AnimatorSet mo3837a() {
        C2160e c2160e = this.f7030f;
        if (c2160e == null) {
            if (this.f7029e == null) {
                this.f7029e = C2160e.m4808b(this.f7025a, mo3839c());
            }
            c2160e = this.f7029e;
            c2160e.getClass();
        }
        return m3838b(c2160e);
    }

    /* renamed from: b */
    public final AnimatorSet m3838b(C2160e c2160e) {
        ArrayList arrayList = new ArrayList();
        boolean zM4813g = c2160e.m4813g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7026b;
        if (zM4813g) {
            arrayList.add(c2160e.m4810d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (c2160e.m4813g("scale")) {
            arrayList.add(c2160e.m4810d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(c2160e.m4810d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (c2160e.m4813g("width")) {
            arrayList.add(c2160e.m4810d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.f3468K));
        }
        if (c2160e.m4813g("height")) {
            arrayList.add(c2160e.m4810d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f3469L));
        }
        if (c2160e.m4813g("paddingStart")) {
            arrayList.add(c2160e.m4810d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.f3470M));
        }
        if (c2160e.m4813g("paddingEnd")) {
            arrayList.add(c2160e.m4810d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.f3471N));
        }
        if (c2160e.m4813g("labelOpacity")) {
            arrayList.add(c2160e.m4810d("labelOpacity", extendedFloatingActionButton, new C1611a(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC1593j.m3765Y(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: c */
    public abstract int mo3839c();

    /* renamed from: d */
    public void mo3840d() {
        this.f7028d.f9d = null;
    }

    /* renamed from: e */
    public abstract void mo3841e();

    /* renamed from: f */
    public abstract void mo3842f(Animator animator);

    /* renamed from: g */
    public abstract void mo3843g();

    /* renamed from: h */
    public abstract boolean mo3844h();
}
