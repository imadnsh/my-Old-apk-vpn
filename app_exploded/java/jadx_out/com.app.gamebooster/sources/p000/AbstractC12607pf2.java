package p000;

import com.google.gson.JsonIOException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: pf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12607pf2 {
    public final Object fromJson(Reader reader) throws IOException {
        return read(new C12541pC0(reader));
    }

    public final Object fromJsonTree(PB0 pb0) {
        try {
            return read(new CC0(pb0));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final AbstractC12607pf2 nullSafe() {
        return new C9588Ri0(this, 2);
    }

    public abstract Object read(C12541pC0 c12541pC0);

    public final void toJson(Writer writer, Object obj) throws IOException {
        write(new HC0(writer), obj);
    }

    public final PB0 toJsonTree(Object obj) {
        try {
            EC0 ec0 = new EC0();
            write(ec0, obj);
            return ec0.m1837i0();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public abstract void write(HC0 hc0, Object obj);

    public final Object fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }
}
