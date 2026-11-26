package p087l;

import android.database.DataSetObserver;
import androidx.appcompat.widget.ActivityChooserView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.p */
/* loaded from: classes.dex */
public final class C1295p extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ int f6389a;

    /* renamed from: b */
    public final /* synthetic */ ActivityChooserView f6390b;

    public /* synthetic */ C1295p(ActivityChooserView activityChooserView, int i7) {
        this.f6389a = i7;
        this.f6390b = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f6389a) {
            case 0:
                super.onChanged();
                this.f6390b.f298c.notifyDataSetChanged();
                return;
            default:
                super.onChanged();
                this.f6390b.f298c.getClass();
                throw null;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.f6389a) {
            case 0:
                super.onInvalidated();
                this.f6390b.f298c.notifyDataSetInvalidated();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
