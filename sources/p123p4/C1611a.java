package p123p4;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.a */
/* loaded from: classes.dex */
public final class C1611a extends Property {

    /* renamed from: a */
    public final /* synthetic */ int f7023a = 2;

    /* renamed from: b */
    public Object f7024b;

    public /* synthetic */ C1611a(Class cls, String str) {
        super(cls, str);
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f7023a) {
            case 0:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                return Float.valueOf(AbstractC2156a.m4803a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f3479H.getColorForState(extendedFloatingActionButton.getDrawableState(), ((AbstractC1612b) this.f7024b).f7026b.f3479H.getDefaultColor()))));
            case 1:
                ((Drawable) obj).copyBounds((Rect) this.f7024b);
                return new PointF(r0.left, r0.top);
            default:
                Matrix matrix = (Matrix) this.f7024b;
                matrix.set(((ImageView) obj).getImageMatrix());
                return matrix;
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f7023a) {
            case 0:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                Float f7 = (Float) obj2;
                int colorForState = extendedFloatingActionButton.f3479H.getColorForState(extendedFloatingActionButton.getDrawableState(), ((AbstractC1612b) this.f7024b).f7026b.f3479H.getDefaultColor());
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (AbstractC2156a.m4803a(0.0f, Color.alpha(colorForState) / 255.0f, f7.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                if (f7.floatValue() != 1.0f) {
                    extendedFloatingActionButton.m1953f(colorStateListValueOf);
                    break;
                } else {
                    extendedFloatingActionButton.m1953f(extendedFloatingActionButton.f3479H);
                    break;
                }
            case 1:
                Drawable drawable = (Drawable) obj;
                PointF pointF = (PointF) obj2;
                Rect rect = (Rect) this.f7024b;
                drawable.copyBounds(rect);
                rect.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                drawable.setBounds(rect);
                break;
            default:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                break;
        }
    }

    public C1611a() {
        super(Matrix.class, "imageMatrixProperty");
        this.f7024b = new Matrix();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1611a(AbstractC1612b abstractC1612b) {
        super(Float.class, "LABEL_OPACITY_PROPERTY");
        this.f7024b = abstractC1612b;
    }
}
