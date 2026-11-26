package p053g4;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.AbstractC0377m0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p090l2.AbstractC1351a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.d */
/* loaded from: classes.dex */
public final class C0859d extends AbstractC0377m0 {

    /* renamed from: a */
    public final Paint f5253a;

    /* renamed from: b */
    public List f5254b;

    public C0859d() {
        Paint paint = new Paint();
        this.f5253a = paint;
        this.f5254b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.AbstractC0377m0
    /* renamed from: b */
    public final void mo1315b(Canvas canvas, RecyclerView recyclerView) throws Resources.NotFoundException {
        Canvas canvas2;
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.f5253a;
        paint.setStrokeWidth(dimension);
        for (C0862g c0862g : this.f5254b) {
            paint.setColor(AbstractC1351a.m3326b(-65281, c0862g.f5269c, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).m1908N0()) {
                canvas2 = canvas;
                canvas2.drawLine(c0862g.f5268b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f3302y.m2538e(), c0862g.f5268b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f3302y.m2534a(), paint);
            } else {
                float fM2535b = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f3302y.m2535b();
                float f7 = c0862g.f5268b;
                float fM2536c = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f3302y.m2536c();
                float f8 = c0862g.f5268b;
                canvas2 = canvas;
                canvas2.drawLine(fM2535b, f7, fM2536c, f8, paint);
            }
            canvas = canvas2;
        }
    }
}
