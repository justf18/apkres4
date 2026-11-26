package p131q4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import p015b5.C0529j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q4.a */
/* loaded from: classes.dex */
public final class C1728a extends ViewOutlineProvider {

    /* renamed from: a */
    public final Rect f7417a = new Rect();

    /* renamed from: b */
    public final /* synthetic */ ShapeableImageView f7418b;

    public C1728a(ShapeableImageView shapeableImageView) {
        this.f7418b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.f7418b;
        if (shapeableImageView.f3515n == null) {
            return;
        }
        if (shapeableImageView.f3514m == null) {
            shapeableImageView.f3514m = new C0529j(shapeableImageView.f3515n);
        }
        RectF rectF = shapeableImageView.f3508g;
        Rect rect = this.f7417a;
        rectF.round(rect);
        shapeableImageView.f3514m.setBounds(rect);
        shapeableImageView.f3514m.getOutline(outline);
    }
}
