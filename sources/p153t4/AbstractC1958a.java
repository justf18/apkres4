package p153t4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import androidx.activity.C0062b;
import com.sekolah.cbt.R;
import p121p1.AbstractC1593j;
import p165v2.AbstractC2029a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.a */
/* loaded from: classes.dex */
public abstract class AbstractC1958a {

    /* renamed from: a */
    public final TimeInterpolator f7908a;

    /* renamed from: b */
    public final View f7909b;

    /* renamed from: c */
    public final int f7910c;

    /* renamed from: d */
    public final int f7911d;

    /* renamed from: e */
    public final int f7912e;

    /* renamed from: f */
    public C0062b f7913f;

    public AbstractC1958a(View view) {
        this.f7909b = view;
        Context context = view.getContext();
        this.f7908a = AbstractC1593j.m3772f0(context, R.attr.motionEasingStandardDecelerateInterpolator, AbstractC2029a.m4597b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f7910c = AbstractC1593j.m3771e0(context, R.attr.motionDurationMedium2, 300);
        this.f7911d = AbstractC1593j.m3771e0(context, R.attr.motionDurationShort3, 150);
        this.f7912e = AbstractC1593j.m3771e0(context, R.attr.motionDurationShort2, 100);
    }
}
