package p054g5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C0603a;
import com.google.android.material.tabs.TabLayout;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g5.a */
/* loaded from: classes.dex */
public final class C0868a extends C0603a {

    /* renamed from: a */
    public final /* synthetic */ int f5287a;

    public /* synthetic */ C0868a(int i7) {
        this.f5287a = i7;
    }

    @Override // com.google.android.material.tabs.C0603a
    /* renamed from: b */
    public final void mo2036b(TabLayout tabLayout, View view, View view2, float f7, Drawable drawable) {
        float fSin;
        float fCos;
        switch (this.f5287a) {
            case 0:
                RectF rectFM2035a = C0603a.m2035a(tabLayout, view);
                RectF rectFM2035a2 = C0603a.m2035a(tabLayout, view2);
                if (rectFM2035a.left < rectFM2035a2.left) {
                    double d7 = (f7 * 3.141592653589793d) / 2.0d;
                    fSin = (float) (1.0d - Math.cos(d7));
                    fCos = (float) Math.sin(d7);
                } else {
                    double d8 = (f7 * 3.141592653589793d) / 2.0d;
                    fSin = (float) Math.sin(d8);
                    fCos = (float) (1.0d - Math.cos(d8));
                }
                drawable.setBounds(AbstractC2156a.m4805c((int) rectFM2035a.left, fSin, (int) rectFM2035a2.left), drawable.getBounds().top, AbstractC2156a.m4805c((int) rectFM2035a.right, fCos, (int) rectFM2035a2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f7 >= 0.5f) {
                    view = view2;
                }
                RectF rectFM2035a3 = C0603a.m2035a(tabLayout, view);
                float fM4804b = f7 < 0.5f ? AbstractC2156a.m4804b(1.0f, 0.0f, 0.0f, 0.5f, f7) : AbstractC2156a.m4804b(0.0f, 1.0f, 0.5f, 1.0f, f7);
                drawable.setBounds((int) rectFM2035a3.left, drawable.getBounds().top, (int) rectFM2035a3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fM4804b * 255.0f));
                break;
        }
    }
}
