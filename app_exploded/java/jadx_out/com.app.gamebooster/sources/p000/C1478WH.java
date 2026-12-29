package p000;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;

/* renamed from: WH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1478WH extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ int f16830a = 0;

    /* renamed from: b */
    public final /* synthetic */ Object f16831b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478WH(C6554fI c6554fI) {
        super(new Handler());
        this.f16831b = c6554fI;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f16830a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        switch (this.f16830a) {
            case 0:
                ViewOnClickListenerC10883f32 viewOnClickListenerC10883f32 = (ViewOnClickListenerC10883f32) this.f16831b;
                if (viewOnClickListenerC10883f32.f18443b && (cursor = viewOnClickListenerC10883f32.f18444c) != null && !cursor.isClosed()) {
                    viewOnClickListenerC10883f32.f18442a = viewOnClickListenerC10883f32.f18444c.requery();
                    break;
                }
                break;
            case 1:
                ((C6554fI) this.f16831b).onContentChanged();
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478WH(C7496jr c7496jr, Handler handler) {
        super(handler);
        this.f16831b = c7496jr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478WH(ViewOnClickListenerC10883f32 viewOnClickListenerC10883f32) {
        super(new Handler());
        this.f16831b = viewOnClickListenerC10883f32;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.f16830a) {
            case 2:
                ((C7496jr) this.f16831b).mo30060l(Ti2.f14964a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
