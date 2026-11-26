package p087l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.sekolah.cbt.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p080k.InterfaceC1146d0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p177x2.AbstractC2146m;
import p177x2.AbstractC2147n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.z1 */
/* loaded from: classes.dex */
public class C1340z1 implements InterfaceC1146d0 {

    /* renamed from: C */
    public static final Method f6491C;

    /* renamed from: D */
    public static final Method f6492D;

    /* renamed from: A */
    public boolean f6493A;

    /* renamed from: B */
    public final C1334y f6494B;

    /* renamed from: c */
    public final Context f6495c;

    /* renamed from: d */
    public ListAdapter f6496d;

    /* renamed from: e */
    public C1287n1 f6497e;

    /* renamed from: f */
    public final int f6498f;

    /* renamed from: g */
    public int f6499g;

    /* renamed from: h */
    public int f6500h;

    /* renamed from: i */
    public int f6501i;

    /* renamed from: j */
    public final int f6502j;

    /* renamed from: k */
    public boolean f6503k;

    /* renamed from: l */
    public boolean f6504l;

    /* renamed from: m */
    public boolean f6505m;

    /* renamed from: n */
    public int f6506n;

    /* renamed from: o */
    public final int f6507o;

    /* renamed from: p */
    public C1328w1 f6508p;

    /* renamed from: q */
    public View f6509q;

    /* renamed from: r */
    public AdapterView.OnItemClickListener f6510r;

    /* renamed from: s */
    public AdapterView.OnItemSelectedListener f6511s;

    /* renamed from: t */
    public final RunnableC1324v1 f6512t;

    /* renamed from: u */
    public final ViewOnTouchListenerC1336y1 f6513u;

    /* renamed from: v */
    public final C1332x1 f6514v;

    /* renamed from: w */
    public final RunnableC1324v1 f6515w;

    /* renamed from: x */
    public final Handler f6516x;

    /* renamed from: y */
    public final Rect f6517y;

    /* renamed from: z */
    public Rect f6518z;

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f6491C = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                f6492D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public C1340z1(Context context) {
        this(context, null, R.attr.listPopupWindowStyle, 0);
    }

