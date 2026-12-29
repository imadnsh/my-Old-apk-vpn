.class public Lcom/speedchecker/android/sdk/Public/Model/IgnoreMaxLongAdapter;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Ljava/lang/Long;
    .locals 2

    .line 2
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_0

    .line 3
    invoke-virtual {p1}, LpC0;->nextNull()V

    const-wide/16 v0, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, LpC0;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/IgnoreMaxLongAdapter;->read(LpC0;)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Ljava/lang/Long;)V
    .locals 2

    if-eqz p2, :cond_1

    const-wide/32 v0, 0x7fffffff

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-wide v0, 0x7fffffffffffffffL

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, LHC0;->H(J)V

    return-void

    .line 4
    :cond_1
    :goto_0
    invoke-virtual {p1}, LHC0;->i()LHC0;

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Long;

    invoke-virtual {p0, p1, p2}, Lcom/speedchecker/android/sdk/Public/Model/IgnoreMaxLongAdapter;->write(LHC0;Ljava/lang/Long;)V

    return-void
.end method
