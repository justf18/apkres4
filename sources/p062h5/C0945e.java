package p062h5;

import com.google.android.material.internal.CheckableImageButton;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.e */
/* loaded from: classes.dex */
public final class C0945e extends AbstractC0955o {

    /* renamed from: e */
    public final /* synthetic */ int f5407e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0945e(C0954n c0954n, int i7) {
        super(c0954n);
        this.f5407e = i7;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: q */
    public void mo2648q() {
        switch (this.f5407e) {
            case 0:
                C0954n c0954n = this.f5455b;
                c0954n.f5446q = null;
                CheckableImageButton checkableImageButton = c0954n.f5438i;
                checkableImageButton.setOnLongClickListener(null);
                AbstractC0836a.m2477Z(checkableImageButton, null);
                break;
        }
    }
}
