package p121p1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.TextView;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.emoji2.text.C0241u;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sekolah.cbt.R;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p048g.AbstractC0836a;
import p071i6.AbstractC1064q;
import p075j2.AbstractC1121d;
import p090l2.C1356f;
import p110n6.C1513g;
import p122p2.AbstractC1604g;
import p124p5.C1632b;
import p124p5.C1635e;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1636f;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p136r2.C1739d;
import p139r5.AbstractC1797c;
import p146s5.C1848b;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p151t2.C1942y0;
import p151t2.InterfaceC1890h1;
import p151t2.InterfaceC1902l;
import p156u0.AbstractC1970a;
import p157u1.AbstractFutureC1979g;
import p157u1.C1975c;
import p157u1.C1978f;
import p165v2.AbstractC2029a;
import p171w1.C2067c;
import p171w1.C2071g;
import p171w1.C2072h;
import p177x2.AbstractC2138e;
import p177x2.AbstractC2139f;
import p177x2.AbstractC2148o;
import p177x2.AbstractC2149p;
import p177x2.AbstractC2150q;
import p177x2.AbstractC2151r;
import p177x2.AbstractC2152s;
import p177x2.ActionModeCallbackC2153t;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.j */
/* loaded from: classes.dex */
public abstract class AbstractC1593j implements InterfaceC1890h1 {

    /* renamed from: a */
    public static long f6997a = 0;

    /* renamed from: b */
    public static Method f6998b = null;

    /* renamed from: c */
    public static boolean f6999c = true;

    /* renamed from: d */
    public static Field f7000d = null;

    /* renamed from: e */
    public static boolean f7001e = false;

    /* renamed from: f */
    public static boolean f7002f = true;

    /* renamed from: g */
    public static boolean f7003g = false;

    /* renamed from: h */
    public static Method f7004h = null;

    /* renamed from: i */
    public static boolean f7005i = false;

    /* renamed from: j */
    public static Field f7006j;

    /* renamed from: A */
    public static float m3751A(String[] strArr, int i7) throws NumberFormatException {
        float f7 = Float.parseFloat(strArr[i7]);
        if (f7 >= 0.0f && f7 <= 1.0f) {
            return f7;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f7);
    }

    /* renamed from: E */
    public static final int m3752E(int i7, int i8, int i9) {
        if (i9 > 0) {
            if (i7 < i8) {
                int i10 = i8 % i9;
                if (i10 < 0) {
                    i10 += i9;
                }
                int i11 = i7 % i9;
                if (i11 < 0) {
                    i11 += i9;
                }
                int i12 = (i10 - i11) % i9;
                if (i12 < 0) {
                    i12 += i9;
                }
                return i8 - i12;
            }
        } else {
            if (i9 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i7 > i8) {
                int i13 = -i9;
                int i14 = i7 % i13;
                if (i14 < 0) {
                    i14 += i13;
                }
                int i15 = i8 % i13;
                if (i15 < 0) {
                    i15 += i13;
                }
                int i16 = (i14 - i15) % i13;
                if (i16 < 0) {
                    i16 += i13;
                }
                return i16 + i8;
            }
        }
        return i8;
    }

    /* renamed from: H */
    public static final long m3753H(double d7) {
        return m3764X(4294967296L, (float) d7);
    }

    /* renamed from: I */
    public static final long m3754I(int i7) {
        return m3764X(4294967296L, i7);
    }

