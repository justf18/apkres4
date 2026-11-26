package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import p027d2.AbstractC0714r;
import p027d2.C0699c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: c */
    public int f1262c;

    /* renamed from: d */
    public View f1263d;

    /* renamed from: e */
    public int f1264e;

    public Placeholder(Context context) {
        super(context);
        this.f1262c = -1;
        this.f1263d = null;
        this.f1264e = 4;
        m739a(null);
    }

    /* renamed from: a */
    public final void m739a(AttributeSet attributeSet) {
        super.setVisibility(this.f1264e);
        this.f1262c = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4585e);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 0) {
                    this.f1262c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1262c);
                } else if (index == 1) {
                    this.f1264e = typedArrayObtainStyledAttributes.getInt(index, this.f1264e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f1263d;
    }

    public int getEmptyVisibility() {
        return this.f1264e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i7) {
        View viewFindViewById;
        if (this.f1262c == i7) {
            return;
        }
        View view = this.f1263d;
        if (view != null) {
            view.setVisibility(0);
            ((C0699c) this.f1263d.getLayoutParams()).f4377f0 = false;
            this.f1263d = null;
        }
        this.f1262c = i7;
        if (i7 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i7)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i7) {
        this.f1264e = i7;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1262c = -1;
        this.f1263d = null;
        this.f1264e = 4;
        m739a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1262c = -1;
        this.f1263d = null;
        this.f1264e = 4;
        m739a(attributeSet);
    }
}
