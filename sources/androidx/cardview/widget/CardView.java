package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p008ui.platform.C0170o2;
import p091l3.C1372i;
import p111o.AbstractC1532a;
import p119p.C1566a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: h */
    public static final int[] f547h = {R.attr.colorBackground};

    /* renamed from: i */
    public static final C1372i f548i = new C1372i(3);

    /* renamed from: c */
    public boolean f549c;

    /* renamed from: d */
    public boolean f550d;

    /* renamed from: e */
    public final Rect f551e;

    /* renamed from: f */
    public final Rect f552f;

    /* renamed from: g */
    public final C0170o2 f553g;

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C1566a) ((Drawable) this.f553g.f862d)).f6947h;
    }

    public float getCardElevation() {
        return ((CardView) this.f553g.f863e).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f551e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f551e.left;
    }

    public int getContentPaddingRight() {
        return this.f551e.right;
    }

    public int getContentPaddingTop() {
        return this.f551e.top;
    }

    public float getMaxCardElevation() {
        return ((C1566a) ((Drawable) this.f553g.f862d)).f6944e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f550d;
    }

    public float getRadius() {
        return ((C1566a) ((Drawable) this.f553g.f862d)).f6940a;
    }

    public boolean getUseCompatPadding() {
        return this.f549c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
    }

    public void setCardBackgroundColor(int i7) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i7);
        C1566a c1566a = (C1566a) ((Drawable) this.f553g.f862d);
        if (colorStateListValueOf == null) {
            c1566a.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        c1566a.f6947h = colorStateListValueOf;
        c1566a.f6941b.setColor(colorStateListValueOf.getColorForState(c1566a.getState(), c1566a.f6947h.getDefaultColor()));
        c1566a.invalidateSelf();
    }

    public void setCardElevation(float f7) {
        ((CardView) this.f553g.f863e).setElevation(f7);
    }

    public void setContentPadding(int i7, int i8, int i9, int i10) {
        this.f551e.set(i7, i8, i9, i10);
        f548i.m3385i(this.f553g);
    }

    public void setMaxCardElevation(float f7) {
        f548i.m3384h(f7, this.f553g);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i7) {
        super.setMinimumHeight(i7);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i7) {
        super.setMinimumWidth(i7);
    }

    public void setPreventCornerOverlap(boolean z6) {
        if (z6 != this.f550d) {
            this.f550d = z6;
            C0170o2 c0170o2 = this.f553g;
            f548i.m3384h(((C1566a) ((Drawable) c0170o2.f862d)).f6944e, c0170o2);
        }
    }

    public void setRadius(float f7) {
        C1566a c1566a = (C1566a) ((Drawable) this.f553g.f862d);
        if (f7 == c1566a.f6940a) {
            return;
        }
        c1566a.f6940a = f7;
        c1566a.m3713b(null);
        c1566a.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z6) {
        if (this.f549c != z6) {
            this.f549c = z6;
            C0170o2 c0170o2 = this.f553g;
            f548i.m3384h(((C1566a) ((Drawable) c0170o2.f862d)).f6944e, c0170o2);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i7);
        Rect rect = new Rect();
        this.f551e = rect;
        this.f552f = new Rect();
        C0170o2 c0170o2 = new C0170o2(20, this);
        this.f553g = c0170o2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1532a.f6895a, i7, com.sekolah.cbt.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f547h);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(com.sekolah.cbt.R.color.cardview_light_background);
            } else {
                color = getResources().getColor(com.sekolah.cbt.R.color.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f549c = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f550d = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        C1566a c1566a = new C1566a(colorStateListValueOf, dimension);
        c0170o2.f862d = c1566a;
        setBackgroundDrawable(c1566a);
        setClipToOutline(true);
        setElevation(dimension2);
        f548i.m3384h(dimension3, c0170o2);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C1566a c1566a = (C1566a) ((Drawable) this.f553g.f862d);
        if (colorStateList == null) {
            c1566a.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c1566a.f6947h = colorStateList;
        c1566a.f6941b.setColor(colorStateList.getColorForState(c1566a.getState(), c1566a.f6947h.getDefaultColor()));
        c1566a.invalidateSelf();
    }

    @Override // android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i7, int i8, int i9, int i10) {
    }
}
