package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.sekolah.cbt.R;
import okhttp3.internal.http2.Settings;
import p000a.AbstractC0000a;
import p012b2.InterfaceC0471b;
import p018c2.C0553e;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionLabel extends View implements InterfaceC0471b {

    /* renamed from: A */
    public boolean f1178A;

    /* renamed from: B */
    public float f1179B;

    /* renamed from: C */
    public float f1180C;

    /* renamed from: D */
    public float f1181D;

    /* renamed from: E */
    public Drawable f1182E;

    /* renamed from: F */
    public Matrix f1183F;

    /* renamed from: G */
    public Bitmap f1184G;

    /* renamed from: H */
    public BitmapShader f1185H;

    /* renamed from: I */
    public Matrix f1186I;

    /* renamed from: J */
    public float f1187J;

    /* renamed from: K */
    public float f1188K;

    /* renamed from: L */
    public float f1189L;

    /* renamed from: M */
    public float f1190M;

    /* renamed from: N */
    public final Paint f1191N;

    /* renamed from: O */
    public int f1192O;

    /* renamed from: P */
    public Rect f1193P;

    /* renamed from: Q */
    public Paint f1194Q;

    /* renamed from: R */
    public float f1195R;

    /* renamed from: S */
    public float f1196S;

    /* renamed from: T */
    public float f1197T;

    /* renamed from: U */
    public float f1198U;

    /* renamed from: V */
    public float f1199V;

    /* renamed from: c */
    public final TextPaint f1200c;

    /* renamed from: d */
    public Path f1201d;

    /* renamed from: e */
    public int f1202e;

    /* renamed from: f */
    public int f1203f;

    /* renamed from: g */
    public boolean f1204g;

    /* renamed from: h */
    public float f1205h;

    /* renamed from: i */
    public float f1206i;

    /* renamed from: j */
    public ViewOutlineProvider f1207j;

    /* renamed from: k */
    public RectF f1208k;

    /* renamed from: l */
    public float f1209l;

    /* renamed from: m */
    public float f1210m;

    /* renamed from: n */
    public int f1211n;

    /* renamed from: o */
    public int f1212o;

    /* renamed from: p */
    public float f1213p;

    /* renamed from: q */
    public String f1214q;

    /* renamed from: r */
    public boolean f1215r;

    /* renamed from: s */
    public final Rect f1216s;

    /* renamed from: t */
    public int f1217t;

    /* renamed from: u */
    public int f1218u;

    /* renamed from: v */
    public int f1219v;

    /* renamed from: w */
    public int f1220w;

    /* renamed from: x */
    public String f1221x;

    /* renamed from: y */
    public int f1222y;

    /* renamed from: z */
    public int f1223z;

    public MotionLabel(Context context) {
        super(context);
        this.f1200c = new TextPaint();
        this.f1201d = new Path();
        this.f1202e = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1203f = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1204g = false;
        this.f1205h = 0.0f;
        this.f1206i = Float.NaN;
        this.f1209l = 48.0f;
        this.f1210m = Float.NaN;
        this.f1213p = 0.0f;
        this.f1214q = "Hello World";
        this.f1215r = true;
        this.f1216s = new Rect();
        this.f1217t = 1;
        this.f1218u = 1;
        this.f1219v = 1;
        this.f1220w = 1;
        this.f1222y = 8388659;
        this.f1223z = 0;
        this.f1178A = false;
        this.f1187J = Float.NaN;
        this.f1188K = Float.NaN;
        this.f1189L = 0.0f;
        this.f1190M = 0.0f;
        this.f1191N = new Paint();
        this.f1192O = 0;
        this.f1196S = Float.NaN;
        this.f1197T = Float.NaN;
        this.f1198U = Float.NaN;
        this.f1199V = Float.NaN;
        m717b(context, null);
    }

    private float getHorizontalOffset() {
        float f7 = Float.isNaN(this.f1210m) ? 1.0f : this.f1209l / this.f1210m;
        String str = this.f1214q;
        return ((this.f1189L + 1.0f) * ((((Float.isNaN(this.f1180C) ? getMeasuredWidth() : this.f1180C) - getPaddingLeft()) - getPaddingRight()) - (this.f1200c.measureText(str, 0, str.length()) * f7))) / 2.0f;
    }

    private float getVerticalOffset() {
        float f7 = Float.isNaN(this.f1210m) ? 1.0f : this.f1209l / this.f1210m;
        Paint.FontMetrics fontMetrics = this.f1200c.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.f1181D) ? getMeasuredHeight() : this.f1181D) - getPaddingTop()) - getPaddingBottom();
        float f8 = fontMetrics.descent;
        float f9 = fontMetrics.ascent;
        return (((1.0f - this.f1190M) * (measuredHeight - ((f8 - f9) * f7))) / 2.0f) - (f7 * f9);
    }

    /* renamed from: a */
    public final void m716a(float f7) {
        if (this.f1204g || f7 != 1.0f) {
            this.f1201d.reset();
            String str = this.f1214q;
            int length = str.length();
            TextPaint textPaint = this.f1200c;
            Rect rect = this.f1216s;
            textPaint.getTextBounds(str, 0, length, rect);
            textPaint.getTextPath(str, 0, length, 0.0f, 0.0f, this.f1201d);
            if (f7 != 1.0f) {
                AbstractC0000a.m1D();
                Matrix matrix = new Matrix();
                matrix.postScale(f7, f7);
                this.f1201d.transform(matrix);
            }
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f1215r = false;
        }
    }

    /* renamed from: b */
    public final void m717b(Context context, AttributeSet attributeSet) {
        Typeface typefaceCreate;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        int i7 = typedValue.data;
        this.f1202e = i7;
        TextPaint textPaint = this.f1200c;
        textPaint.setColor(i7);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4597q);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == 5) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == 7) {
                    this.f1221x = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 11) {
                    this.f1210m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f1210m);
                } else if (index == 0) {
                    this.f1209l = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f1209l);
                } else if (index == 2) {
                    this.f1211n = typedArrayObtainStyledAttributes.getInt(index, this.f1211n);
                } else if (index == 1) {
                    this.f1212o = typedArrayObtainStyledAttributes.getInt(index, this.f1212o);
                } else if (index == 3) {
                    this.f1202e = typedArrayObtainStyledAttributes.getColor(index, this.f1202e);
                } else if (index == 9) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.f1206i);
                    this.f1206i = dimension;
                    setRound(dimension);
                } else if (index == 10) {
                    float f7 = typedArrayObtainStyledAttributes.getFloat(index, this.f1205h);
                    this.f1205h = f7;
                    setRoundPercent(f7);
                } else if (index == 4) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == 8) {
                    this.f1223z = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 17) {
                    this.f1203f = typedArrayObtainStyledAttributes.getInt(index, this.f1203f);
                    this.f1204g = true;
                } else if (index == 18) {
                    this.f1213p = typedArrayObtainStyledAttributes.getDimension(index, this.f1213p);
                    this.f1204g = true;
                } else if (index == 12) {
                    this.f1182E = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.f1204g = true;
                } else if (index == 13) {
                    this.f1196S = typedArrayObtainStyledAttributes.getFloat(index, this.f1196S);
                } else if (index == 14) {
                    this.f1197T = typedArrayObtainStyledAttributes.getFloat(index, this.f1197T);
                } else if (index == 19) {
                    this.f1189L = typedArrayObtainStyledAttributes.getFloat(index, this.f1189L);
                } else if (index == 20) {
                    this.f1190M = typedArrayObtainStyledAttributes.getFloat(index, this.f1190M);
                } else if (index == 15) {
                    this.f1199V = typedArrayObtainStyledAttributes.getFloat(index, this.f1199V);
                } else if (index == 16) {
                    this.f1198U = typedArrayObtainStyledAttributes.getFloat(index, this.f1198U);
                } else if (index == 23) {
                    this.f1187J = typedArrayObtainStyledAttributes.getDimension(index, this.f1187J);
                } else if (index == 24) {
                    this.f1188K = typedArrayObtainStyledAttributes.getDimension(index, this.f1188K);
                } else if (index == 22) {
                    this.f1192O = typedArrayObtainStyledAttributes.getInt(index, this.f1192O);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f1182E != null) {
            this.f1186I = new Matrix();
            int intrinsicWidth = this.f1182E.getIntrinsicWidth();
            int intrinsicHeight = this.f1182E.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.f1188K) ? 128 : (int) this.f1188K;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.f1187J) ? 128 : (int) this.f1187J;
            }
            if (this.f1192O != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.f1184G = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f1184G);
            this.f1182E.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.f1182E.setFilterBitmap(true);
            this.f1182E.draw(canvas);
            if (this.f1192O != 0) {
                Bitmap bitmap = this.f1184G;
                System.nanoTime();
                int width = bitmap.getWidth() / 2;
                int height = bitmap.getHeight() / 2;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                for (int i9 = 0; i9 < 4 && width >= 32 && height >= 32; i9++) {
                    width /= 2;
                    height /= 2;
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
                }
                this.f1184G = bitmapCreateScaledBitmap;
            }
            Bitmap bitmap2 = this.f1184G;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f1185H = new BitmapShader(bitmap2, tileMode, tileMode);
        }
        this.f1217t = getPaddingLeft();
        this.f1218u = getPaddingRight();
        this.f1219v = getPaddingTop();
        this.f1220w = getPaddingBottom();
        String str = this.f1221x;
        int i10 = this.f1212o;
        int i11 = this.f1211n;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i11);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
            }
            textPaint.setColor(this.f1202e);
            textPaint.setStrokeWidth(this.f1213p);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setFlags(128);
            setTextSize(this.f1209l);
            textPaint.setAntiAlias(true);
        }
        typefaceCreate = null;
        if (i10 == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i10 == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i10 == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i11 > 0) {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typefaceCreate, i11);
            setTypeface(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            textPaint.setFakeBoldText((i12 & 1) != 0);
            textPaint.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        } else {
            textPaint.setFakeBoldText(false);
            textPaint.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        }
        textPaint.setColor(this.f1202e);
        textPaint.setStrokeWidth(this.f1213p);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setFlags(128);
        setTextSize(this.f1209l);
        textPaint.setAntiAlias(true);
    }

    /* renamed from: c */
    public final void m718c(float f7, float f8, float f9, float f10) {
        int i7 = (int) (f7 + 0.5f);
        this.f1179B = f7 - i7;
        int i8 = (int) (f9 + 0.5f);
        int i9 = i8 - i7;
        int i10 = (int) (f10 + 0.5f);
        int i11 = (int) (0.5f + f8);
        int i12 = i10 - i11;
        float f11 = f9 - f7;
        this.f1180C = f11;
        float f12 = f10 - f8;
        this.f1181D = f12;
        if (this.f1186I != null) {
            this.f1180C = f11;
            this.f1181D = f12;
            m719d();
        }
        if (getMeasuredHeight() == i12 && getMeasuredWidth() == i9) {
            super.layout(i7, i11, i8, i10);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
            super.layout(i7, i11, i8, i10);
        }
        if (this.f1178A) {
            Rect rect = this.f1193P;
            TextPaint textPaint = this.f1200c;
            if (rect == null) {
                this.f1194Q = new Paint();
                this.f1193P = new Rect();
                this.f1194Q.set(textPaint);
                this.f1195R = this.f1194Q.getTextSize();
            }
            this.f1180C = f11;
            this.f1181D = f12;
            Paint paint = this.f1194Q;
            String str = this.f1214q;
            paint.getTextBounds(str, 0, str.length(), this.f1193P);
            float fHeight = this.f1193P.height() * 1.3f;
            float f13 = (f11 - this.f1218u) - this.f1217t;
            float f14 = (f12 - this.f1220w) - this.f1219v;
            float fWidth = this.f1193P.width();
            if (fWidth * f14 > fHeight * f13) {
                textPaint.setTextSize((this.f1195R * f13) / fWidth);
            } else {
                textPaint.setTextSize((this.f1195R * f14) / fHeight);
            }
            if (this.f1204g || !Float.isNaN(this.f1210m)) {
                m716a(Float.isNaN(this.f1210m) ? 1.0f : this.f1209l / this.f1210m);
            }
        }
    }

    /* renamed from: d */
    public final void m719d() {
        float f7 = Float.isNaN(this.f1196S) ? 0.0f : this.f1196S;
        float f8 = Float.isNaN(this.f1197T) ? 0.0f : this.f1197T;
        float f9 = Float.isNaN(this.f1198U) ? 1.0f : this.f1198U;
        float f10 = Float.isNaN(this.f1199V) ? 0.0f : this.f1199V;
        this.f1186I.reset();
        float width = this.f1184G.getWidth();
        float height = this.f1184G.getHeight();
        float f11 = Float.isNaN(this.f1188K) ? this.f1180C : this.f1188K;
        float f12 = Float.isNaN(this.f1187J) ? this.f1181D : this.f1187J;
        float f13 = f9 * (width * f12 < height * f11 ? f11 / width : f12 / height);
        this.f1186I.postScale(f13, f13);
        float f14 = width * f13;
        float f15 = f11 - f14;
        float f16 = f13 * height;
        float f17 = f12 - f16;
        if (!Float.isNaN(this.f1187J)) {
            f17 = this.f1187J / 2.0f;
        }
        if (!Float.isNaN(this.f1188K)) {
            f15 = this.f1188K / 2.0f;
        }
        this.f1186I.postTranslate((((f7 * f15) + f11) - f14) * 0.5f, (((f8 * f17) + f12) - f16) * 0.5f);
        this.f1186I.postRotate(f10, f11 / 2.0f, f12 / 2.0f);
        this.f1185H.setLocalMatrix(this.f1186I);
    }

    public float getRound() {
        return this.f1206i;
    }

    public float getRoundPercent() {
        return this.f1205h;
    }

    public float getScaleFromTextSize() {
        return this.f1210m;
    }

    public float getTextBackgroundPanX() {
        return this.f1196S;
    }

    public float getTextBackgroundPanY() {
        return this.f1197T;
    }

    public float getTextBackgroundRotate() {
        return this.f1199V;
    }

    public float getTextBackgroundZoom() {
        return this.f1198U;
    }

    public int getTextOutlineColor() {
        return this.f1203f;
    }

    public float getTextPanX() {
        return this.f1189L;
    }

    public float getTextPanY() {
        return this.f1190M;
    }

    public float getTextureHeight() {
        return this.f1187J;
    }

    public float getTextureWidth() {
        return this.f1188K;
    }

    public Typeface getTypeface() {
        return this.f1200c.getTypeface();
    }

    @Override // android.view.View
    public final void layout(int i7, int i8, int i9, int i10) {
        super.layout(i7, i8, i9, i10);
        boolean zIsNaN = Float.isNaN(this.f1210m);
        float f7 = zIsNaN ? 1.0f : this.f1209l / this.f1210m;
        this.f1180C = i9 - i7;
        this.f1181D = i10 - i8;
        if (this.f1178A) {
            Rect rect = this.f1193P;
            TextPaint textPaint = this.f1200c;
            if (rect == null) {
                this.f1194Q = new Paint();
                this.f1193P = new Rect();
                this.f1194Q.set(textPaint);
                this.f1195R = this.f1194Q.getTextSize();
            }
            Paint paint = this.f1194Q;
            String str = this.f1214q;
            paint.getTextBounds(str, 0, str.length(), this.f1193P);
            int iWidth = this.f1193P.width();
            int iHeight = (int) (this.f1193P.height() * 1.3f);
            float f8 = (this.f1180C - this.f1218u) - this.f1217t;
            float f9 = (this.f1181D - this.f1220w) - this.f1219v;
            if (zIsNaN) {
                float f10 = iWidth;
                float f11 = iHeight;
                if (f10 * f9 > f11 * f8) {
                    textPaint.setTextSize((this.f1195R * f8) / f10);
                } else {
                    textPaint.setTextSize((this.f1195R * f9) / f11);
                }
            } else {
                float f12 = iWidth;
                float f13 = iHeight;
                f7 = f12 * f9 > f13 * f8 ? f8 / f12 : f9 / f13;
            }
        }
        if (this.f1204g || !zIsNaN) {
            float f14 = i7;
            float f15 = i8;
            float f16 = i9;
            float f17 = i10;
            if (this.f1186I != null) {
                this.f1180C = f16 - f14;
                this.f1181D = f17 - f15;
                m719d();
            }
            m716a(f7);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f7 = Float.isNaN(this.f1210m) ? 1.0f : this.f1209l / this.f1210m;
        super.onDraw(canvas);
        boolean z6 = this.f1204g;
        TextPaint textPaint = this.f1200c;
        if (!z6 && f7 == 1.0f) {
            canvas.drawText(this.f1214q, this.f1179B + this.f1217t + getHorizontalOffset(), this.f1219v + getVerticalOffset(), textPaint);
            return;
        }
        if (this.f1215r) {
            m716a(f7);
        }
        if (this.f1183F == null) {
            this.f1183F = new Matrix();
        }
        if (!this.f1204g) {
            float horizontalOffset = this.f1217t + getHorizontalOffset();
            float verticalOffset = this.f1219v + getVerticalOffset();
            this.f1183F.reset();
            this.f1183F.preTranslate(horizontalOffset, verticalOffset);
            this.f1201d.transform(this.f1183F);
            textPaint.setColor(this.f1202e);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setStrokeWidth(this.f1213p);
            canvas.drawPath(this.f1201d, textPaint);
            this.f1183F.reset();
            this.f1183F.preTranslate(-horizontalOffset, -verticalOffset);
            this.f1201d.transform(this.f1183F);
            return;
        }
        Paint paint = this.f1191N;
        paint.set(textPaint);
        this.f1183F.reset();
        float horizontalOffset2 = this.f1217t + getHorizontalOffset();
        float verticalOffset2 = this.f1219v + getVerticalOffset();
        this.f1183F.postTranslate(horizontalOffset2, verticalOffset2);
        this.f1183F.preScale(f7, f7);
        this.f1201d.transform(this.f1183F);
        if (this.f1185H != null) {
            textPaint.setFilterBitmap(true);
            textPaint.setShader(this.f1185H);
        } else {
            textPaint.setColor(this.f1202e);
        }
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setStrokeWidth(this.f1213p);
        canvas.drawPath(this.f1201d, textPaint);
        if (this.f1185H != null) {
            textPaint.setShader(null);
        }
        textPaint.setColor(this.f1203f);
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setStrokeWidth(this.f1213p);
        canvas.drawPath(this.f1201d, textPaint);
        this.f1183F.reset();
        this.f1183F.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f1201d.transform(this.f1183F);
        textPaint.set(paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i8);
        this.f1178A = false;
        this.f1217t = getPaddingLeft();
        this.f1218u = getPaddingRight();
        this.f1219v = getPaddingTop();
        this.f1220w = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            String str = this.f1214q;
            int length = str.length();
            this.f1200c.getTextBounds(str, 0, length, this.f1216s);
            if (mode != 1073741824) {
                size = (int) (r7.width() + 0.99999f);
            }
            size += this.f1217t + this.f1218u;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (r6.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f1219v + this.f1220w + fontMetricsInt;
            }
        } else if (this.f1223z != 0) {
            this.f1178A = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i7) {
        if ((i7 & 8388615) == 0) {
            i7 |= 8388611;
        }
        if ((i7 & 112) == 0) {
            i7 |= 48;
        }
        if (i7 != this.f1222y) {
            invalidate();
        }
        this.f1222y = i7;
        int i8 = i7 & 112;
        if (i8 == 48) {
            this.f1190M = -1.0f;
        } else if (i8 != 80) {
            this.f1190M = 0.0f;
        } else {
            this.f1190M = 1.0f;
        }
        int i9 = i7 & 8388615;
        if (i9 != 3) {
            if (i9 != 5) {
                if (i9 != 8388611) {
                    if (i9 != 8388613) {
                        this.f1189L = 0.0f;
                        return;
                    }
                }
            }
            this.f1189L = 1.0f;
            return;
        }
        this.f1189L = -1.0f;
    }

    public void setRound(float f7) {
        if (Float.isNaN(f7)) {
            this.f1206i = f7;
            float f8 = this.f1205h;
            this.f1205h = -1.0f;
            setRoundPercent(f8);
            return;
        }
        boolean z6 = this.f1206i != f7;
        this.f1206i = f7;
        if (f7 != 0.0f) {
            if (this.f1201d == null) {
                this.f1201d = new Path();
            }
            if (this.f1208k == null) {
                this.f1208k = new RectF();
            }
            if (this.f1207j == null) {
                C0553e c0553e = new C0553e(this, 1);
                this.f1207j = c0553e;
                setOutlineProvider(c0553e);
            }
            setClipToOutline(true);
            this.f1208k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1201d.reset();
            Path path = this.f1201d;
            RectF rectF = this.f1208k;
            float f9 = this.f1206i;
            path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f7) {
        boolean z6 = this.f1205h != f7;
        this.f1205h = f7;
        if (f7 != 0.0f) {
            if (this.f1201d == null) {
                this.f1201d = new Path();
            }
            if (this.f1208k == null) {
                this.f1208k = new RectF();
            }
            if (this.f1207j == null) {
                C0553e c0553e = new C0553e(this, 0);
                this.f1207j = c0553e;
                setOutlineProvider(c0553e);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1205h) / 2.0f;
            this.f1208k.set(0.0f, 0.0f, width, height);
            this.f1201d.reset();
            this.f1201d.addRoundRect(this.f1208k, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f7) {
        this.f1210m = f7;
    }

    public void setText(CharSequence charSequence) {
        this.f1214q = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f7) {
        this.f1196S = f7;
        m719d();
        invalidate();
    }

    public void setTextBackgroundPanY(float f7) {
        this.f1197T = f7;
        m719d();
        invalidate();
    }

    public void setTextBackgroundRotate(float f7) {
        this.f1199V = f7;
        m719d();
        invalidate();
    }

    public void setTextBackgroundZoom(float f7) {
        this.f1198U = f7;
        m719d();
        invalidate();
    }

    public void setTextFillColor(int i7) {
        this.f1202e = i7;
        invalidate();
    }

    public void setTextOutlineColor(int i7) {
        this.f1203f = i7;
        this.f1204g = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f7) {
        this.f1213p = f7;
        this.f1204g = true;
        if (Float.isNaN(f7)) {
            this.f1213p = 1.0f;
            this.f1204g = false;
        }
        invalidate();
    }

    public void setTextPanX(float f7) {
        this.f1189L = f7;
        invalidate();
    }

    public void setTextPanY(float f7) {
        this.f1190M = f7;
        invalidate();
    }

    public void setTextSize(float f7) {
        this.f1209l = f7;
        AbstractC0000a.m1D();
        if (!Float.isNaN(this.f1210m)) {
            f7 = this.f1210m;
        }
        this.f1200c.setTextSize(f7);
        m716a(Float.isNaN(this.f1210m) ? 1.0f : this.f1209l / this.f1210m);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f7) {
        this.f1187J = f7;
        m719d();
        invalidate();
    }

    public void setTextureWidth(float f7) {
        this.f1188K = f7;
        m719d();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        TextPaint textPaint = this.f1200c;
        if (textPaint.getTypeface() != typeface) {
            textPaint.setTypeface(typeface);
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1200c = new TextPaint();
        this.f1201d = new Path();
        this.f1202e = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1203f = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1204g = false;
        this.f1205h = 0.0f;
        this.f1206i = Float.NaN;
        this.f1209l = 48.0f;
        this.f1210m = Float.NaN;
        this.f1213p = 0.0f;
        this.f1214q = "Hello World";
        this.f1215r = true;
        this.f1216s = new Rect();
        this.f1217t = 1;
        this.f1218u = 1;
        this.f1219v = 1;
        this.f1220w = 1;
        this.f1222y = 8388659;
        this.f1223z = 0;
        this.f1178A = false;
        this.f1187J = Float.NaN;
        this.f1188K = Float.NaN;
        this.f1189L = 0.0f;
        this.f1190M = 0.0f;
        this.f1191N = new Paint();
        this.f1192O = 0;
        this.f1196S = Float.NaN;
        this.f1197T = Float.NaN;
        this.f1198U = Float.NaN;
        this.f1199V = Float.NaN;
        m717b(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1200c = new TextPaint();
        this.f1201d = new Path();
        this.f1202e = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1203f = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1204g = false;
        this.f1205h = 0.0f;
        this.f1206i = Float.NaN;
        this.f1209l = 48.0f;
        this.f1210m = Float.NaN;
        this.f1213p = 0.0f;
        this.f1214q = "Hello World";
        this.f1215r = true;
        this.f1216s = new Rect();
        this.f1217t = 1;
        this.f1218u = 1;
        this.f1219v = 1;
        this.f1220w = 1;
        this.f1222y = 8388659;
        this.f1223z = 0;
        this.f1178A = false;
        this.f1187J = Float.NaN;
        this.f1188K = Float.NaN;
        this.f1189L = 0.0f;
        this.f1190M = 0.0f;
        this.f1191N = new Paint();
        this.f1192O = 0;
        this.f1196S = Float.NaN;
        this.f1197T = Float.NaN;
        this.f1198U = Float.NaN;
        this.f1199V = Float.NaN;
        m717b(context, attributeSet);
    }
}
