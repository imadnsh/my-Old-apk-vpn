.class public final Lpq0;
.super Lqh2;
.source "SourceFile"


# instance fields
.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>()V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lfq0;->d:Lv10;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    const/16 v3, 0x10

    if-ge v2, v3, :cond_0

    move v2, v3

    :cond_0
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lfq0;

    iget-byte v5, v5, Lfq0;->a:B

    new-instance v6, Lvh2;

    invoke-direct {v6, v5}, Lvh2;-><init>(B)V

    invoke-interface {v4, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iput-object v4, p0, Lpq0;->d:Ljava/util/LinkedHashMap;

    sget-object v0, Llq0;->d:Lv10;

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    if-ge v2, v3, :cond_2

    move v2, v3

    :cond_2
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Llq0;

    iget-byte v5, v5, Llq0;->a:B

    new-instance v6, Lvh2;

    invoke-direct {v6, v5}, Lvh2;-><init>(B)V

    invoke-interface {v4, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    iput-object v4, p0, Lpq0;->e:Ljava/util/LinkedHashMap;

    sget-object v0, Ljq0;->d:Lv10;

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    if-ge v1, v3, :cond_4

    goto :goto_2

    :cond_4
    move v3, v1

    :goto_2
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljq0;

    iget-byte v3, v3, Ljq0;->a:B

    new-instance v4, Lvh2;

    invoke-direct {v4, v3}, Lvh2;-><init>(B)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_5
    iput-object v1, p0, Lpq0;->f:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final E(LMp0;Ljava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 3

    iget-object p2, p1, LMp0;->d:Ljava/nio/ByteBuffer;

    iget-byte v0, p1, LMp0;->b:B

    iget-byte p1, p1, LMp0;->a:B

    sget-object v1, Loq0;->b:Loq0;

    const/16 v1, -0x7f

    const-string v2, "Echo message must always have code 0 but was "

    if-ne p1, v1, :cond_1

    if-nez v0, :cond_0

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result p1

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result p2

    new-instance v0, Lhq0;

    invoke-direct {v0, p2, p1}, Lhq0;-><init>(SS)V

    return-object v0

    :cond_0
    new-instance p1, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const/4 v1, 0x1

    if-ne p1, v1, :cond_2

    new-instance p1, Lgq0;

    new-instance p2, Lvh2;

    invoke-direct {p2, v0}, Lvh2;-><init>(B)V

    iget-object v0, p0, Lpq0;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lfq0;

    invoke-direct {p1, p2}, Lgq0;-><init>(Lfq0;)V

    return-object p1

    :cond_2
    const/4 v1, 0x2

    if-ne p1, v1, :cond_4

    if-nez v0, :cond_3

    new-instance p1, Liq0;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p2

    invoke-direct {p1, p2}, Liq0;-><init>(I)V

    return-object p1

    :cond_3
    new-instance p1, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const/4 v1, 0x3

    if-ne p1, v1, :cond_5

    new-instance p1, Lmq0;

    new-instance p2, Lvh2;

    invoke-direct {p2, v0}, Lvh2;-><init>(B)V

    iget-object v0, p0, Lpq0;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Llq0;

    invoke-direct {p1, p2}, Lmq0;-><init>(Llq0;)V

    return-object p1

    :cond_5
    const/4 v1, 0x4

    if-ne p1, v1, :cond_6

    new-instance p1, Lkq0;

    new-instance v1, Lvh2;

    invoke-direct {v1, v0}, Lvh2;-><init>(B)V

    iget-object v0, p0, Lpq0;->f:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljq0;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p2

    invoke-direct {p1, v0, p2}, Lkq0;-><init>(Ljq0;I)V

    return-object p1

    :cond_6
    new-instance p2, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unknown response type received: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final n0(Ljava/lang/Object;[B[B)Ljava/nio/ByteBuffer;
    .locals 2

    check-cast p1, Leq0;

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "buffer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "datagram"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, Leq0;->i:Loq0;

    iget-byte v0, v0, Loq0;->a:B

    iget-short v1, p1, Leq0;->h:S

    iget-short p1, p1, Leq0;->g:S

    invoke-static {p2, v0, v1, p1, p3}, Lqh2;->m0([BBSS[B)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method
