package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import p027d2.C0699c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Guideline extends View {

    /* renamed from: c */
    public boolean f1261c;

    public Guideline(Context context) {
        super(context);
        this.f1261c = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z6) {
        this.f1261c = z6;
    }

    public void setGuidelineBegin(int i7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        if (this.f1261c && c0699c.f4366a == i7) {
            return;
        }
        c0699c.f4366a = i7;
        setLayoutParams(c0699c);
    }

    public void setGuidelineEnd(int i7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        if (this.f1261c && c0699c.f4368b == i7) {
            return;
        }
        c0699c.f4368b = i7;
        setLayoutParams(c0699c);
    }

    public void setGuidelinePercent(float f7) {
        C0699c c0699c = (C0699c) getLayoutParams();
        if (this.f1261c && c0699c.f4370c == f7) {
            return;
        }
        c0699c.f4370c = f7;
        setLayoutParams(c0699c);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1261c = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1261c = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
    }
}
