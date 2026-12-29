package retrofit2.converter.gson;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import p000.AbstractC12607pf2;
import p000.C9696Ti0;
import p000.HC0;
import retrofit2.Converter;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName(Constants.ENCODING);
    private final AbstractC12607pf2 adapter;
    private final C9696Ti0 gson;

    public GsonRequestBodyConverter(C9696Ti0 c9696Ti0, AbstractC12607pf2 abstractC12607pf2) {
        this.gson = c9696Ti0;
        this.adapter = abstractC12607pf2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ RequestBody convert(Object obj) throws IOException {
        return convert((GsonRequestBodyConverter<T>) obj);
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        Buffer buffer = new Buffer();
        HC0 m7079i = this.gson.m7079i(new OutputStreamWriter(buffer.outputStream(), UTF_8));
        this.adapter.write(m7079i, t);
        m7079i.close();
        return RequestBody.create(MEDIA_TYPE, buffer.readByteString());
    }
}
