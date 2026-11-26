package p087l;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import p032e.AbstractC0735a;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.k3 */
/* loaded from: classes.dex */
public final class C1274k3 implements InterfaceC1242e1 {

    /* renamed from: a */
    public final Toolbar f6324a;

    /* renamed from: b */
    public int f6325b;

    /* renamed from: c */
    public final View f6326c;

    /* renamed from: d */
    public Drawable f6327d;

    /* renamed from: e */
    public Drawable f6328e;

    /* renamed from: f */
    public final Drawable f6329f;

    /* renamed from: g */
    public final boolean f6330g;

    /* renamed from: h */
    public CharSequence f6331h;

    /* renamed from: i */
    public final CharSequence f6332i;

    /* renamed from: j */
    public final CharSequence f6333j;

    /* renamed from: k */
    public Window.Callback f6334k;

    /* renamed from: l */
    public boolean f6335l;

    /* renamed from: m */
    public C1270k f6336m;

    /* renamed from: n */
    public final int f6337n;

    /* renamed from: o */
    public final Drawable f6338o;

    public C1274k3(Toolbar toolbar, boolean z6) {
        Drawable drawable;
        this.f6337n = 0;
        this.f6324a = toolbar;
        this.f6331h = toolbar.getTitle();
        this.f6332i = toolbar.getSubtitle();
        this.f6330g = this.f6331h != null;
        this.f6329f = toolbar.getNavigationIcon();
        C0241u c0241uM845P = C0241u.m845P(toolbar.getContext(), null, AbstractC0735a.f4711a, R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        int i7 = 15;
        this.f6338o = c0241uM845P.m847A(15);
        if (z6) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f6330g = true;
                this.f6331h = text;
                if ((this.f6325b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f6330g) {
                        AbstractC1945z0.m4475q(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f6332i = text2;
                if ((this.f6325b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableM847A = c0241uM845P.m847A(20);
            if (drawableM847A != null) {
                this.f6328e = drawableM847A;
                m3195c();
            }
            Drawable drawableM847A2 = c0241uM845P.m847A(17);
            if (drawableM847A2 != null) {
                this.f6327d = drawableM847A2;
                m3195c();
            }
            if (this.f6329f == null && (drawable = this.f6338o) != null) {
                this.f6329f = drawable;
                if ((this.f6325b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            m3193a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f6326c;
                if (view != null && (this.f6325b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f6326c = viewInflate;
                if (viewInflate != null && (this.f6325b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                m3193a(this.f6325b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                toolbar.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                toolbar.setTitleTextAppearance(toolbar.getContext(), resourceId2);
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                toolbar.setSubtitleTextAppearance(toolbar.getContext(), resourceId3);
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f6338o = toolbar.getNavigationIcon();
            } else {
                i7 = 11;
            }
            this.f6325b = i7;
        }
        c0241uM845P.m863S();
        if (R.string.abc_action_bar_up_description != this.f6337n) {
            this.f6337n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i8 = this.f6337n;
                this.f6333j = i8 != 0 ? toolbar.getContext().getString(i8) : null;
                m3194b();
            }
        }
        this.f6333j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC1269j3(this));
    }

    /* renamed from: a */
    public final void m3193a(int i7) {
        View view;
        int i8 = this.f6325b ^ i7;
        this.f6325b = i7;
        if (i8 != 0) {
            int i9 = i8 & 4;
            Toolbar toolbar = this.f6324a;
            if (i9 != 0) {
                if ((i7 & 4) != 0) {
                    m3194b();
                }
                if ((this.f6325b & 4) != 0) {
                    Drawable drawable = this.f6329f;
                    if (drawable == null) {
                        drawable = this.f6338o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i8 & 3) != 0) {
                m3195c();
            }
            if ((i8 & 8) != 0) {
                if ((i7 & 8) != 0) {
                    toolbar.setTitle(this.f6331h);
                    toolbar.setSubtitle(this.f6332i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i8 & 16) == 0 || (view = this.f6326c) == null) {
                return;
            }
            if ((i7 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* renamed from: b */
    public final void m3194b() {
        if ((this.f6325b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f6333j);
            Toolbar toolbar = this.f6324a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f6337n);
            } else {
                toolbar.setNavigationContentDescription(this.f6333j);
            }
        }
    }

    /* renamed from: c */
    public final void m3195c() {
        Drawable drawable;
        int i7 = this.f6325b;
        if ((i7 & 2) == 0) {
            drawable = null;
        } else if ((i7 & 1) == 0 || (drawable = this.f6328e) == null) {
            drawable = this.f6327d;
        }
        this.f6324a.setLogo(drawable);
    }
}
