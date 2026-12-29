package p000;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.image.ImageLoaderModule;

/* renamed from: ur0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AsyncTaskC13456ur0 extends GuardedAsyncTask {

    /* renamed from: a */
    public final /* synthetic */ Promise f58679a;

    /* renamed from: b */
    public final /* synthetic */ ImageLoaderModule f58680b;

    /* renamed from: c */
    public final /* synthetic */ ReadableArray f58681c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTaskC13456ur0(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f58679a = promise;
        this.f58680b = imageLoaderModule;
        this.f58681c = readableArray;
        AbstractC10379bz0.m10862n(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.GuardedAsyncTask
    public final void doInBackgroundGuarded(Object[] objArr) {
        C13945xr0 imagePipeline;
        AbstractC10379bz0.m10865q((Void[]) objArr, "params");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        imagePipeline = this.f58680b.getImagePipeline();
        ReadableArray readableArray = this.f58681c;
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            String string = readableArray.getString(i);
            if (string != null && string.length() != 0) {
                Uri parse = Uri.parse(string);
                imagePipeline.getClass();
                if (parse == null ? false : imagePipeline.f60694f.mo8974b(new C7647m(parse, 26))) {
                    readableMapBuilder.put(string, "memory");
                } else if (imagePipeline.m35883b(parse, EnumC9012Gr0.f5309a) || imagePipeline.m35883b(parse, EnumC9012Gr0.f5310b) || imagePipeline.m35883b(parse, EnumC9012Gr0.f5311c)) {
                    readableMapBuilder.put(string, "disk");
                }
            }
        }
        this.f58679a.resolve(createMap);
    }
}
