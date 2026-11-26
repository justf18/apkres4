package androidx.compose.p008ui.platform;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import p086k6.C1203b;
import p087l.ViewOnClickListenerC1325v2;
import p093l5.C1386i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.a3 */
/* loaded from: classes.dex */
public final class C0108a3 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ int f726a = 0;

    /* renamed from: b */
    public final /* synthetic */ Object f727b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0108a3(C1203b c1203b, Handler handler) {
        super(handler);
        this.f727b = c1203b;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f726a) {
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z6, Uri uri) {
        switch (this.f726a) {
            case 0:
                ((C1203b) this.f727b).mo3103i(C1386i.f6605a);
                break;
            default:
                super.onChange(z6, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0108a3(ViewOnClickListenerC1325v2 viewOnClickListenerC1325v2) {
        super(new Handler());
        this.f727b = viewOnClickListenerC1325v2;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z6) {
        Cursor cursor;
        switch (this.f726a) {
            case 1:
                ViewOnClickListenerC1325v2 viewOnClickListenerC1325v2 = (ViewOnClickListenerC1325v2) this.f727b;
                if (viewOnClickListenerC1325v2.f9041d && (cursor = viewOnClickListenerC1325v2.f9042e) != null && !cursor.isClosed()) {
                    viewOnClickListenerC1325v2.f9040c = viewOnClickListenerC1325v2.f9042e.requery();
                    break;
                }
                break;
            default:
                super.onChange(z6);
                break;
        }
    }
}
