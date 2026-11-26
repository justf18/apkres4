package p087l;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.b */
/* loaded from: classes.dex */
public final class C1225b extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f6208a;

    public C1225b(ActionBarContainer actionBarContainer) {
        this.f6208a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f6208a;
        if (actionBarContainer.f235j) {
            Drawable drawable = actionBarContainer.f234i;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f232g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f233h;
        if (drawable3 == null || !actionBarContainer.f236k) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f6208a;
        if (actionBarContainer.f235j) {
            if (actionBarContainer.f234i != null) {
                actionBarContainer.f232g.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f232g;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
