package p174w4;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import p098m2.AbstractC1428b;
import p137r3.C1746b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.c */
/* loaded from: classes.dex */
public final class C2088c {

    /* renamed from: a */
    public C1746b f8294a;

    /* renamed from: b */
    public final /* synthetic */ int f8295b;

    /* renamed from: c */
    public final /* synthetic */ View f8296c;

    public /* synthetic */ C2088c(int i7, View view) {
        this.f8295b = i7;
        this.f8296c = view;
    }

    /* renamed from: a */
    public final void m4638a(Drawable drawable) {
        switch (this.f8295b) {
            case 0:
                BaseProgressIndicator baseProgressIndicator = (BaseProgressIndicator) this.f8296c;
                baseProgressIndicator.setIndeterminate(false);
                baseProgressIndicator.setProgressCompat(baseProgressIndicator.f3674d, baseProgressIndicator.f3675e);
                break;
            case 1:
                BaseProgressIndicator baseProgressIndicator2 = (BaseProgressIndicator) this.f8296c;
                if (!baseProgressIndicator2.f3679i) {
                    baseProgressIndicator2.setVisibility(baseProgressIndicator2.f3680j);
                    break;
                }
                break;
            default:
                ColorStateList colorStateList = ((MaterialCheckBox) this.f8296c).f3324q;
                if (colorStateList != null) {
                    AbstractC1428b.m3424h(drawable, colorStateList);
                    break;
                }
                break;
        }
    }

    /* renamed from: b */
    public void m4639b(Drawable drawable) {
        switch (this.f8295b) {
            case 2:
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) this.f8296c;
                ColorStateList colorStateList = materialCheckBox.f3324q;
                if (colorStateList != null) {
                    AbstractC1428b.m3423g(drawable, colorStateList.getColorForState(materialCheckBox.f3328u, colorStateList.getDefaultColor()));
                    break;
                }
                break;
        }
    }

    /* renamed from: c */
    public final void m4640c(Drawable drawable) {
    }
}
