package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0241u;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p032e.AbstractC0735a;
import p075j2.AbstractC1121d;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1945z0;
import p177x2.AbstractC2150q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.s0 */
/* loaded from: classes.dex */
public final class C1311s0 {

    /* renamed from: a */
    public final TextView f6410a;

    /* renamed from: b */
    public C1224a3 f6411b;

    /* renamed from: c */
    public C1224a3 f6412c;

    /* renamed from: d */
    public C1224a3 f6413d;

    /* renamed from: e */
    public C1224a3 f6414e;

    /* renamed from: f */
    public C1224a3 f6415f;

    /* renamed from: g */
    public C1224a3 f6416g;

    /* renamed from: h */
    public C1224a3 f6417h;

    /* renamed from: i */
    public final C1227b1 f6418i;

    /* renamed from: j */
    public int f6419j = 0;

    /* renamed from: k */
    public int f6420k = -1;

    /* renamed from: l */
    public Typeface f6421l;

    /* renamed from: m */
    public boolean f6422m;

    public C1311s0(TextView textView) {
        this.f6410a = textView;
        this.f6418i = new C1227b1(textView);
    }

    /* renamed from: c */
    public static C1224a3 m3220c(Context context, C1322v c1322v, int i7) {
        ColorStateList colorStateListM3179f;
        synchronized (c1322v) {
            colorStateListM3179f = c1322v.f6452a.m3179f(context, i7);
        }
        if (colorStateListM3179f == null) {
            return null;
        }
        C1224a3 c1224a3 = new C1224a3();
        c1224a3.f6207d = true;
        c1224a3.f6204a = colorStateListM3179f;
        return c1224a3;
    }

    /* renamed from: a */
    public final void m3221a(Drawable drawable, C1224a3 c1224a3) {
        if (drawable == null || c1224a3 == null) {
            return;
        }
        C1322v.m3251e(drawable, c1224a3, this.f6410a.getDrawableState());
    }

    /* renamed from: b */
    public final void m3222b() {
        C1224a3 c1224a3 = this.f6411b;
        TextView textView = this.f6410a;
        if (c1224a3 != null || this.f6412c != null || this.f6413d != null || this.f6414e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m3221a(compoundDrawables[0], this.f6411b);
            m3221a(compoundDrawables[1], this.f6412c);
            m3221a(compoundDrawables[2], this.f6413d);
            m3221a(compoundDrawables[3], this.f6414e);
        }
        if (this.f6415f == null && this.f6416g == null) {
            return;
        }
        Drawable[] drawableArrM3207a = AbstractC1291o0.m3207a(textView);
        m3221a(drawableArrM3207a[0], this.f6415f);
        m3221a(drawableArrM3207a[2], this.f6416g);
    }

    /* renamed from: d */
    public final ColorStateList m3223d() {
        C1224a3 c1224a3 = this.f6417h;
        if (c1224a3 != null) {
            return c1224a3.f6204a;
        }
        return null;
    }

    /* renamed from: e */
    public final PorterDuff.Mode m3224e() {
        C1224a3 c1224a3 = this.f6417h;
        if (c1224a3 != null) {
            return c1224a3.f6205b;
        }
        return null;
    }

