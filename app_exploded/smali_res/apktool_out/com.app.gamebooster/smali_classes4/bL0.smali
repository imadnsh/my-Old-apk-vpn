.class public final LbL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXj1;


# instance fields
.field public final a:LTs;

.field public final b:LsR0;


# direct methods
.method public constructor <init>(LsA0;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LTs;

    sget-object v1, LU81;->m:LU81;

    new-instance v2, Lmw0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-direct {v0, p1, v1, v2}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    iput-object v0, p0, LbL0;->a:LTs;

    iget-object p1, p1, LsA0;->a:LV02;

    check-cast p1, LyR0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LsR0;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x2

    const/4 v4, 0x3

    invoke-direct {v1, v4, v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    new-instance v2, LMH;

    const/16 v3, 0x12

    invoke-direct {v2, v3}, LMH;-><init>(I)V

    const/4 v3, 0x0

    invoke-direct {v0, p1, v1, v2, v3}, LsR0;-><init>(LyR0;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/jvm/functions/Function1;I)V

    iput-object v0, p0, LbL0;->b:LsR0;

    return-void
.end method


# virtual methods
.method public final a(LRc0;)Z
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LbL0;->a:LTs;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->b:LOw2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    return p1
.end method

.method public final b(LRc0;Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LbL0;->c(LRc0;)LaL0;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final c(LRc0;)LaL0;
    .locals 3

    iget-object v0, p0, LbL0;->a:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->b:LOw2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LxF1;

    invoke-direct {v0, p1}, LxF1;-><init>(LRc0;)V

    new-instance v1, Ln2;

    const/16 v2, 0xd

    invoke-direct {v1, v2, p0, v0}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, p0, LbL0;->b:LsR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LtR0;

    invoke-direct {v2, p1, v1}, LtR0;-><init>(Ljava/lang/Object;Lte0;)V

    invoke-virtual {v0, v2}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, LaL0;

    return-object p1

    :cond_0
    const/4 p1, 0x3

    invoke-static {p1}, LsR0;->a(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final j(LRc0;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "fqName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LbL0;->c(LRc0;)LaL0;

    move-result-object p1

    iget-object p1, p1, LaL0;->l:LqR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    :cond_0
    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LazyJavaPackageFragmentProvider of module "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LbL0;->a:LTs;

    iget-object v1, v1, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->o:Ls11;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
