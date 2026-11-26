package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.widget.ContentLoadingProgressBar;
import p177x2.RunnableC2137d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: e */
    public static final /* synthetic */ int f1319e = 0;

    /* renamed from: c */
    public final RunnableC2137d f1320c;

    /* renamed from: d */
    public final RunnableC2137d f1321d;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f1320c);
        removeCallbacks(this.f1321d);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1320c);
        removeCallbacks(this.f1321d);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [x2.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [x2.d] */
    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i7 = 0;
        this.f1320c = new Runnable(this) { // from class: x2.d

            /* renamed from: d */
            public final /* synthetic */ ContentLoadingProgressBar f8704d;

            {
                this.f8704d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i8 = i7;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f8704d;
                switch (i8) {
                    case 0:
                        int i9 = ContentLoadingProgressBar.f1319e;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i10 = ContentLoadingProgressBar.f1319e;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
        final int i8 = 1;
        this.f1321d = new Runnable(this) { // from class: x2.d

            /* renamed from: d */
            public final /* synthetic */ ContentLoadingProgressBar f8704d;

            {
                this.f8704d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i82 = i8;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f8704d;
                switch (i82) {
                    case 0:
                        int i9 = ContentLoadingProgressBar.f1319e;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i10 = ContentLoadingProgressBar.f1319e;
                        contentLoadingProgressBar.getClass();
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
    }
}
