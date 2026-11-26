package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.emoji2.text.C0241u;
import p032e.AbstractC0735a;
import p080k.C1141b;
import p080k.ViewTreeObserverOnGlobalLayoutListenerC1145d;
import p087l.AbstractC1290o;
import p087l.C1295p;
import p087l.C1300q;
import p087l.C1305r;
import p087l.C1340z1;
import p087l.ViewOnClickListenerC1310s;
import p151t2.AbstractC1872d;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: c */
    public final C1305r f298c;

    /* renamed from: d */
    public final ViewOnClickListenerC1310s f299d;

    /* renamed from: e */
    public final View f300e;

    /* renamed from: f */
    public final FrameLayout f301f;

    /* renamed from: g */
    public final ImageView f302g;

    /* renamed from: h */
    public final FrameLayout f303h;

    /* renamed from: i */
    public AbstractC1872d f304i;

    /* renamed from: j */
    public final ViewTreeObserverOnGlobalLayoutListenerC1145d f305j;

    /* renamed from: k */
    public C1340z1 f306k;

    /* renamed from: l */
    public PopupWindow.OnDismissListener f307l;

    /* renamed from: m */
    public boolean f308m;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: c */
        public static final int[] f309c = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C0241u c0241uM844O = C0241u.m844O(context, attributeSet, f309c);
            setBackgroundDrawable(c0241uM844O.m847A(0));
            c0241uM844O.m863S();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m216a() {
        if (m217b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f305j);
            }
        }
    }

    /* renamed from: b */
    public final boolean m217b() {
        return getListPopupWindow().f6494B.isShowing();
    }

    public AbstractC1290o getDataModel() {
        this.f298c.getClass();
        return null;
    }

    public C1340z1 getListPopupWindow() {
        if (this.f306k == null) {
            C1340z1 c1340z1 = new C1340z1(getContext());
            this.f306k = c1340z1;
            c1340z1.mo3172p(this.f298c);
            C1340z1 c1340z12 = this.f306k;
            c1340z12.f6509q = this;
            c1340z12.f6493A = true;
            c1340z12.f6494B.setFocusable(true);
            C1340z1 c1340z13 = this.f306k;
            ViewOnClickListenerC1310s viewOnClickListenerC1310s = this.f299d;
            c1340z13.f6510r = viewOnClickListenerC1310s;
            c1340z13.f6494B.setOnDismissListener(viewOnClickListenerC1310s);
        }
        return this.f306k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f298c.getClass();
        this.f308m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f298c.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f305j);
        }
        if (m217b()) {
            m216a();
        }
        this.f308m = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        this.f300e.layout(0, 0, i9 - i7, i10 - i8);
        if (m217b()) {
            return;
        }
        m216a();
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        if (this.f303h.getVisibility() != 0) {
            i8 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8), 1073741824);
        }
        View view = this.f300e;
        measureChild(view, i7, i8);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(AbstractC1290o abstractC1290o) {
        C1305r c1305r = this.f298c;
        c1305r.f6403c.f298c.getClass();
        c1305r.notifyDataSetChanged();
        if (m217b()) {
            m216a();
            if (m217b() || !this.f308m) {
                return;
            }
            c1305r.getClass();
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    public void setExpandActivityOverflowButtonContentDescription(int i7) {
        this.f302g.setContentDescription(getContext().getString(i7));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f302g.setImageDrawable(drawable);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f307l = onDismissListener;
    }

    public void setProvider(AbstractC1872d abstractC1872d) {
        this.f304i = abstractC1872d;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        new C1295p(this, 0);
        int i8 = 2;
        this.f305j = new ViewTreeObserverOnGlobalLayoutListenerC1145d(i8, this);
        int[] iArr = AbstractC0735a.f4715e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        AbstractC1945z0.m4473o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i7);
        typedArrayObtainStyledAttributes.getInt(1, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(com.sekolah.cbt.R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        ViewOnClickListenerC1310s viewOnClickListenerC1310s = new ViewOnClickListenerC1310s(this);
        this.f299d = viewOnClickListenerC1310s;
        View viewFindViewById = findViewById(com.sekolah.cbt.R.id.activity_chooser_view_content);
        this.f300e = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(com.sekolah.cbt.R.id.default_activity_button);
        this.f303h = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC1310s);
        frameLayout.setOnLongClickListener(viewOnClickListenerC1310s);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(com.sekolah.cbt.R.id.expand_activities_button);
        frameLayout2.setOnClickListener(viewOnClickListenerC1310s);
        frameLayout2.setAccessibilityDelegate(new C1300q());
        frameLayout2.setOnTouchListener(new C1141b(this, frameLayout2, i8));
        this.f301f = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(com.sekolah.cbt.R.id.image);
        this.f302g = imageView;
        imageView.setImageDrawable(drawable);
        C1305r c1305r = new C1305r(this);
        this.f298c = c1305r;
        c1305r.registerDataSetObserver(new C1295p(this, 1));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.abc_config_prefDialogWidth));
    }

    public void setDefaultActionButtonContentDescription(int i7) {
    }

    public void setInitialActivityCount(int i7) {
    }
}
