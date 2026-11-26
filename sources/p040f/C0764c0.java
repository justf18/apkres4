package p040f;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.c0 */
/* loaded from: classes.dex */
public class C0764c0 {

    /* renamed from: b */
    public static final Class[] f4832b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f4833c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f4834d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f4835e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f4836f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f4837g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C1673t f4838h = new C1673t(0);

    /* renamed from: a */
    public final Object[] f4839a = new Object[2];

    /* renamed from: a */
    public AppCompatAutoCompleteTextView mo2063a(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: b */
    public AppCompatButton mo2064b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: c */
    public AppCompatCheckBox mo2065c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: d */
    public AppCompatRadioButton mo2066d(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: e */
    public AppCompatTextView mo2067e(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: f */
    public final View m2337f(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String strConcat;
        C1673t c1673t = f4838h;
        Constructor constructor = (Constructor) c1673t.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f4832b);
            c1673t.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f4839a);
    }
}
