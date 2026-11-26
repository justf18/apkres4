package p048g;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p008ui.platform.AbstractC0193u1;
import androidx.fragment.app.C0277p;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p011b1.AbstractC0459v;
import p011b1.C0433i;
import p015b5.C0525f;
import p039e6.C0758d;
import p058h1.AbstractC0895c;
import p058h1.AbstractC0902j;
import p058h1.AbstractC0904l;
import p058h1.AbstractC0905m;
import p058h1.C0893a;
import p058h1.C0894b;
import p058h1.C0900h;
import p059h2.AbstractC0931s;
import p065i0.AbstractC0986g;
import p065i0.AbstractC0992m;
import p065i0.C0982c;
import p065i0.C0999t;
import p074j1.AbstractC1102b;
import p074j1.C1111k;
import p075j2.AbstractC1120c;
import p077j4.C1128b;
import p077j4.C1129c;
import p077j4.C1131e;
import p077j4.InterfaceC1132f;
import p083k2.C1185f;
import p087l.AbstractC1279l3;
import p087l.C1253g2;
import p087l.ViewOnLongClickListenerC1289n3;
import p090l2.AbstractC1351a;
import p090l2.AbstractC1363m;
import p090l2.C1356f;
import p093l5.C1382e;
import p093l5.C1384g;
import p093l5.C1385h;
import p093l5.C1387j;
import p093l5.EnumC1380c;
import p093l5.InterfaceC1379b;
import p096m0.C1424d;
import p098m2.AbstractC1428b;
import p098m2.AbstractC1432f;
import p098m2.InterfaceC1431e;
import p101m5.C1454t;
import p112o0.C1535c;
import p113o1.C1540b;
import p113o1.C1543e;
import p113o1.InterfaceC1544f;
import p120p0.AbstractC1579l;
import p120p0.C1573f;
import p121p1.AbstractC1593j;
import p121p1.AbstractC1596m;
import p121p1.C1597n;
import p121p1.InterfaceC1585b;
import p129q2.C1701g;
import p151t2.AbstractC1885g0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p154t5.AbstractC1967a;
import p161u5.AbstractC2019a;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g.a */
/* loaded from: classes.dex */
public abstract class AbstractC0836a {
    public AbstractC0836a() {
        new ConcurrentHashMap();
    }

    /* renamed from: A */
    public static C1356f[] m2457A(C1356f[] c1356fArr) {
        if (c1356fArr == null) {
            return null;
        }
        C1356f[] c1356fArr2 = new C1356f[c1356fArr.length];
        for (int i7 = 0; i7 < c1356fArr.length; i7++) {
            C1356f c1356f = c1356fArr[i7];
            C1356f c1356f2 = new C1356f();
            c1356f2.f6534a = c1356f.f6534a;
            float[] fArr = c1356f.f6535b;
            c1356f2.f6535b = m2502p(fArr, fArr.length);
            c1356fArr2[i7] = c1356f2;
        }
        return c1356fArr2;
    }

