.class public LfF0;
.super LxF0;
.source "SourceFile"

# interfaces
.implements LcF0;


# instance fields
.field public final n:Ljava/lang/Object;

.field public final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, LxF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, LdF0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LdF0;-><init>(LfF0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LfF0;->n:Ljava/lang/Object;

    .line 6
    new-instance p2, LdF0;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LdF0;-><init>(LfF0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LfF0;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LrE0;Lzt1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, LxF0;-><init>(LrE0;Lzt1;)V

    .line 2
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, LdF0;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LdF0;-><init>(LfF0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LfF0;->n:Ljava/lang/Object;

    .line 3
    new-instance p2, LdF0;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LdF0;-><init>(LfF0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LfF0;->o:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LfF0;->n:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeF0;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final getDelegate()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LfF0;->o:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final getGetter()LaF0;
    .locals 1

    .line 1
    iget-object v0, p0, LfF0;->n:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeF0;

    return-object v0
.end method

.method public final getGetter()LbF0;
    .locals 1

    .line 2
    iget-object v0, p0, LfF0;->n:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeF0;

    return-object v0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LfF0;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final w()LuF0;
    .locals 1

    iget-object v0, p0, LfF0;->n:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeF0;

    return-object v0
.end method
