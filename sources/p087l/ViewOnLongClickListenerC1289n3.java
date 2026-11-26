package p087l;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.sekolah.cbt.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p151t2.AbstractC1866b1;
import p151t2.AbstractC1870c1;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.n3 */
/* loaded from: classes.dex */
public final class ViewOnLongClickListenerC1289n3 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: m */
    public static ViewOnLongClickListenerC1289n3 f6370m;

    /* renamed from: n */
    public static ViewOnLongClickListenerC1289n3 f6371n;

    /* renamed from: c */
    public final View f6372c;

    /* renamed from: d */
    public final CharSequence f6373d;

    /* renamed from: e */
    public final int f6374e;

    /* renamed from: f */
    public final RunnableC1284m3 f6375f;

    /* renamed from: g */
    public final RunnableC1284m3 f6376g;

    /* renamed from: h */
    public int f6377h;

    /* renamed from: i */
    public int f6378i;

    /* renamed from: j */
    public C1294o3 f6379j;

    /* renamed from: k */
    public boolean f6380k;

    /* renamed from: l */
    public boolean f6381l;

    /* JADX WARN: Type inference failed for: r0v0, types: [l.m3] */
    /* JADX WARN: Type inference failed for: r0v1, types: [l.m3] */
    public ViewOnLongClickListenerC1289n3(View view, CharSequence charSequence) {
        final int i7 = 0;
        this.f6375f = new Runnable(this) { // from class: l.m3

            /* renamed from: d */
            public final /* synthetic */ ViewOnLongClickListenerC1289n3 f6352d;

            {
                this.f6352d = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                switch (i7) {
                    case 0:
                        this.f6352d.m3206c(false);
                        break;
                    default:
                        this.f6352d.m3205a();
                        break;
                }
            }
        };
        final int i8 = 1;
        this.f6376g = new Runnable(this) { // from class: l.m3

            /* renamed from: d */
            public final /* synthetic */ ViewOnLongClickListenerC1289n3 f6352d;

            {
                this.f6352d = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                switch (i8) {
                    case 0:
                        this.f6352d.m3206c(false);
                        break;
                    default:
                        this.f6352d.m3205a();
                        break;
                }
            }
        };
        this.f6372c = view;
        this.f6373d = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = AbstractC1870c1.f7800a;
        this.f6374e = Build.VERSION.SDK_INT >= 28 ? AbstractC1866b1.m4218a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f6381l = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: b */
    public static void m3204b(ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n3) {
        ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n32 = f6370m;
        if (viewOnLongClickListenerC1289n32 != null) {
            viewOnLongClickListenerC1289n32.f6372c.removeCallbacks(viewOnLongClickListenerC1289n32.f6375f);
        }
        f6370m = viewOnLongClickListenerC1289n3;
        if (viewOnLongClickListenerC1289n3 != null) {
            viewOnLongClickListenerC1289n3.f6372c.postDelayed(viewOnLongClickListenerC1289n3.f6375f, ViewConfiguration.getLongPressTimeout());
        }
    }

    /* renamed from: a */
    public final void m3205a() {
        ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n3 = f6371n;
        View view = this.f6372c;
        if (viewOnLongClickListenerC1289n3 == this) {
            f6371n = null;
            C1294o3 c1294o3 = this.f6379j;
            if (c1294o3 != null) {
                View view2 = c1294o3.f6383b;
                if (view2.getParent() != null) {
                    ((WindowManager) c1294o3.f6382a.getSystemService("window")).removeView(view2);
                }
                this.f6379j = null;
                this.f6381l = true;
                view.removeOnAttachStateChangeListener(this);
            }
        }
        if (f6370m == this) {
            m3204b(null);
        }
        view.removeCallbacks(this.f6376g);
    }

    /* renamed from: c */
    public final void m3206c(boolean z6) throws Resources.NotFoundException {
        int height;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long longPressTimeout;
        long j7;
        long j8;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        View view = this.f6372c;
        if (AbstractC1900k0.m4315b(view)) {
            m3204b(null);
            ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n3 = f6371n;
            if (viewOnLongClickListenerC1289n3 != null) {
                viewOnLongClickListenerC1289n3.m3205a();
            }
            f6371n = this;
            this.f6380k = z6;
            C1294o3 c1294o3 = new C1294o3(view.getContext());
            this.f6379j = c1294o3;
            int width = this.f6377h;
            int i12 = this.f6378i;
            boolean z7 = this.f6380k;
            View view2 = c1294o3.f6383b;
            ViewParent parent = view2.getParent();
            Context context = c1294o3.f6382a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            c1294o3.f6384c.setText(this.f6373d);
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            WindowManager.LayoutParams layoutParams = c1294o3.f6385d;
            layoutParams.token = applicationWindowToken;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i12 + dimensionPixelOffset2;
                i7 = i12 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i7 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z7 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                i11 = 1;
            } else {
                Rect rect = c1294o3.f6386e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i8 = width;
                    i9 = i7;
                    i10 = 0;
                    i11 = 1;
                } else {
                    Resources resources = context.getResources();
                    i11 = 1;
                    i8 = width;
                    i9 = i7;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i10 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = c1294o3.f6388g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = c1294o3.f6387f;
                view.getLocationOnScreen(iArr2);
                int i13 = iArr2[i10] - iArr[i10];
                iArr2[i10] = i13;
                iArr2[i11] = iArr2[i11] - iArr[i11];
                layoutParams.x = (i13 + i8) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, i10);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i14 = iArr2[i11];
                int i15 = ((i14 + i9) - dimensionPixelOffset3) - measuredHeight;
                int i16 = i14 + height + dimensionPixelOffset3;
                if (z7) {
                    if (i15 >= 0) {
                        layoutParams.y = i15;
                    } else {
                        layoutParams.y = i16;
                    }
                } else if (measuredHeight + i16 <= rect.height()) {
                    layoutParams.y = i16;
                } else {
                    layoutParams.y = i15;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f6380k) {
                j8 = 2500;
            } else {
                if ((AbstractC1889h0.m4276g(view) & 1) == i11) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j7 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j7 = 15000;
                }
                j8 = j7 - longPressTimeout;
            }
            RunnableC1284m3 runnableC1284m3 = this.f6376g;
            view.removeCallbacks(runnableC1284m3);
            view.postDelayed(runnableC1284m3, j8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            l.o3 r4 = r3.f6379j
            r0 = 0
            if (r4 == 0) goto La
            boolean r4 = r3.f6380k
            if (r4 == 0) goto La
            goto L6f
        La:
            android.view.View r4 = r3.f6372c
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L25
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L25
            goto L6f
        L25:
            int r1 = r5.getAction()
            r2 = 7
            if (r1 == r2) goto L38
            r4 = 10
            if (r1 == r4) goto L31
            goto L6f
        L31:
            r4 = 1
            r3.f6381l = r4
            r3.m3205a()
            return r0
        L38:
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L6f
            l.o3 r4 = r3.f6379j
            if (r4 != 0) goto L6f
            float r4 = r5.getX()
            int r4 = (int) r4
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r3.f6381l
            if (r1 != 0) goto L66
            int r1 = r3.f6377h
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f6374e
            if (r1 > r2) goto L66
            int r1 = r3.f6378i
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r1 <= r2) goto L6f
        L66:
            r3.f6377h = r4
            r3.f6378i = r5
            r3.f6381l = r0
            m3204b(r3)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.ViewOnLongClickListenerC1289n3.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f6377h = view.getWidth() / 2;
        this.f6378i = view.getHeight() / 2;
        m3206c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m3205a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
