package p123p4;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.n */
/* loaded from: classes.dex */
public final class C1624n implements TypeEvaluator {

    /* renamed from: a */
    public final /* synthetic */ int f7076a = 0;

    /* renamed from: b */
    public Object f7077b;

    public /* synthetic */ C1624n() {
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f7, Object obj, Object obj2) {
        switch (this.f7076a) {
            case 0:
                float fFloatValue = ((FloatEvaluator) this.f7077b).evaluate(f7, (Number) obj, (Number) obj2).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i7 = rect.left + ((int) ((rect2.left - r0) * f7));
                int i8 = rect.top + ((int) ((rect2.top - r1) * f7));
                int i9 = rect.right + ((int) ((rect2.right - r2) * f7));
                int i10 = rect.bottom + ((int) ((rect2.bottom - r6) * f7));
                Rect rect3 = (Rect) this.f7077b;
                rect3.set(i7, i8, i9, i10);
                return rect3;
        }
    }

    public C1624n(Rect rect) {
        this.f7077b = rect;
    }
}
