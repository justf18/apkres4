package p015b5;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import p069i4.C1012e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.c0 */
/* loaded from: classes.dex */
public final class C0520c0 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f2894a;

    /* renamed from: b */
    public final /* synthetic */ Object f2895b;

    public /* synthetic */ C0520c0(int i7, Object obj) {
        this.f2894a = i7;
        this.f2895b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f2894a) {
            case 0:
                C0522d0 c0522d0 = (C0522d0) this.f2895b;
                if (c0522d0.f2890c != null && !c0522d0.f2891d.isEmpty()) {
                    RectF rectF = c0522d0.f2891d;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, c0522d0.f2897g);
                    break;
                }
                break;
            case 1:
                Path path = ((C0524e0) this.f2895b).f2892e;
                if (!path.isEmpty()) {
                    outline.setPath(path);
                    break;
                }
                break;
            default:
                C1012e c1012e = ((Chip) this.f2895b).f3337g;
                if (c1012e == null) {
                    outline.setAlpha(0.0f);
                    break;
                } else {
                    c1012e.getOutline(outline);
                    break;
                }
        }
    }
}
