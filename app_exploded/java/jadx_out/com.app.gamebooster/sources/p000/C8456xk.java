package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: xk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8456xk implements ObjectEncoder {

    /* renamed from: a */
    public static final C8456xk f60557a = new C8456xk();

    /* renamed from: b */
    public static final FieldDescriptor f60558b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("storageMetrics"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f60558b, ((C8884Eh0) obj).f3563a);
    }
}
