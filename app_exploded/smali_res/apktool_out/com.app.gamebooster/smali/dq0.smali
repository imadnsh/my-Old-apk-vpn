.class public final Ldq0;
.super Lqh2;
.source "SourceFile"


# instance fields
.field public final d:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LTp0;->d:Lv10;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    const/16 v2, 0x10

    if-ge v1, v2, :cond_0

    move v1, v2

    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LTp0;

    iget-byte v3, v3, LTp0;->a:B

    new-instance v4, Lvh2;

    invoke-direct {v4, v3}, Lvh2;-><init>(B)V

    invoke-interface {v2, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iput-object v2, p0, Ldq0;->d:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final E(LMp0;Ljava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 2

    iget-object p2, p1, LMp0;->d:Ljava/nio/ByteBuffer;

    iget-byte v0, p1, LMp0;->b:B

    iget-byte p1, p1, LMp0;->a:B

    sget-object v1, Lbq0;->b:Lbq0;

    if-nez p1, :cond_1

    if-nez v0, :cond_0

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result p1

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result p2

    new-instance v0, LVp0;

    invoke-direct {v0, p2, p1}, LVp0;-><init>(SS)V

    return-object v0

    :cond_0
    new-instance p1, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Echo message must always have code 0 but was "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const/4 v1, 0x3

    if-ne p1, v1, :cond_2

    new-instance p1, LUp0;

    new-instance p2, Lvh2;

    invoke-direct {p2, v0}, Lvh2;-><init>(B)V

    iget-object v0, p0, Ldq0;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LTp0;

    invoke-direct {p1, p2}, LUp0;-><init>(LTp0;)V

    return-object p1

    :cond_2
    const/4 v0, 0x4

    if-ne p1, v0, :cond_3

    sget-object p1, LYp0;->k:LYp0;

    return-object p1

    :cond_3
    const/4 v1, 0x5

    if-ne p1, v1, :cond_4

    new-array p1, v0, [B

    invoke-virtual {p2, p1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    new-instance p2, LXp0;

    invoke-static {p1}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type java.net.Inet4Address"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/net/Inet4Address;

    invoke-direct {p2, p1}, LXp0;-><init>(Ljava/net/Inet4Address;)V

    return-object p2

    :cond_4
    const/16 v0, 0xb

    if-ne p1, v0, :cond_5

    sget-object p1, LZp0;->k:LZp0;

    return-object p1

    :cond_5
    const/16 v0, 0xc

    if-ne p1, v0, :cond_6

    new-instance p1, LWp0;

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->get()B

    move-result p2

    invoke-direct {p1, p2}, LWp0;-><init>(B)V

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

    check-cast p1, LSp0;

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "buffer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "datagram"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LSp0;->m:Lbq0;

    iget-byte v0, v0, Lbq0;->a:B

    iget-short v1, p1, LSp0;->l:S

    iget-short p1, p1, LSp0;->k:S

    invoke-static {p2, v0, v1, p1, p3}, Lqh2;->m0([BBSS[B)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method
