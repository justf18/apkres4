package p151t2;

import android.text.TextUtils;
import android.view.View;
import p044f3.AbstractC0827c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.e0 */
/* loaded from: classes.dex */
public final class C1877e0 extends AbstractC0827c {

    /* renamed from: e */
    public final /* synthetic */ int f7803e;

    public C1877e0(int i7, Class cls, int i8, int i9, int i10) {
        this.f7803e = i10;
        this.f5157a = i7;
        this.f5160d = cls;
        this.f5159c = i8;
        this.f5158b = i9;
    }

    @Override // p044f3.AbstractC0827c
    /* renamed from: b */
    public final Object mo2440b(View view) {
        switch (this.f7803e) {
            case 0:
                return Boolean.valueOf(AbstractC1924s0.m4412d(view));
            case 1:
                return AbstractC1924s0.m4410b(view);
            case 2:
                return AbstractC1930u0.m4441b(view);
            default:
                return Boolean.valueOf(AbstractC1924s0.m4411c(view));
        }
    }

    @Override // p044f3.AbstractC0827c
    /* renamed from: c */
    public final void mo2441c(View view, Object obj) {
        switch (this.f7803e) {
            case 0:
                AbstractC1924s0.m4418j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                AbstractC1924s0.m4416h(view, (CharSequence) obj);
                break;
            case 2:
                AbstractC1930u0.m4445f(view, (CharSequence) obj);
                break;
            default:
                AbstractC1924s0.m4415g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // p044f3.AbstractC0827c
    /* renamed from: e */
    public final boolean mo2443e(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f7803e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
