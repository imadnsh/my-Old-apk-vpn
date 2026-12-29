.class public final LWa2;
.super Lz;
.source "SourceFile"


# instance fields
.field public final e:LVa2;


# direct methods
.method public constructor <init>(LOa2;)V
    .locals 5

    const/16 v0, 0x8

    invoke-direct {p0, v0, p1}, Lz;-><init>(ILy;)V

    iget-object v0, p1, LOa2;->d:Ljava/lang/Integer;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, LOa2;->d:Ljava/lang/Integer;

    :cond_0
    iget-object v0, p1, LOa2;->d:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    new-instance p1, LPa2;

    iget-object v0, p0, LE;->b:LC;

    iget-object v1, p0, Lz;->d:Lx;

    invoke-direct {p1, v0, v1}, LVa2;-><init>(LC;Ljava/util/function/Supplier;)V

    iput-object p1, p0, LWa2;->e:LVa2;

    return-void

    :cond_1
    new-instance v0, LUa2;

    iget-object v1, p0, LE;->b:LC;

    iget-object v2, p0, Lz;->d:Lx;

    iget-object v3, p1, LOa2;->e:Ljava/lang/Long;

    if-nez v3, :cond_2

    const-wide v3, 0xffffffffL

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p1, LOa2;->e:Ljava/lang/Long;

    :cond_2
    iget-object p1, p1, LOa2;->e:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0, v1, v2, p1}, LUa2;-><init>(LC;Lx;Ljava/lang/Long;)V

    iput-object v0, p0, LWa2;->e:LVa2;

    return-void

    :cond_3
    new-instance p1, LQa2;

    iget-object v0, p0, LE;->b:LC;

    iget-object v1, p0, Lz;->d:Lx;

    invoke-direct {p1, v0, v1}, LVa2;-><init>(LC;Ljava/util/function/Supplier;)V

    iput-object p1, p0, LWa2;->e:LVa2;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 5

    iget-object v0, p0, LWa2;->e:LVa2;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LVa2;->a(Ljava/time/Instant;)Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v3

    invoke-virtual {p0, v1, v2, v3, v4}, Lol2;->b(JJ)Ljava/util/UUID;

    move-result-object v0

    return-object v0
.end method
