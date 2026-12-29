.class public final Lt60;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Ljava/util/List;

.field public final synthetic j:Ljava/util/List;

.field public final synthetic k:Lu60;

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;Lu60;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu60;",
            "Z)V"
        }
    .end annotation

    iput-object p1, p0, Lt60;->i:Ljava/util/List;

    iput-object p2, p0, Lt60;->j:Ljava/util/List;

    iput-object p3, p0, Lt60;->k:Lu60;

    iput-boolean p4, p0, Lt60;->l:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, Lt60;->i:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    iget-object v1, p0, Lt60;->j:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v1

    const/4 v2, 0x2

    new-array v3, v2, [LpQ1;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const/4 v0, 0x1

    aput-object v1, v3, v0

    invoke-static {v3}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object v1

    invoke-static {v1}, LuQ1;->k0(LpQ1;)LU80;

    move-result-object v1

    sget-object v3, Ls60;->i:Ls60;

    invoke-static {v1, v3}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v1

    invoke-static {v1}, LuQ1;->s0(LpQ1;)Ljava/util/Set;

    move-result-object v1

    iget-object v3, p0, Lt60;->k:Lu60;

    iget-object v5, v3, Lu60;->b:Ljava/lang/Object;

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, LZ50;->b()Lkotlin/enums/EnumEntries;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_0
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LZ50;

    invoke-virtual {v8, v1}, LZ50;->d(Ljava/util/Set;)Z

    move-result v9

    invoke-virtual {v8}, LZ50;->a()LY50;

    move-result-object v10

    sget-object v11, Lr60;->a:[I

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v10, v11, v10

    if-eq v10, v0, :cond_5

    if-eq v10, v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v5, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    iget-boolean v10, p0, Lt60;->l:Z

    if-eqz v10, :cond_2

    iget-boolean v10, v3, Lu60;->c:Z

    if-nez v10, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    if-eqz v10, :cond_3

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto :goto_1

    :cond_3
    move v10, v4

    :goto_1
    if-eq v10, v9, :cond_0

    new-instance v11, LwQ;

    invoke-virtual {v8}, LZ50;->c()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v11, v8, v9, v10}, LwQ;-><init>(Ljava/lang/String;ZZ)V

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    :goto_2
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_6
    iput-object v5, v3, Lu60;->b:Ljava/lang/Object;

    iput-boolean v0, v3, Lu60;->c:Z

    return-object v6
.end method