    /* renamed from: J */
    public static C1739d m3755J(AppCompatTextView appCompatTextView) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            return new C1739d(AbstractC2152s.m4800c(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iM4789a = AbstractC2150q.m4789a(appCompatTextView);
        int iM4792d = AbstractC2150q.m4792d(appCompatTextView);
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i7 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
                boolean z6 = AbstractC2149p.m4782b(appCompatTextView) == 1;
                switch (AbstractC2149p.m4783c(appCompatTextView)) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z6) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(AbstractC2152s.m4799b(AbstractC2151r.m4797a(AbstractC2149p.m4784d(appCompatTextView)))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new C1739d(textPaint, textDirectionHeuristic, iM4789a, iM4792d);
    }

    /* renamed from: N */
    public static int m3756N(int i7) {
        if (i7 == 1) {
            return 0;
        }
        if (i7 == 2) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        if (i7 == 8) {
            return 3;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 == 32) {
            return 5;
        }
        if (i7 == 64) {
            return 6;
        }
        if (i7 == 128) {
            return 7;
        }
        if (i7 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* renamed from: O */
    public static InterfaceC1634d m3757O(InterfaceC1634d interfaceC1634d) {
        AbstractC2326h.m5099e("<this>", interfaceC1634d);
        AbstractC1797c abstractC1797c = interfaceC1634d instanceof AbstractC1797c ? (AbstractC1797c) interfaceC1634d : null;
        if (abstractC1797c == null || (interfaceC1634d = abstractC1797c.f7695e) != null) {
            return interfaceC1634d;
        }
        InterfaceC1636f interfaceC1636f = (InterfaceC1636f) abstractC1797c.mo2561d().mo358l(C1635e.f7130c);
        InterfaceC1634d c1513g = interfaceC1636f != null ? new C1513g((AbstractC1064q) interfaceC1636f, abstractC1797c) : abstractC1797c;
        abstractC1797c.f7695e = c1513g;
        return c1513g;
    }

    /* renamed from: P */
    public static boolean m3758P() {
        try {
            if (f6998b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f6998b == null) {
                f6997a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f6998b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f6998b.invoke(null, Long.valueOf(f6997a))).booleanValue();
        } catch (Exception e7) {
            if (!(e7 instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: Q */
    public static boolean m3759Q(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: R */
    public static boolean m3760R(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* renamed from: S */
    public static final boolean m3761S(long j7) {
        C1597n[] c1597nArr = AbstractC1596m.f7011a;
        return (j7 & 1095216660480L) == 0;
    }

    /* renamed from: T */
    public static InterfaceC1639i m3762T(InterfaceC1637g interfaceC1637g, InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        return AbstractC2326h.m5095a(interfaceC1637g.getKey(), interfaceC1638h) ? C1640j.f7131c : interfaceC1637g;
    }

    /* renamed from: V */
    public static float m3763V(EdgeEffect edgeEffect, float f7, float f8) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2139f.m4760c(edgeEffect, f7, f8);
        }
        AbstractC2138e.m4757a(edgeEffect, f7, f8);
        return f7;
    }

    /* renamed from: X */
    public static final long m3764X(long j7, float f7) {
        long jFloatToIntBits = j7 | (Float.floatToIntBits(f7) & 4294967295L);
        C1597n[] c1597nArr = AbstractC1596m.f7011a;
        return jFloatToIntBits;
    }

    /* renamed from: Y */
    public static void m3765Y(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Animator animator = (Animator) arrayList.get(i7);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    /* renamed from: Z */
    public static InterfaceC1639i m3766Z(InterfaceC1637g interfaceC1637g, InterfaceC1639i interfaceC1639i) {
        AbstractC2326h.m5099e("context", interfaceC1639i);
        return interfaceC1639i == C1640j.f7131c ? interfaceC1637g : (InterfaceC1639i) interfaceC1639i.mo359p(interfaceC1637g, C1632b.f7126e);
    }

    /* renamed from: c0 */
    public static TypedValue m3767c0(Context context, int i7) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: d */
    public static final long m3768d(int i7, int i8) {
        return (i8 & 4294967295L) | (i7 << 32);
    }

    /* renamed from: d0 */
    public static boolean m3769d0(Context context, int i7, boolean z6) {
        TypedValue typedValueM3767c0 = m3767c0(context, i7);
        return (typedValueM3767c0 == null || typedValueM3767c0.type != 18) ? z6 : typedValueM3767c0.data != 0;
    }

    /* renamed from: e */
    public static final long m3770e(int i7) {
        long j7 = (i7 << 32) | (0 & 4294967295L);
        int i8 = AbstractC1970a.f7949m;
        return j7;
    }

    /* renamed from: e0 */
    public static int m3771e0(Context context, int i7, int i8) {
        TypedValue typedValueM3767c0 = m3767c0(context, i7);
        return (typedValueM3767c0 == null || typedValueM3767c0.type != 16) ? i8 : typedValueM3767c0.data;
    }

    /* renamed from: f0 */
    public static TimeInterpolator m3772f0(Context context, int i7, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!m3760R(strValueOf, "cubic-bezier") && !m3760R(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m3760R(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return AbstractC2029a.m4597b(m3751A(strArrSplit, 0), m3751A(strArrSplit, 1), m3751A(strArrSplit, 2), m3751A(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!m3760R(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        C1356f[] c1356fArrM2507y = AbstractC0836a.m2507y(strSubstring);
        if (c1356fArrM2507y != null) {
            try {
                C1356f.m3337b(c1356fArrM2507y, path);
            } catch (RuntimeException e7) {
                throw new RuntimeException("Error in parsing " + strSubstring, e7);
            }
        } else {
            path = null;
        }
        return AbstractC2029a.m4598c(path);
    }

    /* renamed from: g0 */
    public static TypedValue m3773g0(Context context, int i7, String str) {
        TypedValue typedValueM3767c0 = m3767c0(context, i7);
        if (typedValueM3767c0 != null) {
            return typedValueM3767c0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i7)));
    }

    /* renamed from: i */
    public static void m3774i(String str, boolean z6) {
        if (!z6) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: j */
    public static void m3775j(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: j0 */
    public static void m3776j0(TextView textView, int i7) {
        m3775j(i7);
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC2152s.m4801d(textView, i7);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i8 = AbstractC2148o.m4778a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i7 > Math.abs(i8)) {
            textView.setPadding(textView.getPaddingLeft(), i7 + i8, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: k */
    public static void m3777k(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: k0 */
    public static void m3778k0(TextView textView, int i7) {
        m3775j(i7);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i8 = AbstractC2148o.m4778a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i7 > Math.abs(i8)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i7 - i8);
        }
    }

    /* renamed from: l */
    public static final void m3779l(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0836a.m2488f(th, th2);
            }
        }
    }

    /* renamed from: m */
    public static Handler m3780m(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1604g.m3828a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: n */
    public static boolean m3781n(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C1942y0.f7882d;
        C1942y0 c1942y0 = (C1942y0) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c1942y0 == null) {
            c1942y0 = new C1942y0();
            c1942y0.f7883a = null;
            c1942y0.f7884b = null;
            c1942y0.f7885c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c1942y0);
        }
        WeakReference weakReference2 = c1942y0.f7885c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c1942y0.f7885c = new WeakReference(keyEvent);
        if (c1942y0.f7884b == null) {
            c1942y0.f7884b = new SparseArray();
        }
        SparseArray sparseArray = c1942y0.f7884b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !AbstractC1900k0.m4315b(view2) || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    /* renamed from: o */
    public static boolean m3782o(InterfaceC1902l interfaceC1902l, View view, Window.Callback callback, KeyEvent keyEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (interfaceC1902l != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return interfaceC1902l.superDispatchKeyEvent(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f7003g) {
                            try {
                                f7004h = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f7003g = true;
                        }
                        Method method = f7004h;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (AbstractC1945z0.m4461c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f7005i) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f7006j = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f7005i = true;
                }
                Field field = f7006j;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (AbstractC1945z0.m4461c(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && AbstractC1945z0.m4461c(view, keyEvent)) || interfaceC1902l.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public static float m3783p(float f7, float f8, float f9, float f10) {
        return (float) Math.hypot(f9 - f7, f10 - f8);
    }

    /* renamed from: p0 */
    public static void m3784p0(ViewGroup viewGroup, boolean z6) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z6);
        } else if (f6999c) {
            try {
                viewGroup.suppressLayout(z6);
            } catch (NoSuchMethodError unused) {
                f6999c = false;
            }
        }
    }

    /* renamed from: q */
    public static float m3785q(float f7, float f8, float f9, float f10) {
        float fM3783p = m3783p(f7, f8, 0.0f, 0.0f);
        float fM3783p2 = m3783p(f7, f8, f9, 0.0f);
        float fM3783p3 = m3783p(f7, f8, f9, f10);
        float fM3783p4 = m3783p(f7, f8, 0.0f, f10);
        return (fM3783p <= fM3783p2 || fM3783p <= fM3783p3 || fM3783p <= fM3783p4) ? (fM3783p2 <= fM3783p3 || fM3783p2 <= fM3783p4) ? fM3783p3 > fM3783p4 ? fM3783p3 : fM3783p4 : fM3783p2 : fM3783p;
    }

    /* renamed from: q0 */
    public static ActionMode.Callback m3786q0(ActionMode.Callback callback) {
        return (!(callback instanceof ActionModeCallbackC2153t) || Build.VERSION.SDK_INT < 26) ? callback : ((ActionModeCallbackC2153t) callback).f8724a;
    }

    /* renamed from: r */
    public static final C1848b m3787r(Enum[] enumArr) {
        AbstractC2326h.m5099e("entries", enumArr);
        return new C1848b(enumArr);
    }

    /* renamed from: r0 */
    public static ActionMode.Callback m3788r0(ActionMode.Callback callback, TextView textView) {
        int i7 = Build.VERSION.SDK_INT;
        return (i7 < 26 || i7 > 27 || (callback instanceof ActionModeCallbackC2153t) || callback == null) ? callback : new ActionModeCallbackC2153t(callback, textView);
    }

    /* renamed from: s */
    public static String m3789s(List list, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = list.get(i8);
            i7++;
            if (i7 > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        return sb.toString();
    }

    /* renamed from: t */
    public static AbstractC1593j m3790t(int i7, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i7 = 2;
        }
        if (i7 == 0) {
            return new C2072h(dArr, dArr2);
        }
        if (i7 == 2) {
            double d7 = dArr[0];
            double[] dArr3 = dArr2[0];
            C2067c c2067c = new C2067c();
            c2067c.f8176k = d7;
            c2067c.f8177l = dArr3;
            return c2067c;
        }
        C2071g c2071g = new C2071g();
        int length = dArr2[0].length;
        c2071g.f8197m = new double[length];
        c2071g.f8195k = dArr;
        c2071g.f8196l = dArr2;
        if (length > 2) {
            double d8 = 0.0d;
            int i8 = 0;
            while (true) {
                double d9 = d8;
                if (i8 >= dArr.length) {
                    break;
                }
                double d10 = dArr2[i8][0];
                if (i8 > 0) {
                    Math.hypot(d10 - d8, d10 - d9);
                }
                i8++;
                d8 = d10;
            }
        }
        return c2071g;
    }

    /* renamed from: u */
    public static InterfaceC1637g m3791u(InterfaceC1637g interfaceC1637g, InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        if (AbstractC2326h.m5095a(interfaceC1637g.getKey(), interfaceC1638h)) {
            return interfaceC1637g;
        }
        return null;
    }

    /* renamed from: v */
    public static ColorStateList m3792v(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        ColorStateList colorStateListM2981c;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateListM2981c = AbstractC1121d.m2981c(context, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateListM2981c;
    }

    /* renamed from: w */
    public static ColorStateList m3793w(Context context, C0241u c0241u, int i7) {
        int resourceId;
        ColorStateList colorStateListM2981c;
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateListM2981c = AbstractC1121d.m2981c(context, resourceId)) == null) ? c0241u.m888z(i7) : colorStateListM2981c;
    }

    /* renamed from: x */
    public static int m3794x(Context context, TypedArray typedArray, int i7, int i8) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i7, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i7, i8);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i8);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: y */
    public static float m3795y(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2139f.m4759b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: z */
    public static Drawable m3796z(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        Drawable drawableM2463H;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (drawableM2463H = AbstractC0836a.m2463H(context, resourceId)) == null) ? typedArray.getDrawable(i7) : drawableM2463H;
    }

    /* renamed from: B */
    public abstract double mo3797B(double d7);

    /* renamed from: C */
    public abstract void mo3798C(double d7, double[] dArr);

    /* renamed from: D */
    public abstract void mo3799D(double d7, float[] fArr);

    /* renamed from: F */
    public abstract double mo3800F(double d7);

    /* renamed from: G */
    public abstract void mo3801G(double d7, double[] dArr);

    /* renamed from: K */
    public abstract double[] mo3802K();

    /* renamed from: L */
    public float mo3803L(View view) {
        if (f7002f) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f7002f = false;
            }
        }
        return view.getAlpha();
    }

    /* renamed from: M */
    public abstract void mo3804M(int i7);

    /* renamed from: a0 */
    public abstract void mo3805a0(C1978f c1978f, C1978f c1978f2);

    /* renamed from: b0 */
    public abstract void mo3806b0(C1978f c1978f, Thread thread);

    /* renamed from: f */
    public abstract boolean mo3807f(AbstractFutureC1979g abstractFutureC1979g, C1975c c1975c);

    /* renamed from: g */
    public abstract boolean mo3808g(AbstractFutureC1979g abstractFutureC1979g, Object obj, Object obj2);

    /* renamed from: h */
    public abstract boolean mo3809h(AbstractFutureC1979g abstractFutureC1979g, C1978f c1978f, C1978f c1978f2);

    /* renamed from: i0 */
    public abstract void mo3811i0(boolean z6);

    /* renamed from: l0 */
    public abstract void mo3812l0();

    /* renamed from: m0 */
    public void mo3813m0(View view, float f7) {
        if (f7002f) {
            try {
                view.setTransitionAlpha(f7);
                return;
            } catch (NoSuchMethodError unused) {
                f7002f = false;
            }
        }
        view.setAlpha(f7);
    }

    /* renamed from: n0 */
    public void mo3814n0(int i7, View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!f7001e) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f7000d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f7001e = true;
        }
        Field field = f7000d;
        if (field != null) {
            try {
                f7000d.setInt(view, i7 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* renamed from: o0 */
    public abstract void mo3815o0();

    /* renamed from: W */
    public void mo1730W() {
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: c */
    public void mo2387c() {
    }

    /* renamed from: U */
    public void mo1731U(FloatingActionButton floatingActionButton) {
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: b */
    public void mo2962b(View view) {
    }

    /* renamed from: h0 */
    public void mo3810h0(boolean z6) {
    }
}
