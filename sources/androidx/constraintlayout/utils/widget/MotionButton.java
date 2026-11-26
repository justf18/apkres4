package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import p018c2.C0552d;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionButton extends AppCompatButton {

    /* renamed from: f */
    public float f1173f;

    /* renamed from: g */
    public float f1174g;

    /* renamed from: h */
    public Path f1175h;

    /* renamed from: i */
    public ViewOutlineProvider f1176i;

    /* renamed from: j */
    public RectF f1177j;

    public MotionButton(Context context) {
        super(context);
        this.f1173f = 0.0f;
        this.f1174g = Float.NaN;
        setPadding(0, 0, 0, 0);
    }

    /* renamed from: a */
    public final void m715a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4589i);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 10) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public float getRound() {
        return this.f1174g;
    }

    public float getRoundPercent() {
        return this.f1173f;
    }

    public void setRound(float f7) {
        if (Float.isNaN(f7)) {
            this.f1174g = f7;
            float f8 = this.f1173f;
            this.f1173f = -1.0f;
            setRoundPercent(f8);
            return;
        }
        boolean z6 = this.f1174g != f7;
        this.f1174g = f7;
        if (f7 != 0.0f) {
            if (this.f1175h == null) {
                this.f1175h = new Path();
            }
            if (this.f1177j == null) {
                this.f1177j = new RectF();
            }
            if (this.f1176i == null) {
                C0552d c0552d = new C0552d(this, 1);
                this.f1176i = c0552d;
                setOutlineProvider(c0552d);
            }
            setClipToOutline(true);
            this.f1177j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1175h.reset();
            Path path = this.f1175h;
            RectF rectF = this.f1177j;
            float f9 = this.f1174g;
            path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f7) {
        boolean z6 = this.f1173f != f7;
        this.f1173f = f7;
        if (f7 != 0.0f) {
            if (this.f1175h == null) {
                this.f1175h = new Path();
            }
            if (this.f1177j == null) {
                this.f1177j = new RectF();
            }
            if (this.f1176i == null) {
                C0552d c0552d = new C0552d(this, 0);
                this.f1176i = c0552d;
                setOutlineProvider(c0552d);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1173f) / 2.0f;
            this.f1177j.set(0.0f, 0.0f, width, height);
            this.f1175h.reset();
            this.f1175h.addRoundRect(this.f1177j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1173f = 0.0f;
        this.f1174g = Float.NaN;
        m715a(attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1173f = 0.0f;
        this.f1174g = Float.NaN;
        m715a(attributeSet);
    }
}
