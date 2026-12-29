.class public final LGE0;
.super LfF0;
.source "SourceFile"

# interfaces
.implements LEE0;


# instance fields
.field public final p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, LfF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 p3, 0x16

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LGE0;->p:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LrE0;Lzt1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, LfF0;-><init>(LrE0;Lzt1;)V

    .line 2
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 v0, 0x16

    invoke-direct {p2, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LGE0;->p:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getSetter()LCE0;
    .locals 1

    .line 1
    iget-object v0, p0, LGE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFE0;

    return-object v0
.end method

.method public final getSetter()LDE0;
    .locals 1

    .line 2
    iget-object v0, p0, LGE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFE0;

    return-object v0
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LGE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFE0;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
