package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: c */
    public final Paint f1162c;

    /* renamed from: d */
    public final Paint f1163d;

    /* renamed from: e */
    public final Paint f1164e;

    /* renamed from: f */
    public boolean f1165f;

    /* renamed from: g */
    public boolean f1166g;

    /* renamed from: h */
    public String f1167h;

    /* renamed from: i */
    public final Rect f1168i;

    /* renamed from: j */
    public int f1169j;

    /* renamed from: k */
    public int f1170k;

    /* renamed from: l */
    public int f1171l;

    /* renamed from: m */
    public int f1172m;

    public MockView(Context context) {
        super(context);
        this.f1162c = new Paint();
        this.f1163d = new Paint();
        this.f1164e = new Paint();
        this.f1165f = true;
        this.f1166g = true;
        this.f1167h = null;
        this.f1168i = new Rect();
        this.f1169j = Color.argb(255, 0, 0, 0);
        this.f1170k = Color.argb(255, 200, 200, 200);
        this.f1171l = Color.argb(255, 50, 50, 50);
        this.f1172m = 4;
        m714a(context, null);
    }

    /* renamed from: a */
    public final void m714a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4593m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 1) {
                    this.f1167h = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f1165f = typedArrayObtainStyledAttributes.getBoolean(index, this.f1165f);
                } else if (index == 0) {
                    this.f1169j = typedArrayObtainStyledAttributes.getColor(index, this.f1169j);
                } else if (index == 2) {
                    this.f1171l = typedArrayObtainStyledAttributes.getColor(index, this.f1171l);
                } else if (index == 3) {
                    this.f1170k = typedArrayObtainStyledAttributes.getColor(index, this.f1170k);
                } else if (index == 5) {
                    this.f1166g = typedArrayObtainStyledAttributes.getBoolean(index, this.f1166g);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f1167h == null) {
            try {
                this.f1167h = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i8 = this.f1169j;
        Paint paint = this.f1162c;
        paint.setColor(i8);
        paint.setAntiAlias(true);
        int i9 = this.f1170k;
        Paint paint2 = this.f1163d;
        paint2.setColor(i9);
        paint2.setAntiAlias(true);
        this.f1164e.setColor(this.f1171l);
        this.f1172m = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1172m);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1165f) {
            width--;
            height--;
            float f7 = width;
            float f8 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f7, f8, this.f1162c);
            canvas2.drawLine(0.0f, f8, f7, 0.0f, this.f1162c);
            canvas2.drawLine(0.0f, 0.0f, f7, 0.0f, this.f1162c);
            canvas2.drawLine(f7, 0.0f, f7, f8, this.f1162c);
            canvas2.drawLine(f7, f8, 0.0f, f8, this.f1162c);
            canvas2.drawLine(0.0f, f8, 0.0f, 0.0f, this.f1162c);
        } else {
            canvas2 = canvas;
        }
        String str = this.f1167h;
        if (str == null || !this.f1166g) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1163d;
        Rect rect = this.f1168i;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i7 = rect.left;
        int i8 = this.f1172m;
        rect.set(i7 - i8, rect.top - i8, rect.right + i8, rect.bottom + i8);
        canvas2.drawRect(rect, this.f1164e);
        canvas2.drawText(this.f1167h, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1162c = new Paint();
        this.f1163d = new Paint();
        this.f1164e = new Paint();
        this.f1165f = true;
        this.f1166g = true;
        this.f1167h = null;
        this.f1168i = new Rect();
        this.f1169j = Color.argb(255, 0, 0, 0);
        this.f1170k = Color.argb(255, 200, 200, 200);
        this.f1171l = Color.argb(255, 50, 50, 50);
        this.f1172m = 4;
        m714a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1162c = new Paint();
        this.f1163d = new Paint();
        this.f1164e = new Paint();
        this.f1165f = true;
        this.f1166g = true;
        this.f1167h = null;
        this.f1168i = new Rect();
        this.f1169j = Color.argb(255, 0, 0, 0);
        this.f1170k = Color.argb(255, 200, 200, 200);
        this.f1171l = Color.argb(255, 50, 50, 50);
        this.f1172m = 4;
        m714a(context, attributeSet);
    }
}
