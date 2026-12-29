package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import java.io.IOException;
import java.io.Reader;
import okhttp3.ResponseBody;
import p000.AbstractC12607pf2;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.EnumC12510p12;
import p000.EnumC13193tC0;
import retrofit2.Converter;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final AbstractC12607pf2 adapter;
    private final C9696Ti0 gson;

    public GsonResponseBodyConverter(C9696Ti0 c9696Ti0, AbstractC12607pf2 abstractC12607pf2) {
        this.gson = c9696Ti0;
        this.adapter = abstractC12607pf2;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        C9696Ti0 c9696Ti0 = this.gson;
        Reader charStream = responseBody.charStream();
        c9696Ti0.getClass();
        C12541pC0 c12541pC0 = new C12541pC0(charStream);
        c12541pC0.setStrictness(EnumC12510p12.f54529b);
        try {
            T t = (T) this.adapter.read(c12541pC0);
            if (c12541pC0.peek() == EnumC13193tC0.f57616j) {
                return t;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