    /* renamed from: f */
    public final void m3225f(AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        boolean z6;
        boolean z7;
        String string;
        String string2;
        ColorStateList colorStateList;
        int resourceId;
        int i8;
        int resourceId2;
        TextView textView = this.f6410a;
        Context context = textView.getContext();
        C1322v c1322vM3248a = C1322v.m3248a();
        int[] iArr = AbstractC0735a.f4719i;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        AbstractC1945z0.m4473o(textView, textView.getContext(), iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f6411b = m3220c(context, c1322vM3248a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f6412c = m3220c(context, c1322vM3248a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f6413d = m3220c(context, c1322vM3248a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f6414e = m3220c(context, c1322vM3248a, typedArray.getResourceId(2, 0));
        }
        int i9 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f6415f = m3220c(context, c1322vM3248a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f6416g = m3220c(context, c1322vM3248a, typedArray.getResourceId(6, 0));
        }
        c0241uM845P.m863S();
        boolean z8 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC0735a.f4736z;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C0241u c0241u = new C0241u(context, typedArrayObtainStyledAttributes);
            if (z8 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z6 = false;
                z7 = false;
            } else {
                z7 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z6 = true;
            }
            m3232m(context, c0241u);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (i9 < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            c0241u.m863S();
        } else {
            z6 = false;
            z7 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i7, 0);
        C0241u c0241u2 = new C0241u(context, typedArrayObtainStyledAttributes2);
        if (!z8 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z7 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z6 = true;
        }
        boolean z9 = z7;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (i9 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i9 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m3232m(context, c0241u2);
        c0241u2.m863S();
        if (!z8 && z6) {
            textView.setAllCaps(z9);
        }
        Typeface typeface = this.f6421l;
        if (typeface != null) {
            if (this.f6420k == -1) {
                textView.setTypeface(typeface, this.f6419j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            AbstractC1301q0.m3215d(textView, string);
        }
        if (string2 != null) {
            AbstractC1296p0.m3211b(textView, AbstractC1296p0.m3210a(string2));
        }
        C1227b1 c1227b1 = this.f6418i;
        Context context2 = c1227b1.f6226j;
        int[] iArr3 = AbstractC0735a.f4720j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i7, 0);
        TextView textView2 = c1227b1.f6225i;
        AbstractC1945z0.m4473o(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i7);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c1227b1.f6217a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i10 = 0; i10 < length; i10++) {
                    iArr4[i10] = typedArrayObtainTypedArray.getDimensionPixelSize(i10, -1);
                }
                c1227b1.f6222f = C1227b1.m3136b(iArr4);
                c1227b1.m3143h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c1227b1.m3144i()) {
            c1227b1.f6217a = 0;
        } else if (c1227b1.f6217a == 1) {
            if (!c1227b1.f6223g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i8 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i8 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i8, 112.0f, displayMetrics);
                }
                float f7 = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c1227b1.m3145j(dimension2, f7, dimension);
            }
            c1227b1.m3142g();
        }
        if (AbstractC1309r3.f6408b && c1227b1.f6217a != 0) {
            int[] iArr5 = c1227b1.f6222f;
            if (iArr5.length > 0) {
                if (AbstractC1301q0.m3212a(textView) != -1.0f) {
                    AbstractC1301q0.m3213b(textView, Math.round(c1227b1.f6220d), Math.round(c1227b1.f6221e), Math.round(c1227b1.f6219c), 0);
                } else {
                    AbstractC1301q0.m3214c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM3252b = resourceId4 != -1 ? c1322vM3248a.m3252b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM3252b2 = resourceId5 != -1 ? c1322vM3248a.m3252b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM3252b3 = resourceId6 != -1 ? c1322vM3248a.m3252b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM3252b4 = resourceId7 != -1 ? c1322vM3248a.m3252b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM3252b5 = resourceId8 != -1 ? c1322vM3248a.m3252b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM3252b6 = resourceId9 != -1 ? c1322vM3248a.m3252b(context, resourceId9) : null;
        if (drawableM3252b5 != null || drawableM3252b6 != null) {
            Drawable[] drawableArrM3207a = AbstractC1291o0.m3207a(textView);
            if (drawableM3252b5 == null) {
                drawableM3252b5 = drawableArrM3207a[0];
            }
            if (drawableM3252b2 == null) {
                drawableM3252b2 = drawableArrM3207a[1];
            }
            if (drawableM3252b6 == null) {
                drawableM3252b6 = drawableArrM3207a[2];
            }
            if (drawableM3252b4 == null) {
                drawableM3252b4 = drawableArrM3207a[3];
            }
            AbstractC1291o0.m3208b(textView, drawableM3252b5, drawableM3252b2, drawableM3252b6, drawableM3252b4);
        } else if (drawableM3252b != null || drawableM3252b2 != null || drawableM3252b3 != null || drawableM3252b4 != null) {
            Drawable[] drawableArrM3207a2 = AbstractC1291o0.m3207a(textView);
            Drawable drawable = drawableArrM3207a2[0];
            if (drawable == null && drawableArrM3207a2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM3252b == null) {
                    drawableM3252b = compoundDrawables[0];
                }
                if (drawableM3252b2 == null) {
                    drawableM3252b2 = compoundDrawables[1];
                }
                if (drawableM3252b3 == null) {
                    drawableM3252b3 = compoundDrawables[2];
                }
                if (drawableM3252b4 == null) {
                    drawableM3252b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM3252b, drawableM3252b2, drawableM3252b3, drawableM3252b4);
            } else {
                if (drawableM3252b2 == null) {
                    drawableM3252b2 = drawableArrM3207a2[1];
                }
                Drawable drawable2 = drawableArrM3207a2[2];
                if (drawableM3252b4 == null) {
                    drawableM3252b4 = drawableArrM3207a2[3];
                }
                AbstractC1291o0.m3208b(textView, drawable, drawableM3252b2, drawable2, drawableM3252b4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC1121d.m2981c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            AbstractC2150q.m4794f(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            AbstractC2150q.m4795g(textView, AbstractC1257h1.m3183c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            AbstractC1593j.m3776j0(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            AbstractC1593j.m3778k0(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            AbstractC1593j.m3775j(dimensionPixelSize3);
            if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(dimensionPixelSize3 - r1, 1.0f);
            }
        }
    }

    /* renamed from: g */
    public final void m3226g(Context context, int i7) throws Resources.NotFoundException {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, AbstractC0735a.f4736z);
        C0241u c0241u = new C0241u(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f6410a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i8 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m3232m(context, c0241u);
        if (i8 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            AbstractC1301q0.m3215d(textView, string);
        }
        c0241u.m863S();
        Typeface typeface = this.f6421l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6419j);
        }
    }

    /* renamed from: h */
    public final void m3227h(int i7, int i8, int i9, int i10) {
        C1227b1 c1227b1 = this.f6418i;
        if (c1227b1.m3144i()) {
            DisplayMetrics displayMetrics = c1227b1.f6226j.getResources().getDisplayMetrics();
            c1227b1.m3145j(TypedValue.applyDimension(i10, i7, displayMetrics), TypedValue.applyDimension(i10, i8, displayMetrics), TypedValue.applyDimension(i10, i9, displayMetrics));
            if (c1227b1.m3142g()) {
                c1227b1.m3138a();
            }
        }
    }

    /* renamed from: i */
    public final void m3228i(int[] iArr, int i7) {
        C1227b1 c1227b1 = this.f6418i;
        if (c1227b1.m3144i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i7 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1227b1.f6226j.getResources().getDisplayMetrics();
                    for (int i8 = 0; i8 < length; i8++) {
                        iArrCopyOf[i8] = Math.round(TypedValue.applyDimension(i7, iArr[i8], displayMetrics));
                    }
                }
                c1227b1.f6222f = C1227b1.m3136b(iArrCopyOf);
                if (!c1227b1.m3143h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1227b1.f6223g = false;
            }
            if (c1227b1.m3142g()) {
                c1227b1.m3138a();
            }
        }
    }

    /* renamed from: j */
    public final void m3229j(int i7) {
        C1227b1 c1227b1 = this.f6418i;
        if (c1227b1.m3144i()) {
            if (i7 == 0) {
                c1227b1.f6217a = 0;
                c1227b1.f6220d = -1.0f;
                c1227b1.f6221e = -1.0f;
                c1227b1.f6219c = -1.0f;
                c1227b1.f6222f = new int[0];
                c1227b1.f6218b = false;
                return;
            }
            if (i7 != 1) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c1227b1.f6226j.getResources().getDisplayMetrics();
            c1227b1.m3145j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1227b1.m3142g()) {
                c1227b1.m3138a();
            }
        }
    }

    /* renamed from: k */
    public final void m3230k(ColorStateList colorStateList) {
        if (this.f6417h == null) {
            this.f6417h = new C1224a3();
        }
        C1224a3 c1224a3 = this.f6417h;
        c1224a3.f6204a = colorStateList;
        c1224a3.f6207d = colorStateList != null;
        this.f6411b = c1224a3;
        this.f6412c = c1224a3;
        this.f6413d = c1224a3;
        this.f6414e = c1224a3;
        this.f6415f = c1224a3;
        this.f6416g = c1224a3;
    }

    /* renamed from: l */
    public final void m3231l(PorterDuff.Mode mode) {
        if (this.f6417h == null) {
            this.f6417h = new C1224a3();
        }
        C1224a3 c1224a3 = this.f6417h;
        c1224a3.f6205b = mode;
        c1224a3.f6206c = mode != null;
        this.f6411b = c1224a3;
        this.f6412c = c1224a3;
        this.f6413d = c1224a3;
        this.f6414e = c1224a3;
        this.f6415f = c1224a3;
        this.f6416g = c1224a3;
    }

    /* renamed from: m */
    public final void m3232m(Context context, C0241u c0241u) {
        String string;
        int i7 = this.f6419j;
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        this.f6419j = typedArray.getInt(2, i7);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            int i9 = typedArray.getInt(11, -1);
            this.f6420k = i9;
            if (i9 != -1) {
                this.f6419j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f6422m = false;
                int i10 = typedArray.getInt(1, 1);
                if (i10 == 1) {
                    this.f6421l = Typeface.SANS_SERIF;
                    return;
                } else if (i10 == 2) {
                    this.f6421l = Typeface.SERIF;
                    return;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    this.f6421l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f6421l = null;
        int i11 = typedArray.hasValue(12) ? 12 : 10;
        int i12 = this.f6420k;
        int i13 = this.f6419j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM849C = c0241u.m849C(i11, this.f6419j, new C1286n0(this, i12, i13, new WeakReference(this.f6410a)));
                if (typefaceM849C != null) {
                    if (i8 < 28 || this.f6420k == -1) {
                        this.f6421l = typefaceM849C;
                    } else {
                        this.f6421l = AbstractC1306r0.m3217a(Typeface.create(typefaceM849C, 0), this.f6420k, (this.f6419j & 2) != 0);
                    }
                }
                this.f6422m = this.f6421l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f6421l != null || (string = typedArray.getString(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f6420k == -1) {
            this.f6421l = Typeface.create(string, this.f6419j);
        } else {
            this.f6421l = AbstractC1306r0.m3217a(Typeface.create(string, 0), this.f6420k, (this.f6419j & 2) != 0);
        }
    }
}
