package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3085d;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;

/* renamed from: Hf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9042Hf0 extends AbstractC0133C1 {
    private final AbstractC3086e defaultInstance;
    protected AbstractC3086e instance;

    public AbstractC9042Hf0(AbstractC3086e abstractC3086e) {
        this.defaultInstance = abstractC3086e;
        if (abstractC3086e.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = abstractC3086e.newMutableInstance();
    }

    public final void copyOnWrite() {
        if (this.instance.isMutable()) {
            return;
        }
        copyOnWriteInternal();
    }

    public void copyOnWriteInternal() {
        AbstractC3086e newMutableInstance = this.defaultInstance.newMutableInstance();
        C9991Yu1.f18909c.m8728b(newMutableInstance).mo16759b(newMutableInstance, this.instance);
        this.instance = newMutableInstance;
    }

    public final boolean isInitialized() {
        return AbstractC3086e.isInitialized(this.instance, false);
    }

    public final AbstractC3086e build() {
        AbstractC3086e buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw AbstractC0133C1.newUninitializedMessageException(buildPartial);
    }

    @Override // p000.YZ0
    public AbstractC3086e buildPartial() {
        if (!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    /* renamed from: clear, reason: merged with bridge method [inline-methods] */
    public final AbstractC9042Hf0 m36429clear() {
        if (this.defaultInstance.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = this.defaultInstance.newMutableInstance();
        return this;
    }

    @Override // p000.InterfaceC10220b01
    public AbstractC3086e getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    @Override // p000.AbstractC0133C1
    public AbstractC9042Hf0 internalMergeFrom(AbstractC3086e abstractC3086e) {
        return mergeFrom(abstractC3086e);
    }

    /* renamed from: clone, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC9042Hf0 m36432clone() {
        AbstractC9042Hf0 newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public AbstractC9042Hf0 mergeFrom(AbstractC3086e abstractC3086e) {
        if (getDefaultInstanceForType().equals(abstractC3086e)) {
            return this;
        }
        copyOnWrite();
        AbstractC3086e abstractC3086e2 = this.instance;
        C9991Yu1.f18909c.m8728b(abstractC3086e2).mo16759b(abstractC3086e2, abstractC3086e);
        return this;
    }

    @Override // p000.AbstractC0133C1
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC9042Hf0 m36435mergeFrom(byte[] bArr, int i, int i2, W40 w40) throws InvalidProtocolBufferException {
        copyOnWrite();
        try {
            C9991Yu1.f18909c.m8728b(this.instance).mo16767j(this.instance, bArr, i, i + i2, new C1114Qh(w40));
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m16648g();
        }
    }

    @Override // p000.AbstractC0133C1
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC9042Hf0 m36434mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return m36435mergeFrom(bArr, i, i2, W40.m7826a());
    }

    @Override // p000.AbstractC0133C1
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public AbstractC9042Hf0 m36433mergeFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
        copyOnWrite();
        try {
            InterfaceC12399oM1 m8728b = C9991Yu1.f18909c.m8728b(this.instance);
            AbstractC3086e abstractC3086e = this.instance;
            C3085d c3085d = abstractC6466dz.f43721b;
            if (c3085d == null) {
                c3085d = new C3085d(abstractC6466dz);
            }
            m8728b.mo16763f(abstractC3086e, c3085d, w40);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }
}
