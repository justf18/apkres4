package p138r4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import androidx.recyclerview.widget.C0385p;
import com.google.android.material.appbar.MaterialToolbar;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC1769e0 {

    /* renamed from: a */
    public static final int[] f7620a = {R.attr.colorPrimary};

    /* renamed from: b */
    public static final int[] f7621b = {R.attr.colorPrimaryVariant};

    /* renamed from: c */
    public static final C0385p f7622c = new C0385p(3);

    /* renamed from: d */
    public static final /* synthetic */ int f7623d = 0;

    /* renamed from: a */
    public static void m4080a(float f7, float[] fArr) {
        if (f7 <= 0.5f) {
            fArr[0] = 1.0f - (f7 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f7 * 2.0f) - 1.0f;
        }
    }

    /* renamed from: b */
    public static Rect m4081b(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i7 = iArr[0];
        int i8 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i9 = i7 - iArr2[0];
        int i10 = i8 - iArr2[1];
        return new Rect(i9, i10, view2.getWidth() + i9, view2.getHeight() + i10);
    }

    /* renamed from: c */
    public static void m4082c(Context context, AttributeSet attributeSet, int i7, int i8) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8272h0, i7, i8);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z6) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m4084e(context, f7621b, "Theme.MaterialComponents");
            }
        }
        m4084e(context, f7620a, "Theme.AppCompat");
    }

    /* renamed from: d */
    public static void m4083d(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i8, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8272h0, i7, i8);
        boolean z6 = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i7, i8);
            for (int i9 : iArr2) {
                if (typedArrayObtainStyledAttributes2.getResourceId(i9, -1) == -1) {
                    typedArrayObtainStyledAttributes2.recycle();
                    break;
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
            z6 = true;
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z6 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z6) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    public static void m4084e(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i7 = 0; i7 < iArr.length; i7++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i7)) {
                typedArrayObtainStyledAttributes.recycle();
                throw new IllegalArgumentException(AbstractC2233g0.m4895b("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public static void m4085f(View view, InterfaceC1775h0 interfaceC1775h0) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4300f = AbstractC1893i0.m4300f(view);
        int paddingTop = view.getPaddingTop();
        int iM4299e = AbstractC1893i0.m4299e(view);
        int paddingBottom = view.getPaddingBottom();
        C1777i0 c1777i0 = new C1777i0();
        c1777i0.f7634a = iM4300f;
        c1777i0.f7635b = paddingTop;
        c1777i0.f7636c = iM4299e;
        c1777i0.f7637d = paddingBottom;
        AbstractC1909n0.m4358u(view, new C0170o2(24, interfaceC1775h0, c1777i0));
        if (AbstractC1900k0.m4315b(view)) {
            AbstractC1903l0.m4323c(view);
        } else {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1773g0());
        }
    }

    /* renamed from: g */
    public static float m4086g(Context context, int i7) {
        return TypedValue.applyDimension(1, i7, context.getResources().getDisplayMetrics());
    }

    /* renamed from: h */
    public static ActionMenuView m4087h(Toolbar toolbar) {
        for (int i7 = 0; i7 < toolbar.getChildCount(); i7++) {
            View childAt = toolbar.getChildAt(i7);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static ViewGroup m4088i(View view) {
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    /* renamed from: j */
    public static ImageButton m4089j(Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i7 = 0; i7 < toolbar.getChildCount(); i7++) {
            View childAt = toolbar.getChildAt(i7);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public static ArrayList m4090k(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < materialToolbar.getChildCount(); i7++) {
            View childAt = materialToolbar.getChildAt(i7);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static boolean m4091l(View view) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(view) == 1;
    }

    /* renamed from: m */
    public static TypedArray m4092m(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i8, int... iArr2) {
        m4082c(context, attributeSet, i7, i8);
        m4083d(context, attributeSet, iArr, i7, i8, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i7, i8);
    }

    /* renamed from: n */
    public static C0241u m4093n(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i8, int... iArr2) {
        m4082c(context, attributeSet, i7, i8);
        m4083d(context, attributeSet, iArr, i7, i8, iArr2);
        return new C0241u(context, context.obtainStyledAttributes(attributeSet, iArr, i7, i8));
    }

    /* renamed from: o */
    public static PorterDuff.Mode m4094o(int i7, PorterDuff.Mode mode) {
        if (i7 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i7 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i7 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i7) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