    /* renamed from: B */
    public static final boolean m2458B(char c7, char c8, boolean z6) {
        if (c7 == c8) {
            return true;
        }
        if (!z6) {
            return false;
        }
        char upperCase = Character.toUpperCase(c7);
        char upperCase2 = Character.toUpperCase(c8);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* renamed from: D */
    public static int[] m2459D(int[] iArr) {
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i8 = iArr[i7];
            if (i8 == 16842912) {
                return iArr;
            }
            if (i8 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i7] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    /* renamed from: E */
    public static int m2460E(int i7, View view) {
        Context context = view.getContext();
        TypedValue typedValueM3773g0 = AbstractC1593j.m3773g0(view.getContext(), i7, view.getClass().getCanonicalName());
        int i8 = typedValueM3773g0.resourceId;
        return i8 != 0 ? AbstractC1120c.m2976a(context, i8) : typedValueM3773g0.data;
    }

    /* renamed from: F */
    public static int m2461F(Context context, int i7, int i8) {
        Integer numValueOf;
        TypedValue typedValueM3767c0 = AbstractC1593j.m3767c0(context, i7);
        if (typedValueM3767c0 != null) {
            int i9 = typedValueM3767c0.resourceId;
            numValueOf = Integer.valueOf(i9 != 0 ? AbstractC1120c.m2976a(context, i9) : typedValueM3767c0.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i8;
    }

    /* renamed from: G */
    public static ColorStateList m2462G(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC0193u1.m651u(drawable)) {
            return null;
        }
        return AbstractC0193u1.m638h(drawable).getColorStateList();
    }

    /* renamed from: H */
    public static Drawable m2463H(Context context, int i7) {
        return C1253g2.m3174b().m3177c(context, i7);
    }

    /* renamed from: J */
    public static Intent m2464J(AppCompatActivity appCompatActivity) {
        Intent intentM2607a = AbstractC0931s.m2607a(appCompatActivity);
        if (intentM2607a != null) {
            return intentM2607a;
        }
        try {
            String strM2466L = m2466L(appCompatActivity, appCompatActivity.getComponentName());
            if (strM2466L == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strM2466L);
            try {
                return m2466L(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    /* renamed from: K */
    public static Intent m2465K(AppCompatActivity appCompatActivity, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM2466L = m2466L(appCompatActivity, componentName);
        if (strM2466L == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM2466L);
        return m2466L(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: L */
    public static String m2466L(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: M */
    public static File m2467M(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i7 = 0; i7 < 100; i7++) {
            File file = new File(cacheDir, str + i7);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: N */
    public static boolean m2468N(int i7) {
        if (i7 == 0) {
            return false;
        }
        ThreadLocal threadLocal = AbstractC1351a.f6527a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i7);
        int iGreen = Color.green(i7);
        int iBlue = Color.blue(i7);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d7 = iRed / 255.0d;
        double dPow = d7 < 0.04045d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
        double d8 = iGreen / 255.0d;
        double dPow2 = d8 < 0.04045d ? d8 / 12.92d : Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
        double d9 = iBlue / 255.0d;
        double dPow3 = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d10 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d10;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d10 / 100.0d > 0.5d;
    }

    /* renamed from: P */
    public static final boolean m2469P(char c7) {
        return Character.isWhitespace(c7) || Character.isSpaceChar(c7);
    }

    /* renamed from: Q */
    public static int m2470Q(int i7, float f7, int i8) {
        return AbstractC1351a.m3327c(AbstractC1351a.m3329e(i8, Math.round(Color.alpha(i8) * f7)), i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public static InterfaceC1379b m2471R(InterfaceC2208a interfaceC2208a) {
        EnumC1380c[] enumC1380cArr = EnumC1380c.f6597c;
        C1387j c1387j = new C1387j();
        c1387j.f6606c = (AbstractC2327i) interfaceC2208a;
        c1387j.f6607d = C1385h.f6604a;
        return c1387j;
    }

    /* renamed from: S */
    public static C1384g m2472S(InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("initializer", interfaceC2208a);
        return new C1384g(interfaceC2208a);
    }

    /* renamed from: T */
    public static MappedByteBuffer m2473T(Context context, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorM3351a;
        try {
            parcelFileDescriptorM3351a = AbstractC1363m.m3351a(context.getContentResolver(), uri, "r", null);
        } catch (IOException unused) {
        }
        if (parcelFileDescriptorM3351a == null) {
            if (parcelFileDescriptorM3351a != null) {
                parcelFileDescriptorM3351a.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorM3351a.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                parcelFileDescriptorM3351a.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: U */
    public static Object m2474U(InterfaceC2210c interfaceC2210c, InterfaceC2208a interfaceC2208a) {
        AbstractC0986g c0999t;
        if (interfaceC2210c == null) {
            return interfaceC2208a.invoke();
        }
        AbstractC0986g abstractC0986g = (AbstractC0986g) AbstractC0992m.f5564a.m884v();
        if (abstractC0986g == null || (abstractC0986g instanceof C0982c)) {
            c0999t = new C0999t(abstractC0986g instanceof C0982c ? (C0982c) abstractC0986g : null, interfaceC2210c, null, true, false);
        } else {
            if (interfaceC2210c == null) {
                return interfaceC2208a.invoke();
            }
            c0999t = abstractC0986g.mo2737t(interfaceC2210c);
        }
        try {
            AbstractC0986g abstractC0986gM2756j = c0999t.m2756j();
            try {
                Object objInvoke = interfaceC2208a.invoke();
                AbstractC0986g.m2752p(abstractC0986gM2756j);
                c0999t.mo2733c();
                return objInvoke;
            } catch (Throwable th) {
                AbstractC0986g.m2752p(abstractC0986gM2756j);
                throw th;
            }
        } catch (Throwable th2) {
            c0999t.mo2733c();
            throw th2;
        }
    }

    /* renamed from: V */
    public static void m2475V(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* renamed from: W */
    public static void m2476W(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        AbstractC1428b.m3424h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* renamed from: Z */
    public static void m2477Z(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean zM4264a = AbstractC1885g0.m4264a(checkableImageButton);
        boolean z6 = onLongClickListener != null;
        boolean z7 = zM4264a || z6;
        checkableImageButton.setFocusable(z7);
        checkableImageButton.setClickable(zM4264a);
        checkableImageButton.setPressable(zM4264a);
        checkableImageButton.setLongClickable(z6);
        AbstractC1889h0.m4288s(checkableImageButton, z7 ? 1 : 2);
    }

    /* renamed from: a */
    public static final long m2478a(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i7 + ", end: " + i8 + ']').toString());
        }
        if (i8 >= 0) {
            long j7 = (i8 & 4294967295L) | (i7 << 32);
            int i9 = AbstractC0902j.f5356b;
            return j7;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i7 + ", end: " + i8 + ']').toString());
    }

    /* renamed from: a0 */
    public static void m2479a0(Outline outline, Path path) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i7 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    /* renamed from: b */
    public static final boolean m2480b(C1424d c1424d, long j7) {
        if (!c1424d.f6079c.f6090n) {
            return false;
        }
        C0433i c0433i = AbstractC0459v.m1606o(c1424d).f2497w.f2397b;
        if (!c0433i.f2394F.f6090n) {
            return false;
        }
        long j8 = c0433i.f9364e;
        long jM1532d0 = c0433i.m1532d0(C1535c.f6902b);
        float fM3660b = C1535c.m3660b(jM1532d0);
        float fM3661c = C1535c.m3661c(jM1532d0);
        float f7 = ((int) (j8 >> 32)) + fM3660b;
        float f8 = ((int) (j8 & 4294967295L)) + fM3661c;
        float fM3660b2 = C1535c.m3660b(j7);
        if (fM3660b > fM3660b2 || fM3660b2 > f7) {
            return false;
        }
        float fM3661c2 = C1535c.m3661c(j7);
        return fM3661c <= fM3661c2 && fM3661c2 <= f8;
    }

    /* renamed from: b0 */
    public static void m2481b0(Drawable drawable, int i7) {
        AbstractC1428b.m3423g(drawable, i7);
    }

    /* renamed from: c */
    public static final int m2482c(long j7) {
        int i7;
        if ((4294967295L & j7) == 0) {
            i7 = 32;
            j7 >>= 32;
        } else {
            i7 = 0;
        }
        if ((WebSocketProtocol.PAYLOAD_SHORT_MAX & j7) == 0) {
            i7 += 16;
            j7 >>= 16;
        }
        if ((255 & j7) == 0) {
            i7 += 8;
            j7 >>= 8;
        }
        if ((15 & j7) == 0) {
            i7 += 4;
            j7 >>= 4;
        }
        if ((1 & j7) != 0) {
            return i7;
        }
        if ((2 & j7) != 0) {
            return i7 + 1;
        }
        if ((4 & j7) != 0) {
            return i7 + 2;
        }
        if ((j7 & 8) != 0) {
            return i7 + 3;
        }
        return -1;
    }

    /* renamed from: c0 */
    public static void m2483c0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1279l3.m3200a(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n3 = ViewOnLongClickListenerC1289n3.f6370m;
        if (viewOnLongClickListenerC1289n3 != null && viewOnLongClickListenerC1289n3.f6372c == view) {
            ViewOnLongClickListenerC1289n3.m3204b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC1289n3(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC1289n3 viewOnLongClickListenerC1289n32 = ViewOnLongClickListenerC1289n3.f6371n;
        if (viewOnLongClickListenerC1289n32 != null && viewOnLongClickListenerC1289n32.f6372c == view) {
            viewOnLongClickListenerC1289n32.m3205a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: d */
    public static float m2484d(float f7, float f8, int i7) {
        return (Math.max(0, i7 - 1) * f8) + f7;
    }

    /* renamed from: d0 */
    public static final void m2485d0(Object obj) {
        if (obj instanceof C1382e) {
            throw ((C1382e) obj).f6600c;
        }
    }

    /* renamed from: e */
    public static float m2486e(float f7, float f8, int i7) {
        return i7 > 0 ? (f8 / 2.0f) + f7 : f7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [m5.t] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* renamed from: e0 */
    public static final SpannableString m2487e0(C0894b c0894b, InterfaceC1585b interfaceC1585b, C0001a c0001a) {
        ArrayList arrayList;
        int i7;
        String str = c0894b.f5334c;
        List list = c0894b.f5337f;
        SpannableString spannableString = new SpannableString(str);
        List list2 = c0894b.f5335d;
        if (list2 != null) {
            int size = list2.size();
            for (int i8 = 0; i8 < size; i8++) {
                C0893a c0893a = (C0893a) list2.get(i8);
                C0900h c0900h = (C0900h) c0893a.f5330a;
                InterfaceC1544f c1540b = c0900h.f5347a;
                int i9 = c0893a.f5331b;
                int i10 = c0893a.f5332c;
                long jMo3670a = c1540b.mo3670a();
                long j7 = c0900h.f5348b;
                C1111k c1111k = c0900h.f5349c;
                long j8 = c0900h.f5353g;
                if (!C1573f.m3729c(jMo3670a, c1540b.mo3670a())) {
                    c1540b = jMo3670a != C1573f.f6961e ? new C1540b(jMo3670a) : C1543e.f6929a;
                }
                long jMo3670a2 = c1540b.mo3670a();
                long j9 = C1573f.f6961e;
                if (jMo3670a2 != j9) {
                    spannableString.setSpan(new ForegroundColorSpan(AbstractC1579l.m3746j(jMo3670a2)), i9, i10, 33);
                }
                long jM3818b = AbstractC1596m.m3818b(j7);
                if (C1597n.m3821a(jM3818b, 4294967296L)) {
                    i7 = 33;
                    spannableString.setSpan(new AbsoluteSizeSpan(AbstractC0000a.m23k0(interfaceC1585b.mo1591o(j7)), false), i9, i10, 33);
                } else if (C1597n.m3821a(jM3818b, 8589934592L)) {
                    i7 = 33;
                    spannableString.setSpan(new RelativeSizeSpan(AbstractC1596m.m3819c(j7)), i9, i10, 33);
                } else {
                    i7 = 33;
                }
                if (c1111k != null) {
                    spannableString.setSpan(new StyleSpan(AbstractC1102b.m2970b(c1111k, 0)), i9, i10, i7);
                }
                if (j8 != j9) {
                    spannableString.setSpan(new BackgroundColorSpan(AbstractC1579l.m3746j(j8)), i9, i10, i7);
                }
            }
        }
        int length = str.length();
        ?? arrayList2 = C1454t.f6719c;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj = list.get(i11);
                C0893a c0893a2 = (C0893a) obj;
                if ((c0893a2.f5330a instanceof AbstractC0905m) && AbstractC0895c.m2567b(0, length, c0893a2.f5331b, c0893a2.f5332c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = arrayList2;
        }
        int size3 = arrayList.size();
        for (int i12 = 0; i12 < size3; i12++) {
            C0893a c0893a3 = (C0893a) arrayList.get(i12);
            AbstractC0905m abstractC0905m = (AbstractC0905m) c0893a3.f5330a;
            int i13 = c0893a3.f5331b;
            int i14 = c0893a3.f5332c;
            if (!(abstractC0905m instanceof AbstractC0905m)) {
                throw new C0277p();
            }
            spannableString.setSpan(new TtsSpan.VerbatimBuilder(null).build(), i13, i14, 33);
        }
        int length2 = str.length();
        if (list != null) {
            arrayList2 = new ArrayList(list.size());
            int size4 = list.size();
            for (int i15 = 0; i15 < size4; i15++) {
                Object obj2 = list.get(i15);
                C0893a c0893a4 = (C0893a) obj2;
                if ((c0893a4.f5330a instanceof AbstractC0904l) && AbstractC0895c.m2567b(0, length2, c0893a4.f5331b, c0893a4.f5332c)) {
                    arrayList2.add(obj2);
                }
            }
        }
        int size5 = arrayList2.size();
        for (int i16 = 0; i16 < size5; i16++) {
            C0893a c0893a5 = (C0893a) arrayList2.get(i16);
            AbstractC0904l abstractC0904l = (AbstractC0904l) c0893a5.f5330a;
            int i17 = c0893a5.f5331b;
            int i18 = c0893a5.f5332c;
            WeakHashMap weakHashMap = (WeakHashMap) c0001a.f9d;
            Object uRLSpan = weakHashMap.get(abstractC0904l);
            if (uRLSpan == null) {
                uRLSpan = new URLSpan((String) null);
                weakHashMap.put(abstractC0904l, uRLSpan);
            }
            spannableString.setSpan((URLSpan) uRLSpan, i17, i18, 33);
        }
        return spannableString;
    }

    /* renamed from: f */
    public static void m2488f(Throwable th, Throwable th2) {
        AbstractC2326h.m5099e("<this>", th);
        AbstractC2326h.m5099e("exception", th2);
        if (th != th2) {
            Integer num = AbstractC2019a.f8012a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC1967a.f7931a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* renamed from: f0 */
    public static final double m2489f0(long j7) {
        return ((j7 >>> 11) * 2048) + (j7 & 2047);
    }

    /* renamed from: g */
    public static void m2490g(StringBuilder sb, Object obj, InterfaceC2210c interfaceC2210c) {
        if (interfaceC2210c != null) {
            sb.append((CharSequence) interfaceC2210c.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    /* renamed from: g0 */
    public static final void m2491g0() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: h */
    public static void m2492h(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                AbstractC1428b.m3424h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                AbstractC1428b.m3424h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                AbstractC1428b.m3425i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h0 */
    public static Drawable m2493h0(Drawable drawable) {
        if (!(drawable instanceof InterfaceC1431e)) {
            return drawable;
        }
        ((AbstractC1432f) ((InterfaceC1431e) drawable)).getClass();
        return null;
    }

    /* renamed from: i */
    public static final int m2494i(int[] iArr, int i7) {
        int length = iArr.length - 1;
        int i8 = 0;
        while (i8 <= length) {
            int i9 = (i8 + length) >>> 1;
            int i10 = iArr[i9];
            if (i7 > i10) {
                i8 = i9 + 1;
            } else {
                if (i7 >= i10) {
                    return i9;
                }
                length = i9 - 1;
            }
        }
        return -(i8 + 1);
    }

    /* renamed from: i0 */
    public static float m2495i0(float f7, float f8, float f9, int i7) {
        return i7 > 0 ? (f9 / 2.0f) + f8 : f7;
    }

    /* renamed from: j */
    public static void m2496j(int i7) {
        C0758d c0758d = new C0758d(2, 36, 1);
        if (2 > i7 || i7 > c0758d.f4818d) {
            throw new IllegalArgumentException("radix " + i7 + " was not in valid range " + new C0758d(2, 36, 1));
        }
    }

    /* renamed from: k */
    public static void m2497k(int i7, int i8, int i9) {
        if (i7 >= 0 && i8 <= i9) {
            if (i7 > i8) {
                throw new IllegalArgumentException(AbstractC0068h.m151k("fromIndex: ", " > toIndex: ", i7, i8));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i7 + ", toIndex: " + i8 + ", size: " + i9);
    }

    /* renamed from: l */
    public static void m2498l(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: m */
    public static int m2499m(int i7, int i8) {
        return AbstractC1351a.m3329e(i7, (Color.alpha(i7) * i8) / 255);
    }

    /* renamed from: n */
    public static Drawable m2500n(Drawable drawable, Drawable drawable2, int i7, int i8) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i7 == -1 && (i7 = drawable2.getIntrinsicWidth()) == -1) {
            i7 = drawable.getIntrinsicWidth();
        }
        if (i8 == -1 && (i8 = drawable2.getIntrinsicHeight()) == -1) {
            i8 = drawable.getIntrinsicHeight();
        }
        if (i7 > drawable.getIntrinsicWidth() || i8 > drawable.getIntrinsicHeight()) {
            float f7 = i7 / i8;
            if (f7 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i8 = (int) (intrinsicWidth / f7);
                i7 = intrinsicWidth;
            } else {
                i8 = drawable.getIntrinsicHeight();
                i7 = (int) (f7 * i8);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i7, i8);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    /* renamed from: o */
    public static ImageView.ScaleType m2501o(int i7) {
        return i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 5 ? i7 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: p */
    public static float[] m2502p(float[] fArr, int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i7, length);
        float[] fArr2 = new float[i7];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* renamed from: q */
    public static boolean m2503q(File file, Resources resources, int i7) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i7);
        } catch (Throwable th) {
            th = th;
            inputStreamOpenRawResource = null;
        }
        try {
            boolean zM2504r = m2504r(file, inputStreamOpenRawResource);
            m2498l(inputStreamOpenRawResource);
            return zM2504r;
        } catch (Throwable th2) {
            th = th2;
            m2498l(inputStreamOpenRawResource);
            throw th;
        }
    }

    /* renamed from: r */
    public static boolean m2504r(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i7 = inputStream.read(bArr);
                        if (i7 == -1) {
                            m2498l(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i7);
                    }
                } catch (IOException e7) {
                    e = e7;
                    fileOutputStream = fileOutputStream2;
                    e.getMessage();
                    m2498l(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    m2498l(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e = e8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static AnimatorSet m2505s(InterfaceC1132f interfaceC1132f, float f7, float f8, float f9) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC1132f, C1129c.f5881a, C1128b.f5879b, new C1131e(f7, f8, f9));
        C1131e revealInfo = interfaceC1132f.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC1132f, (int) f7, (int) f8, revealInfo.f5885c, f9);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    /* renamed from: t */
    public static final C1382e m2506t(Throwable th) {
        AbstractC2326h.m5099e("exception", th);
        return new C1382e(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a A[Catch: NumberFormatException -> 0x00ae, LOOP:3: B:29:0x006c->B:48:0x009a, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ae, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:48:0x009a, B:50:0x00a0, B:56:0x00b5, B:57:0x00b8), top: B:71:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0 A[Catch: NumberFormatException -> 0x00ae, TryCatch #0 {NumberFormatException -> 0x00ae, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:48:0x009a, B:50:0x00a0, B:56:0x00b5, B:57:0x00b8), top: B:71:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5 A[Catch: NumberFormatException -> 0x00ae, TryCatch #0 {NumberFormatException -> 0x00ae, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:48:0x009a, B:50:0x00a0, B:56:0x00b5, B:57:0x00b8), top: B:71:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0099 A[SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p090l2.C1356f[] m2507y(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p048g.AbstractC0836a.m2507y(java.lang.String):l2.f[]");
    }

    /* renamed from: z */
    public static Drawable m2508z(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = drawable.mutate();
            if (mode != null) {
                AbstractC1428b.m3425i(drawable, mode);
            }
        }
        return drawable;
    }

    /* renamed from: C */
    public C1701g mo2509C(int i7, C1701g[] c1701gArr) {
        new C0525f(27);
        int i8 = (i7 & 1) == 0 ? 400 : 700;
        boolean z6 = (i7 & 2) != 0;
        C1701g c1701g = null;
        int i9 = Integer.MAX_VALUE;
        for (C1701g c1701g2 : c1701gArr) {
            int iAbs = (Math.abs(c1701g2.f7322c - i8) * 2) + (c1701g2.f7323d == z6 ? 0 : 1);
            if (c1701g == null || i9 > iAbs) {
                c1701g = c1701g2;
                i9 = iAbs;
            }
        }
        return c1701g;
    }

    /* renamed from: I */
    public abstract InputFilter[] mo2510I(InputFilter[] inputFilterArr);

    /* renamed from: O */
    public abstract boolean mo2511O();

    /* renamed from: X */
    public abstract void mo2512X(boolean z6);

    /* renamed from: Y */
    public abstract void mo2513Y(boolean z6);

    /* renamed from: j0 */
    public abstract TransformationMethod mo2514j0(TransformationMethod transformationMethod);

    /* renamed from: u */
    public abstract Typeface mo2515u(Context context, C1185f c1185f, Resources resources, int i7);

    /* renamed from: v */
    public abstract Typeface mo2516v(Context context, C1701g[] c1701gArr, int i7);

    /* renamed from: w */
    public Typeface mo2517w(Context context, InputStream inputStream) {
        File fileM2467M = m2467M(context);
        if (fileM2467M == null) {
            return null;
        }
        try {
            if (m2504r(fileM2467M, inputStream)) {
                return Typeface.createFromFile(fileM2467M.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2467M.delete();
        }
    }

    /* renamed from: x */
    public Typeface mo2518x(Context context, Resources resources, int i7, String str, int i8) {
        File fileM2467M = m2467M(context);
        if (fileM2467M == null) {
            return null;
        }
        try {
            if (m2503q(fileM2467M, resources, i7)) {
                return Typeface.createFromFile(fileM2467M.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2467M.delete();
        }
    }
}