    /* renamed from: a */
    public final int m3278a() {
        return this.f6500h;
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: b */
    public final boolean mo2992b() {
        return this.f6494B.isShowing();
    }

    /* renamed from: d */
    public final Drawable m3279d() {
        return this.f6494B.getBackground();
    }

    @Override // p080k.InterfaceC1146d0
    public final void dismiss() {
        C1334y c1334y = this.f6494B;
        c1334y.dismiss();
        c1334y.setContentView(null);
        this.f6497e = null;
        this.f6516x.removeCallbacks(this.f6512t);
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: e */
    public final void mo2993e() {
        int i7;
        int paddingBottom;
        C1287n1 c1287n1;
        C1287n1 c1287n12 = this.f6497e;
        Context context = this.f6495c;
        C1334y c1334y = this.f6494B;
        if (c1287n12 == null) {
            C1287n1 c1287n1Mo3155q = mo3155q(context, !this.f6493A);
            this.f6497e = c1287n1Mo3155q;
            c1287n1Mo3155q.setAdapter(this.f6496d);
            this.f6497e.setOnItemClickListener(this.f6510r);
            this.f6497e.setFocusable(true);
            this.f6497e.setFocusableInTouchMode(true);
            this.f6497e.setOnItemSelectedListener(new C1312s1(0, this));
            this.f6497e.setOnScrollListener(this.f6514v);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f6511s;
            if (onItemSelectedListener != null) {
                this.f6497e.setOnItemSelectedListener(onItemSelectedListener);
            }
            c1334y.setContentView(this.f6497e);
        }
        Drawable background = c1334y.getBackground();
        Rect rect = this.f6517y;
        if (background != null) {
            background.getPadding(rect);
            int i8 = rect.top;
            i7 = rect.bottom + i8;
            if (!this.f6503k) {
                this.f6501i = -i8;
            }
        } else {
            rect.setEmpty();
            i7 = 0;
        }
        int iM3238a = AbstractC1316t1.m3238a(c1334y, this.f6509q, this.f6501i, c1334y.getInputMethodMode() == 2);
        int i9 = this.f6498f;
        if (i9 == -1) {
            paddingBottom = iM3238a + i7;
        } else {
            int i10 = this.f6499g;
            int iM3202a = this.f6497e.m3202a(i10 != -2 ? i10 != -1 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iM3238a);
            paddingBottom = iM3202a + (iM3202a > 0 ? this.f6497e.getPaddingBottom() + this.f6497e.getPaddingTop() + i7 : 0);
        }
        boolean z6 = c1334y.getInputMethodMode() == 2;
        AbstractC2147n.m4777d(c1334y, this.f6502j);
        if (c1334y.isShowing()) {
            View view = this.f6509q;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(view)) {
                int width = this.f6499g;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f6509q.getWidth();
                }
                if (i9 == -1) {
                    i9 = z6 ? paddingBottom : -1;
                    if (z6) {
                        c1334y.setWidth(this.f6499g == -1 ? -1 : 0);
                        c1334y.setHeight(0);
                    } else {
                        c1334y.setWidth(this.f6499g == -1 ? -1 : 0);
                        c1334y.setHeight(-1);
                    }
                } else if (i9 == -2) {
                    i9 = paddingBottom;
                }
                c1334y.setOutsideTouchable(true);
                View view2 = this.f6509q;
                int i11 = width;
                int i12 = this.f6500h;
                int i13 = this.f6501i;
                int i14 = i11 < 0 ? -1 : i11;
                if (i9 < 0) {
                    i9 = -1;
                }
                c1334y.update(view2, i12, i13, i14, i9);
                return;
            }
            return;
        }
        int width2 = this.f6499g;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f6509q.getWidth();
        }
        if (i9 == -1) {
            i9 = -1;
        } else if (i9 == -2) {
            i9 = paddingBottom;
        }
        c1334y.setWidth(width2);
        c1334y.setHeight(i9);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f6491C;
            if (method != null) {
                try {
                    method.invoke(c1334y, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            AbstractC1320u1.m3247b(c1334y, true);
        }
        c1334y.setOutsideTouchable(true);
        c1334y.setTouchInterceptor(this.f6513u);
        if (this.f6505m) {
            AbstractC2147n.m4776c(c1334y, this.f6504l);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f6492D;
            if (method2 != null) {
                try {
                    method2.invoke(c1334y, this.f6518z);
                } catch (Exception unused2) {
                }
            }
        } else {
            AbstractC1320u1.m3246a(c1334y, this.f6518z);
        }
        AbstractC2146m.m4773a(c1334y, this.f6509q, this.f6500h, this.f6501i, this.f6506n);
        this.f6497e.setSelection(-1);
        if ((!this.f6493A || this.f6497e.isInTouchMode()) && (c1287n1 = this.f6497e) != null) {
            c1287n1.setListSelectionHidden(true);
            c1287n1.requestLayout();
        }
        if (this.f6493A) {
            return;
        }
        this.f6516x.post(this.f6515w);
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: h */
    public final C1287n1 mo2994h() {
        return this.f6497e;
    }

    /* renamed from: i */
    public final void m3280i(Drawable drawable) {
        this.f6494B.setBackgroundDrawable(drawable);
    }

    /* renamed from: j */
    public final void m3281j(int i7) {
        this.f6501i = i7;
        this.f6503k = true;
    }

    /* renamed from: l */
    public final void m3282l(int i7) {
        this.f6500h = i7;
    }

    /* renamed from: n */
    public final int m3283n() {
        if (this.f6503k) {
            return this.f6501i;
        }
        return 0;
    }

    /* renamed from: p */
    public void mo3172p(ListAdapter listAdapter) {
        C1328w1 c1328w1 = this.f6508p;
        if (c1328w1 == null) {
            this.f6508p = new C1328w1(0, this);
        } else {
            ListAdapter listAdapter2 = this.f6496d;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1328w1);
            }
        }
        this.f6496d = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f6508p);
        }
        C1287n1 c1287n1 = this.f6497e;
        if (c1287n1 != null) {
            c1287n1.setAdapter(this.f6496d);
        }
    }

    /* renamed from: q */
    public C1287n1 mo3155q(Context context, boolean z6) {
        return new C1287n1(context, z6);
    }

    /* renamed from: r */
    public final void m3284r(int i7) {
        Drawable background = this.f6494B.getBackground();
        if (background == null) {
            this.f6499g = i7;
            return;
        }
        Rect rect = this.f6517y;
        background.getPadding(rect);
        this.f6499g = rect.left + rect.right + i7;
    }

    public C1340z1(Context context, AttributeSet attributeSet, int i7, int i8) {
        int resourceId;
        this.f6498f = -2;
        this.f6499g = -2;
        this.f6502j = 1002;
        this.f6506n = 0;
        this.f6507o = Integer.MAX_VALUE;
        this.f6512t = new RunnableC1324v1(this, 1);
        this.f6513u = new ViewOnTouchListenerC1336y1(this);
        this.f6514v = new C1332x1(this);
        this.f6515w = new RunnableC1324v1(this, 0);
        this.f6517y = new Rect();
        this.f6495c = context;
        this.f6516x = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4727q, i7, 0);
        this.f6500h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f6501i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f6503k = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1334y c1334y = new C1334y(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4731u, i7, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            AbstractC2147n.m4776c(c1334y, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c1334y.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC0836a.m2463H(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f6494B = c1334y;
        c1334y.setInputMethodMode(1);
    }
}
