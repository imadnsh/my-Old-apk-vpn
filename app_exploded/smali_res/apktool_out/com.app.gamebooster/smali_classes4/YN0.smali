.class public final LYN0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LFN0;

.field public b:LPN0;


# virtual methods
.method public final a(LXN0;LEN0;)V
    .locals 3

    invoke-virtual {p2}, LEN0;->a()LFN0;

    move-result-object v0

    iget-object v1, p0, LYN0;->a:LFN0;

    const-string v2, "state1"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-gez v2, :cond_0

    move-object v1, v0

    :cond_0
    iput-object v1, p0, LYN0;->a:LFN0;

    iget-object v1, p0, LYN0;->b:LPN0;

    invoke-interface {v1, p1, p2}, LPN0;->onStateChanged(LXN0;LEN0;)V

    iput-object v0, p0, LYN0;->a:LFN0;

    return-void
.end method
