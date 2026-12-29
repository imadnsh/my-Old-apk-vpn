.class public final LkB0;
.super LdB0;
.source "SourceFile"


# instance fields
.field public final e:LiP1;

.field public final synthetic f:LnB0;


# direct methods
.method public constructor <init>(LnB0;LiP1;)V
    .locals 0

    iput-object p1, p0, LkB0;->f:LnB0;

    invoke-direct {p0}, LzR0;-><init>()V

    iput-object p2, p0, LkB0;->e:LiP1;

    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, LkB0;->f:LnB0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LnB0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LUA;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, LK8;->C0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_0
    iget-object v1, p0, LkB0;->e:LiP1;

    check-cast v1, LhP1;

    invoke-virtual {v1, p1, v0}, LhP1;->g(Ljava/lang/Object;Ljava/lang/Object;)I

    return-void
.end method
