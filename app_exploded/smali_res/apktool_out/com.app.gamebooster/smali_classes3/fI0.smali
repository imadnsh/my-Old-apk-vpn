.class public final LfI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LhI0;


# direct methods
.method public synthetic constructor <init>(LhI0;I)V
    .locals 0

    iput p2, p0, LfI0;->a:I

    iput-object p1, p0, LfI0;->b:LhI0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    iget v0, p0, LfI0;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, LfI0;->b:LhI0;

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/util/EnumMap;

    const-class v3, LXr1;

    invoke-direct {v0, v3}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, LXr1;->values()[LXr1;

    move-result-object v5

    array-length v6, v5

    :goto_0
    if-ge v1, v6, :cond_4

    aget-object v7, v5, v1

    iget-object v8, v7, LXr1;->a:Lo41;

    invoke-virtual {v8}, Lo41;->b()Ljava/lang/String;

    move-result-object v8

    const/16 v9, 0x2f

    const/4 v10, 0x0

    if-eqz v8, :cond_3

    invoke-virtual {v2, v8}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object v8

    invoke-interface {v8}, Ldx;->h()LKU1;

    move-result-object v8

    const/16 v11, 0x30

    if-eqz v8, :cond_2

    iget-object v12, v7, LXr1;->b:Lo41;

    invoke-virtual {v12}, Lo41;->b()Ljava/lang/String;

    move-result-object v12

    if-eqz v12, :cond_1

    invoke-virtual {v2, v12}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object v9

    invoke-interface {v9}, Ldx;->h()LKU1;

    move-result-object v9

    if-eqz v9, :cond_0

    invoke-virtual {v0, v7, v9}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v11}, LhI0;->a(I)V

    throw v10

    :cond_1
    invoke-static {v9}, LhI0;->a(I)V

    throw v10

    :cond_2
    invoke-static {v11}, LhI0;->a(I)V

    throw v10

    :cond_3
    invoke-static {v9}, LhI0;->a(I)V

    throw v10

    :cond_4
    new-instance v1, LgI0;

    invoke-direct {v1, v0, v3, v4}, LgI0;-><init>(Ljava/util/EnumMap;Ljava/util/HashMap;Ljava/util/HashMap;)V

    return-object v1

    :pswitch_0
    invoke-virtual {v2}, LhI0;->l()Lt11;

    move-result-object v0

    sget-object v3, LGZ1;->l:LRc0;

    invoke-virtual {v0, v3}, Lt11;->L(LRc0;)Lck1;

    move-result-object v0

    invoke-virtual {v2}, LhI0;->l()Lt11;

    move-result-object v3

    sget-object v4, LGZ1;->n:LRc0;

    invoke-virtual {v3, v4}, Lt11;->L(LRc0;)Lck1;

    move-result-object v3

    invoke-virtual {v2}, LhI0;->l()Lt11;

    move-result-object v4

    sget-object v5, LGZ1;->o:LRc0;

    invoke-virtual {v4, v5}, Lt11;->L(LRc0;)Lck1;

    move-result-object v4

    invoke-virtual {v2}, LhI0;->l()Lt11;

    move-result-object v2

    sget-object v5, LGZ1;->m:LRc0;

    invoke-virtual {v2, v5}, Lt11;->L(LRc0;)Lck1;

    move-result-object v2

    const/4 v5, 0x4

    new-array v5, v5, [Lck1;

    aput-object v0, v5, v1

    const/4 v0, 0x1

    aput-object v3, v5, v0

    const/4 v0, 0x2

    aput-object v4, v5, v0

    const/4 v0, 0x3

    aput-object v2, v5, v0

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
