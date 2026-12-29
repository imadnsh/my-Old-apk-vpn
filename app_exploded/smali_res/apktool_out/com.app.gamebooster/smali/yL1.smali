.class public final LyL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LxL1;

.field public c:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LxL1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyL1;->a:Ljava/lang/String;

    iput-object p2, p0, LyL1;->b:LxL1;

    return-void
.end method


# virtual methods
.method public final c(LHN0;LEL1;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycle"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LyL1;->c:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LyL1;->c:Z

    invoke-virtual {p1, p0}, LHN0;->a(LWN0;)V

    iget-object p1, p0, LyL1;->b:LxL1;

    iget-object p1, p1, LxL1;->a:LsN;

    iget-object p1, p1, LsN;->f:Ljava/lang/Object;

    check-cast p1, LYA;

    iget-object v0, p0, LyL1;->a:Ljava/lang/String;

    invoke-virtual {p2, v0, p1}, LEL1;->c(Ljava/lang/String;LDL1;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached to lifecycleOwner"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final close()V
    .locals 0

    return-void
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 1

    sget-object v0, LEN0;->ON_DESTROY:LEN0;

    if-ne p2, v0, :cond_0

    const/4 p2, 0x0

    iput-boolean p2, p0, LyL1;->c:Z

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    :cond_0
    return-void
.end method
