package p087l;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.sekolah.cbt.R;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.o3 */
/* loaded from: classes.dex */
public final class C1294o3 {

    /* renamed from: a */
    public final Context f6382a;

    /* renamed from: b */
    public final View f6383b;

    /* renamed from: c */
    public final TextView f6384c;

    /* renamed from: d */
    public final WindowManager.LayoutParams f6385d;

    /* renamed from: e */
    public final Rect f6386e;

    /* renamed from: f */
    public final int[] f6387f;

    /* renamed from: g */
    public final int[] f6388g;

    public C1294o3(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f6385d = layoutParams;
        this.f6386e = new Rect();
        this.f6387f = new int[2];
        this.f6388g = new int[2];
        this.f6382a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f6383b = viewInflate;
        this.f6384c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(C1294o3.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
