.class public final LF02;
.super LbZ0;
.source "SourceFile"


# static fields
.field public static final synthetic f:[LqF0;


# instance fields
.field public final b:LXR;

.field public final c:Z

.field public final d:LvR0;

.field public final e:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LF02;

    const-string v2, "functions"

    const-string v3, "getFunctions()Ljava/util/List;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "properties"

    const-string v5, "getProperties()Ljava/util/List;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LF02;->f:[LqF0;

    return-void
.end method

.method public constructor <init>(LyR0;LXR;Z)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LF02;->b:LXR;

    iput-boolean p3, p0, LF02;->c:Z

    sget-object p2, Lmx;->a:Lmx;

    new-instance p2, LE02;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LE02;-><init>(LF02;I)V

    new-instance p3, LvR0;

    invoke-direct {p3, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, LF02;->d:LvR0;

    new-instance p2, LE02;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LE02;-><init>(LF02;I)V

    new-instance p3, LvR0;

    invoke-direct {p3, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, p0, LF02;->e:LvR0;

    return-void
.end method


# virtual methods
.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 3

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LF02;->f:[LqF0;

    const/4 v0, 0x1

    aget-object p2, p2, v0

    iget-object v0, p0, LF02;->e:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, LxW1;

    invoke-direct {v0}, LxW1;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lzt1;

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1}, LxW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 3

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LF02;->f:[LqF0;

    const/4 v0, 0x0

    aget-object p2, p2, v0

    iget-object v0, p0, LF02;->d:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, LxW1;

    invoke-direct {v0}, LxW1;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LAU1;

    invoke-virtual {v2}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1}, LxW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 1

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    sget-object p2, LF02;->f:[LqF0;

    aget-object p1, p2, p1

    iget-object v0, p0, LF02;->d:LvR0;

    invoke-static {v0, p1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    const/4 v0, 0x1

    aget-object p2, p2, v0

    iget-object v0, p0, LF02;->e:LvR0;

    invoke-static {v0, p2}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2, p1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "location"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method
