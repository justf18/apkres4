package p040f;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import p032e.AbstractC0735a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.g */
/* loaded from: classes.dex */
public final class C0771g {

    /* renamed from: A */
    public final int f4863A;

    /* renamed from: B */
    public final int f4864B;

    /* renamed from: C */
    public final int f4865C;

    /* renamed from: D */
    public final int f4866D;

    /* renamed from: E */
    public final boolean f4867E;

    /* renamed from: F */
    public final HandlerC0767e f4868F;

    /* renamed from: a */
    public final Context f4870a;

    /* renamed from: b */
    public final DialogC0773h f4871b;

    /* renamed from: c */
    public final Window f4872c;

    /* renamed from: d */
    public CharSequence f4873d;

    /* renamed from: e */
    public String f4874e;

    /* renamed from: f */
    public AlertController$RecycleListView f4875f;

    /* renamed from: g */
    public View f4876g;

    /* renamed from: i */
    public Button f4878i;

    /* renamed from: j */
    public CharSequence f4879j;

    /* renamed from: k */
    public Message f4880k;

    /* renamed from: l */
    public Button f4881l;

    /* renamed from: m */
    public CharSequence f4882m;

    /* renamed from: n */
    public Message f4883n;

    /* renamed from: o */
    public Button f4884o;

    /* renamed from: p */
    public CharSequence f4885p;

    /* renamed from: q */
    public Message f4886q;

    /* renamed from: r */
    public NestedScrollView f4887r;

    /* renamed from: t */
    public Drawable f4889t;

    /* renamed from: u */
    public ImageView f4890u;

    /* renamed from: v */
    public TextView f4891v;

    /* renamed from: w */
    public TextView f4892w;

    /* renamed from: x */
    public View f4893x;

    /* renamed from: y */
    public ListAdapter f4894y;

    /* renamed from: h */
    public boolean f4877h = false;

    /* renamed from: s */
    public int f4888s = 0;

    /* renamed from: z */
    public int f4895z = -1;

    /* renamed from: G */
    public final ViewOnClickListenerC0588l f4869G = new ViewOnClickListenerC0588l(1, this);

    public C0771g(Context context, DialogC0773h dialogC0773h, Window window) {
        this.f4870a = context;
        this.f4871b = dialogC0773h;
        this.f4872c = window;
        HandlerC0767e handlerC0767e = new HandlerC0767e();
        handlerC0767e.f4858a = new WeakReference(dialogC0773h);
        this.f4868F = handlerC0767e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0735a.f4716f, R.attr.alertDialogStyle, 0);
        this.f4863A = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f4864B = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f4865C = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f4866D = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f4867E = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC0773h.m2346b().mo2381f(1);
    }

    /* renamed from: a */
    public static boolean m2340a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m2340a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static ViewGroup m2341b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: c */
    public final void m2342c(int i7, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f4868F.obtainMessage(i7, onClickListener) : null;
        if (i7 == -3) {
            this.f4885p = charSequence;
            this.f4886q = messageObtainMessage;
        } else if (i7 == -2) {
            this.f4882m = charSequence;
            this.f4883n = messageObtainMessage;
        } else {
            if (i7 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f4879j = charSequence;
            this.f4880k = messageObtainMessage;
        }
    }
}
