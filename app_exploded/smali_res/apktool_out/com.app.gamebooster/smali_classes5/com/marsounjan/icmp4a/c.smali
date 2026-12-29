.class public final Lcom/marsounjan/icmp4a/c;
.super Lcq0;
.source "SourceFile"


# instance fields
.field public final e:I

.field public final f:[B

.field public final g:Ldq0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcq0;-><init>()V

    const/16 v0, 0x38

    iput v0, p0, Lcom/marsounjan/icmp4a/c;->e:I

    const/16 v1, 0x240

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    add-int/lit8 v0, v0, 0x8

    new-array v0, v0, [B

    iput-object v0, p0, Lcom/marsounjan/icmp4a/c;->f:[B

    new-instance v0, Ldq0;

    invoke-direct {v0}, Ldq0;-><init>()V

    iput-object v0, p0, Lcom/marsounjan/icmp4a/c;->g:Ldq0;

    return-void
.end method


# virtual methods
.method public final a()[B
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/c;->f:[B

    return-object v0
.end method

.method public final b()I
    .locals 1

    iget v0, p0, Lcom/marsounjan/icmp4a/c;->e:I

    return v0
.end method

.method public final c(SS)Ljava/lang/Object;
    .locals 1

    new-instance v0, LSp0;

    invoke-direct {v0, p1, p2}, LSp0;-><init>(SS)V

    return-object v0
.end method

.method public final d()Lqh2;
    .locals 1

    iget-object v0, p0, Lcom/marsounjan/icmp4a/c;->g:Ldq0;

    return-object v0
.end method

.method public final e(Ljava/lang/Object;)Z
    .locals 2

    check-cast p1, Laq0;

    const-string v0, "response"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LVp0;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    check-cast p1, LVp0;

    iget-short p1, p1, LVp0;->k:S

    iget-short v0, p0, Lcq0;->c:S

    if-ne p1, v0, :cond_5

    goto :goto_3

    :cond_0
    instance-of v0, p1, LUp0;

    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    instance-of v0, p1, LYp0;

    :goto_0
    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    instance-of v0, p1, LZp0;

    :goto_1
    if-eqz v0, :cond_3

    move v0, v1

    goto :goto_2

    :cond_3
    instance-of v0, p1, LWp0;

    :goto_2
    if-eqz v0, :cond_4

    :goto_3
    return v1

    :cond_4
    instance-of p1, p1, LXp0;

    if-eqz p1, :cond_6

    :cond_5
    const/4 p1, 0x0

    return p1

    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final g(IJLjava/lang/Object;)LCg2;
    .locals 2

    check-cast p4, Laq0;

    instance-of v0, p4, LVp0;

    if-eqz v0, :cond_0

    new-instance v0, LBp0;

    check-cast p4, LVp0;

    iget-short p4, p4, LVp0;->k:S

    const v1, 0xffff

    and-int/2addr p4, v1

    invoke-direct {v0, p4, p1, p2, p3}, LBp0;-><init>(IIJ)V

    return-object v0

    :cond_0
    instance-of p1, p4, LUp0;

    if-eqz p1, :cond_2

    new-instance p1, Lxp0;

    move-object p2, p4

    check-cast p2, LUp0;

    iget-object p2, p2, LUp0;->k:LTp0;

    if-eqz p2, :cond_1

    iget-object p2, p2, LTp0;->b:Ljava/lang/String;

    goto :goto_0

    :cond_1
    const-string p2, "Destination Unreachable"

    :goto_0
    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_2
    instance-of p1, p4, LYp0;

    if-eqz p1, :cond_3

    new-instance p1, Lxp0;

    const-string p2, "Source Quench"

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_3
    instance-of p1, p4, LZp0;

    if-eqz p1, :cond_4

    new-instance p1, Lxp0;

    const-string p2, "Transport Time Exceeded"

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_4
    instance-of p1, p4, LWp0;

    if-eqz p1, :cond_5

    new-instance p1, Lxp0;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Parameter Problem at index "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object p3, p4

    check-cast p3, LWp0;

    iget-byte p3, p3, LWp0;->k:B

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_5
    instance-of p1, p4, LXp0;

    if-eqz p1, :cond_6

    new-instance p1, Lxp0;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Redirected to "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object p3, p4

    check-cast p3, LXp0;

    iget-object p3, p3, LXp0;->k:Ljava/net/Inet4Address;

    invoke-virtual {p3}, Ljava/net/Inet4Address;->getHostAddress()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast p4, Lwp0;

    invoke-direct {p1, p2, p4}, Lxp0;-><init>(Ljava/lang/String;Lwp0;)V

    return-object p1

    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
