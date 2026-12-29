.class public abstract Lcq0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:[B

.field public final b:Lv42;

.field public c:S

.field public final d:S


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "abcdefghijklmnopqrstuvwxyz"

    sget-object v1, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    const-string v1, "this as java.lang.String).getBytes(charset)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcq0;->a:[B

    new-instance v0, Lma;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcq0;->b:Lv42;

    sget-object v0, Lcy1;->a:LL1;

    invoke-virtual {v0}, LL1;->b()I

    move-result v0

    int-to-short v0, v0

    iput-short v0, p0, Lcq0;->d:S

    return-void
.end method


# virtual methods
.method public abstract a()[B
.end method

.method public abstract b()I
.end method

.method public abstract c(SS)Ljava/lang/Object;
.end method

.method public abstract d()Lqh2;
.end method

.method public abstract e(Ljava/lang/Object;)Z
.end method

.method public final f()Ljava/nio/ByteBuffer;
    .locals 4

    invoke-virtual {p0}, Lcq0;->d()Lqh2;

    move-result-object v0

    iget-short v1, p0, Lcq0;->c:S

    add-int/lit8 v1, v1, 0x1

    int-to-short v1, v1

    iput-short v1, p0, Lcq0;->c:S

    iget-short v2, p0, Lcq0;->d:S

    invoke-virtual {p0, v1, v2}, Lcq0;->c(SS)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p0}, Lcq0;->a()[B

    move-result-object v2

    iget-object v3, p0, Lcq0;->b:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-virtual {v0, v1, v2, v3}, Lqh2;->n0(Ljava/lang/Object;[B[B)Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public abstract g(IJLjava/lang/Object;)LCg2;
.end method

.method public final h(Ljava/nio/ByteBuffer;IJ)LCg2;
    .locals 7

    invoke-virtual {p0}, Lcq0;->d()Lqh2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    const/16 v2, 0x8

    if-lt v1, v2, :cond_2

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v1

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v3

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v4

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v5

    const/4 v6, 0x4

    invoke-static {v5, v6, v6}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    new-instance v6, LMp0;

    invoke-direct {v6, v1, v3, v4, v5}, LMp0;-><init>(BBSLjava/nio/ByteBuffer;)V

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result p1

    sub-int/2addr p1, v2

    invoke-static {v1, v2, p1}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    invoke-virtual {v0, v6, p1}, Lqh2;->E(LMp0;Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcq0;->e(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p0, p2, p3, p4, p1}, Lcq0;->g(IJLjava/lang/Object;)LCg2;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1

    :cond_2
    new-instance p2, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Incoming message doesn\'t match minimal length requirements. Length: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p1, 0x7d

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
