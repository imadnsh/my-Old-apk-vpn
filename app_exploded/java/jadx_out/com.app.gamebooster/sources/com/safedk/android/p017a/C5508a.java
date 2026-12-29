package com.safedk.android.p017a;

import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.p017a.AbstractC5514g;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.safedk.android.a.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5508a extends AbstractC5514g {

    /* renamed from: a */
    FileUploadManager.C5551a f38567a;

    public C5508a(String str, String str2, int i, FileUploadManager.C5551a c5551a) {
        super(str, str2, i);
        this.f38567a = c5551a;
        this.f38591d = "AwsS3UploadFile";
        Logger.m26788d(this.f38591d, "AwsS3UploadFile object created, File path=", str, ", hash=", str2, ", params =", c5551a.toString());
    }

    @Override // com.safedk.android.p017a.AbstractC5514g
    /* renamed from: a */
    public AbstractC5514g.a mo25153a() throws IOException {
        if (this.f38593j == null) {
            Logger.m26788d(this.f38591d, "File to upload is null");
            return null;
        }
        String str = this.f38567a.m25509f() + "/";
        Logger.m26788d(this.f38591d, "About to upload File to ", str, ", prefix=", this.f38567a.m25507d(), ",File path: ", this.f38593j);
        C5511d c5511d = new C5511d("POST", str, Constants.ENCODING, this.f38592i, new HashMap());
        File file = new File(this.f38593j);
        if (!file.exists()) {
            Logger.m26788d(this.f38591d, "File file to upload not found ", this.f38593j);
            return null;
        }
        c5511d.m25164a("key", this.f38567a.m25507d() + "/" + this.f38594k + BrandSafetyUtils.f38767a);
        c5511d.m25164a("AWSAccessKeyId", this.f38567a.m25503a());
        c5511d.m25164a("acl", this.f38567a.m25510g());
        c5511d.m25164a("Content-Type", this.f38567a.m25515l());
        c5511d.m25164a("policy", this.f38567a.m25505b());
        c5511d.m25164a(InAppPurchaseMetaData.KEY_SIGNATURE, this.f38567a.m25506c());
        c5511d.m25164a("x-amz-server-side-encryption", this.f38567a.m25513j());
        c5511d.m25164a("X-Amz-Credential", this.f38567a.m25514k());
        c5511d.m25164a("X-Amz-Algorithm", this.f38567a.m25511h());
        c5511d.m25164a("X-Amz-Date", this.f38567a.m25512i());
        c5511d.m25163a("file", file, true);
        c5511d.m25161a();
        String str2 = this.f38567a.m25509f() + "/" + this.f38567a.m25507d() + "/" + this.f38594k + BrandSafetyUtils.f38767a;
        Logger.m26788d(this.f38591d, "File uploaded successfully to AWS");
        return new AbstractC5514g.a(str2, c5511d.m25165b(), this.f38594k);
    }
}
