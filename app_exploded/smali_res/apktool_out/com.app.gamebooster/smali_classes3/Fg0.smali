.class public abstract LFg0;
.super LbZ0;
.source "SourceFile"


# static fields
.field public static final synthetic d:[LqF0;


# instance fields
.field public final b:LO;

.field public final c:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LFg0;

    const-string v2, "allDescriptors"

    const-string v3, "getAllDescriptors()Ljava/util/List;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LFg0;->d:[LqF0;

    return-void
.end method

.method public constructor <init>(LyR0;LO;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LFg0;->b:LO;

    new-instance p2, Li2;

    const/16 v0, 0xe

    invoke-direct {p2, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LvR0;

    invoke-direct {v0, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, p0, LFg0;->c:LvR0;

    return-void
.end method


# virtual methods
.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 3

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LFg0;->d:[LqF0;

    const/4 v0, 0x0

    aget-object p2, p2, v0

    iget-object v0, p0, LFg0;->c:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    goto :goto_1

    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, LxW1;

    invoke-direct {v0}, LxW1;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lzt1;

    if-eqz v2, :cond_1

    move-object v2, v1

    check-cast v2, Lzt1;

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, LxW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    move-object p1, v0

    :goto_1
    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 3

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LFg0;->d:[LqF0;

    const/4 v0, 0x0

    aget-object p2, p2, v0

    iget-object v0, p0, LFg0;->c:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    goto :goto_1

    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, LxW1;

    invoke-direct {v0}, LxW1;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, LAU1;

    if-eqz v2, :cond_1

    move-object v2, v1

    check-cast v2, LAU1;

    invoke-virtual {v2}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, LxW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    move-object p1, v0

    :goto_1
    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LyR;->n:LyR;

    iget p2, p2, LyR;->b:I

    invoke-virtual {p1, p2}, LyR;->a(I)Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    sget-object p1, LFg0;->d:[LqF0;

    const/4 p2, 0x0

    aget-object p1, p1, p2

    iget-object p2, p0, LFg0;->c:LvR0;

    invoke-static {p2, p1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public abstract h()Ljava/util/List;
.end method
