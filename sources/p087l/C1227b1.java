package p087l;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.b1 */
/* loaded from: classes.dex */
public final class C1227b1 {

    /* renamed from: l */
    public static final RectF f6215l = new RectF();

    /* renamed from: m */
    public static final ConcurrentHashMap f6216m = new ConcurrentHashMap();

    /* renamed from: a */
    public int f6217a = 0;

    /* renamed from: b */
    public boolean f6218b = false;

    /* renamed from: c */
    public float f6219c = -1.0f;

    /* renamed from: d */
    public float f6220d = -1.0f;

    /* renamed from: e */
    public float f6221e = -1.0f;

    /* renamed from: f */
    public int[] f6222f = new int[0];

    /* renamed from: g */
    public boolean f6223g = false;

    /* renamed from: h */
    public TextPaint f6224h;

    /* renamed from: i */
    public final TextView f6225i;

    /* renamed from: j */
    public final Context f6226j;

    /* renamed from: k */
    public final C1335y0 f6227k;

    static {
        new ConcurrentHashMap();
    }

    public C1227b1(TextView textView) {
        this.f6225i = textView;
        this.f6226j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f6227k = new C1339z0();
        } else {
            this.f6227k = new C1335y0();
        }
    }

    /* renamed from: b */
    public static int[] m3136b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i7 : iArr) {
                if (i7 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i7)) < 0) {
                    arrayList.add(Integer.valueOf(i7));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i8 = 0; i8 < size; i8++) {
                    iArr2[i8] = ((Integer) arrayList.get(i8)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static Method m3137d(String str) throws SecurityException {
        try {
            ConcurrentHashMap concurrentHashMap = f6216m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final void m3138a() {
        if (m3140e()) {
            if (this.f6218b) {
                if (this.f6225i.getMeasuredHeight() <= 0 || this.f6225i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f6227k.mo3132b(this.f6225i) ? 1048576 : (this.f6225i.getMeasuredWidth() - this.f6225i.getTotalPaddingLeft()) - this.f6225i.getTotalPaddingRight();
                int height = (this.f6225i.getHeight() - this.f6225i.getCompoundPaddingBottom()) - this.f6225i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f6215l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM3139c = m3139c(rectF);
                        if (fM3139c != this.f6225i.getTextSize()) {
                            m3141f(0, fM3139c);
                        }
                    } finally {
                    }
                }
            }
            this.f6218b = true;
        }
    }

    /* renamed from: c */
    public final int m3139c(RectF rectF) {
        CharSequence transformation;
        int length = this.f6222f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i7 = length - 1;
        int i8 = 0;
        int i9 = 1;
        while (i9 <= i7) {
            int i10 = (i9 + i7) / 2;
            int i11 = this.f6222f[i10];
            TextView textView = this.f6225i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int iM3254b = AbstractC1323v0.m3254b(textView);
            TextPaint textPaint = this.f6224h;
            if (textPaint == null) {
                this.f6224h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f6224h.set(textView.getPaint());
            this.f6224h.setTextSize(i11);
            Object objInvoke = Layout.Alignment.ALIGN_NORMAL;
            try {
                objInvoke = m3137d("getLayoutAlignment").invoke(textView, null);
            } catch (Exception unused) {
            }
            StaticLayout staticLayoutM3268a = AbstractC1331x0.m3268a(text, (Layout.Alignment) objInvoke, Math.round(rectF.right), iM3254b, textView, this.f6224h, this.f6227k);
            if ((iM3254b == -1 || (staticLayoutM3268a.getLineCount() <= iM3254b && staticLayoutM3268a.getLineEnd(staticLayoutM3268a.getLineCount() - 1) == text.length())) && staticLayoutM3268a.getHeight() <= rectF.bottom) {
                int i12 = i10 + 1;
                i8 = i9;
                i9 = i12;
            } else {
                i8 = i10 - 1;
                i7 = i8;
            }
        }
        return this.f6222f[i8];
    }

    /* renamed from: e */
    public final boolean m3140e() {
        return m3144i() && this.f6217a != 0;
    }

    /* renamed from: f */
    public final void m3141f(int i7, float f7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Context context = this.f6226j;
        float fApplyDimension = TypedValue.applyDimension(i7, f7, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f6225i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zM3263a = AbstractC1327w0.m3263a(textView);
            if (textView.getLayout() != null) {
                this.f6218b = false;
                try {
                    Method methodM3137d = m3137d("nullLayouts");
                    if (methodM3137d != null) {
                        methodM3137d.invoke(textView, null);
                    }
                } catch (Exception unused) {
                }
                if (zM3263a) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* renamed from: g */
    public final boolean m3142g() {
        if (m3144i() && this.f6217a == 1) {
            if (!this.f6223g || this.f6222f.length == 0) {
                int iFloor = ((int) Math.floor((this.f6221e - this.f6220d) / this.f6219c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i7 = 0; i7 < iFloor; i7++) {
                    iArr[i7] = Math.round((i7 * this.f6219c) + this.f6220d);
                }
                this.f6222f = m3136b(iArr);
            }
            this.f6218b = true;
        } else {
            this.f6218b = false;
        }
        return this.f6218b;
    }

    /* renamed from: h */
    public final boolean m3143h() {
        boolean z6 = this.f6222f.length > 0;
        this.f6223g = z6;
        if (z6) {
            this.f6217a = 1;
            this.f6220d = r0[0];
            this.f6221e = r0[r1 - 1];
            this.f6219c = -1.0f;
        }
        return z6;
    }

    /* renamed from: i */
    public final boolean m3144i() {
        return !(this.f6225i instanceof AppCompatEditText);
    }

    /* renamed from: j */
    public final void m3145j(float f7, float f8, float f9) {
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f7 + "px) is less or equal to (0px)");
        }
        if (f8 <= f7) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f8 + "px) is less or equal to minimum auto-size text size (" + f7 + "px)");
        }
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f9 + "px) is less or equal to (0px)");
        }
        this.f6217a = 1;
        this.f6220d = f7;
        this.f6221e = f8;
        this.f6219c = f9;
        this.f6223g = false;
    }
}
