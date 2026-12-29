package p000;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* renamed from: TE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1279TE implements InterfaceC1216SE, InterfaceC1343UE {

    /* renamed from: a */
    public final /* synthetic */ int f14588a = 0;

    /* renamed from: b */
    public ClipData f14589b;

    /* renamed from: c */
    public int f14590c;

    /* renamed from: d */
    public int f14591d;

    /* renamed from: e */
    public Uri f14592e;

    /* renamed from: f */
    public Bundle f14593f;

    public /* synthetic */ C1279TE() {
    }

    @Override // p000.InterfaceC1216SE
    /* renamed from: a */
    public void mo5150a(Uri uri) {
        this.f14592e = uri;
    }

    @Override // p000.InterfaceC1216SE
    public C1406VE build() {
        return new C1406VE(new C1279TE(this));
    }

    @Override // p000.InterfaceC1216SE
    /* renamed from: f */
    public void mo5154f(int i) {
        this.f14591d = i;
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: g */
    public ContentInfo mo6918g() {
        return null;
    }

    @Override // p000.InterfaceC1343UE
    public int getSource() {
        return this.f14590c;
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: h */
    public ClipData mo6919h() {
        return this.f14589b;
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: j */
    public int mo6920j() {
        return this.f14591d;
    }

    @Override // p000.InterfaceC1216SE
    public void setExtras(Bundle bundle) {
        this.f14593f = bundle;
    }

    public String toString() {
        String str;
        switch (this.f14588a) {
            case 1:
                Uri uri = this.f14592e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f14589b.getDescription());
                sb.append(", source=");
                int i = this.f14590c;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.f14591d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return AbstractC0804Lz.m4595l(this.f14593f != null ? ", hasExtras" : "", "}", sb);
            default:
                return super.toString();
        }
    }

    public C1279TE(C1279TE c1279te) {
        ClipData clipData = c1279te.f14589b;
        clipData.getClass();
        this.f14589b = clipData;
        int i = c1279te.f14590c;
        AbstractC12776qh2.m33652o(i, 0, 5, "source");
        this.f14590c = i;
        int i2 = c1279te.f14591d;
        if ((i2 & 1) == i2) {
            this.f14591d = i2;
            this.f14592e = c1279te.f14592e;
            this.f14593f = c1279te.f14593f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
