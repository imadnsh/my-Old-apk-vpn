.class public final Lcom/marsounjan/icmp4a/d;
.super Lcq0;
.source "SourceFile"


# instance fields
.field public final e:I

.field public final f:[B

.field public final g:Lpq0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcq0;-><init>()V

    const/16 v0, 0x38

    iput v0, p0, Lcom/marsounjan/icmp4a/d;->e:I

    const/16 v1, 0x240

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    add-int/lit8 v0, v0, 0x8

    new-array v0, v0, [B

    iput-object v0, p0, Lcom/marsounjan/icmp4a/d;->f:[B

    new-instance v0, Lpq0;

    invoke-direct {v0}, Lpq0;-><init>()V

    iput-object v0, p0, Lcom/marsounjan/icmp4a/d;->g:Lpq0;

    return-void
.end method


# virtual methods
.method public final a()[B
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/d;->f:[B

    return-object v0
.end method

.method public final b()I
    .locals 1

    iget v0, p0, Lcom/marsounjan/icmp4a/d;->e:I

    return v0
.end method

.method public final c(SS)Ljava/lang/Object;
    .locals 1

    new-instance v0, Leq0;

    invoke-direct {v0, p1, p2}, Leq0;-><init>(SS)V

    return-object v0
.end method

.method public final d()Lqh2;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/d;->g:Lpq0;

    return-object v0
.end method

.method public final e(Ljava/lang/Object;)Z
    .locals 2

    check-cast p1, Lnq0;

    const-string v0, "response"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lhq0;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    check-cast p1, Lhq0;

    iget-short p1, p1, Lhq0;->g:S

    iget-short v0, p0, Lcq0;->c:S

    if-ne p1, v0, :cond_0

    goto :goto_3

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    instance-of v0, p1, Lgq0;

    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    instance-of v0, p1, Lmq0;

    :goto_0
    if-eqz v0, :cond_3

    move v0, v1

    goto :goto_1

    :cond_3
    instance-of v0, p1, Lkq0;

    :goto_1
    if-eqz v0, :cond_4

    move p1, v1

    goto :goto_2

    :cond_4
    instance-of p1, p1, Liq0;

    :goto_2
    if-eqz p1, :cond_5

    :goto_3
    return v1

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final g(IJLjava/lang/Object;)LCg2;
    .locals 3

    check-cast p4, Lnq0;

    instance-of v0, p4, Lhq0;

    if-eqz v0, :cond_0

    new-instance v0, LBp0;

    check-cast p4, Lhq0;

    iget-short p4, p4, Lhq0;->g:S

    const v1, 0xffff

    and-int/2addr p4, v1

    invoke-direct {v0, p4, p1, p2, p3}, LBp0;-><init>(IIJ)V

    return-object v0

    :cond_0
    instance-of p1, p4, Lgq0;

    if-eqz p1, :cond_2

    new-instance p1, Lxp0;

    move-object p2, p4

    check-cast p2, Lgq0;

    iget-object p2, p2, Lgq0;->g:Lfq0;

    if-eqz p2, :cond_1

    iget-object p2, p2, Lfq0;->b:Ljava/lang/String;

    goto :goto_0

    :cond_1
    const-string p2, "Destination Unreachable"

    :goto_0
    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_2
    instance-of p1, p4, Liq0;

    const-wide p2, 0xffffffffL

    if-eqz p1, :cond_3

    new-instance p1, Lxp0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Packet too big. MTU: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v1, p4

    check-cast v1, Liq0;

    iget v1, v1, Liq0;->g:I

    int-to-long v1, v1

    and-long/2addr p2, v1

    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_3
    instance-of p1, p4, Lmq0;

    if-eqz p1, :cond_5

    new-instance p1, Lxp0;

    move-object p2, p4

    check-cast p2, Lmq0;

    iget-object p2, p2, Lmq0;->g:Llq0;

    if-eqz p2, :cond_4

    iget-object p2, p2, Llq0;->b:Ljava/lang/String;

    goto :goto_1

    :cond_4
    const-string p2, "Time exceeded"

    :goto_1
    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_5
    instance-of p1, p4, Lkq0;

    if-eqz p1, :cond_7

    new-instance p1, Lxp0;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    move-object v1, p4

    check-cast v1, Lkq0;

    iget-object v2, v1, Lkq0;->g:Ljq0;

    if-eqz v2, :cond_6

    iget-object v2, v2, Ljq0;->b:Ljava/lang/String;

    goto :goto_2

    :cond_6
    const-string v2, "Parameter Problem"

    :goto_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " at "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, v1, Lkq0;->h:I

    int-to-long v1, v1

    and-long/2addr p2, v1

    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
