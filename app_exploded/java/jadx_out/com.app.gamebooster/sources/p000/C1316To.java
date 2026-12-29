package p000;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;

/* renamed from: To */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1316To implements InterfaceC13834x81 {

    /* renamed from: a */
    public final /* synthetic */ BlobModule f14994a;

    public C1316To(BlobModule blobModule) {
        this.f14994a = blobModule;
    }

    /* renamed from: a */
    public final WritableMap m7100a(Uri uri) {
        byte[] bytesFromUri;
        String mimeTypeFromUri;
        String nameFromUri;
        double lastModifiedFromUri;
        BlobModule blobModule = this.f14994a;
        bytesFromUri = blobModule.getBytesFromUri(uri);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putString("blobId", blobModule.store(bytesFromUri));
        createMap.putInt("offset", 0);
        createMap.putInt("size", bytesFromUri.length);
        mimeTypeFromUri = blobModule.getMimeTypeFromUri(uri);
        createMap.putString("type", mimeTypeFromUri);
        nameFromUri = blobModule.getNameFromUri(uri);
        createMap.putString("name", nameFromUri);
        lastModifiedFromUri = blobModule.getLastModifiedFromUri(uri);
        createMap.putDouble("lastModified", lastModifiedFromUri);
        return createMap;
    }
}
