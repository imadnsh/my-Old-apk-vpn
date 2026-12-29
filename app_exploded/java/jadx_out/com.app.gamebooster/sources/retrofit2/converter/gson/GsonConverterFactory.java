package retrofit2.converter.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p000.C9696Ti0;
import p000.Rg2;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final C9696Ti0 gson;

    private GsonConverterFactory(C9696Ti0 c9696Ti0) {
        this.gson = c9696Ti0;
    }

    public static GsonConverterFactory create() {
        return create(new C9696Ti0());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.m7076f(Rg2.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.m7076f(Rg2.get(type)));
    }

    public static GsonConverterFactory create(C9696Ti0 c9696Ti0) {
        if (c9696Ti0 != null) {
            return new GsonConverterFactory(c9696Ti0);
        }
        throw new NullPointerException("gson == null");
    }
}
