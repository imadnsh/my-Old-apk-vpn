.class public final LKE0;
.super LkF0;
.source "SourceFile"

# interfaces
.implements LIE0;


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

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LkF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 p3, 0x17

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LKE0;->p:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LrE0;Lzt1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2}, LkF0;-><init>(LrE0;Lzt1;)V

    .line 4
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 v0, 0x17

    invoke-direct {p2, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LKE0;->p:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LKE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJE0;

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final getSetter()LCE0;
    .locals 1

    .line 1
    iget-object v0, p0, LKE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJE0;

    return-object v0
.end method

.method public final getSetter()LHE0;
    .locals 1

    .line 2
    iget-object v0, p0, LKE0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJE0;

    return-object v0
.end method
