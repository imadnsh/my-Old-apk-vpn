package p000;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: Rk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1185Rk {

    /* renamed from: a */
    public final long f13311a;

    public C1185Rk(long j) {
        this.f13311a = j;
    }

    /* renamed from: a */
    public static C1185Rk m6471a(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new C1185Rk(Long.parseLong(jsonReader.nextString())) : new C1185Rk(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C1185Rk) && this.f13311a == ((C1185Rk) obj).f13311a;
    }

    public final int hashCode() {
        long j = this.f13311a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return GD0.m2527i(this.f13311a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
