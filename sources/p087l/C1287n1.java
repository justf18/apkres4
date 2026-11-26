package p087l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.activity.RunnableC0071k;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import p177x2.ViewOnTouchListenerC2141h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.n1 */
/* loaded from: classes.dex */
public class C1287n1 extends ListView {

    /* renamed from: c */
    public final Rect f6357c;

    /* renamed from: d */
    public int f6358d;

    /* renamed from: e */
    public int f6359e;

    /* renamed from: f */
    public int f6360f;

    /* renamed from: g */
    public int f6361g;

    /* renamed from: h */
    public int f6362h;

    /* renamed from: i */
    public C1277l1 f6363i;

    /* renamed from: j */
    public boolean f6364j;

    /* renamed from: k */
    public final boolean f6365k;

    /* renamed from: l */
    public boolean f6366l;

    /* renamed from: m */
    public ViewOnTouchListenerC2141h f6367m;

    /* renamed from: n */
    public RunnableC0071k f6368n;

    public C1287n1(Context context, boolean z6) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f6357c = new Rect();
        this.f6358d = 0;
        this.f6359e = 0;
        this.f6360f = 0;
        this.f6361g = 0;
        this.f6365k = z6;
        setCacheColorHint(0);
    }

    /* renamed from: a */
    public final int m3202a(int i7, int i8) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i9 = 0;
        View view = null;
        for (int i10 = 0; i10 < count; i10++) {
            int itemViewType = adapter.getItemViewType(i10);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = adapter.getView(i10, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i11 = layoutParams.height;
            view.measure(i7, i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i10 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i8) {
                return i8;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3203b(android.view.MotionEvent r18, int r19) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.C1287n1.m3203b(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f6357c;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f6368n != null) {
            return;
        }
        super.drawableStateChanged();
        C1277l1 c1277l1 = this.f6363i;
        if (c1277l1 != null) {
            c1277l1.f6340d = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f6366l && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f6365k || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f6365k || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f6365k || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f6365k && this.f6364j) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f6368n = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f6368n == null) {
            RunnableC0071k runnableC0071k = new RunnableC0071k(6, this);
            this.f6368n = runnableC0071k;
            post(runnableC0071k);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i7 < 30 || !AbstractC1267j1.f6293d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        AbstractC1267j1.f6290a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        AbstractC1267j1.f6291b.invoke(this, Integer.valueOf(iPointToPosition));
                        AbstractC1267j1.f6292c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e7) {
                        e7.printStackTrace();
                    } catch (InvocationTargetException e8) {
                        e8.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f6366l && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f6362h = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0071k runnableC0071k = this.f6368n;
        if (runnableC0071k != null) {
            C1287n1 c1287n1 = (C1287n1) runnableC0071k.f145d;
            c1287n1.f6368n = null;
            c1287n1.removeCallbacks(runnableC0071k);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z6) {
        this.f6364j = z6;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C1277l1 c1277l1 = null;
        if (drawable != null) {
            C1277l1 c1277l12 = new C1277l1();
            Drawable drawable2 = c1277l12.f6339c;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c1277l12.f6339c = drawable;
            drawable.setCallback(c1277l12);
            c1277l12.f6340d = true;
            c1277l1 = c1277l12;
        }
        this.f6363i = c1277l1;
        super.setSelector(c1277l1);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f6358d = rect.left;
        this.f6359e = rect.top;
        this.f6360f = rect.right;
        this.f6361g = rect.bottom;
    }
}
