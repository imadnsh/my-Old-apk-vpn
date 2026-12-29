.class public final Lsz;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# instance fields
.field public final synthetic a:I

.field public final b:LiV1;


# direct methods
.method public synthetic constructor <init>(LiV1;I)V
    .locals 0

    iput p2, p0, Lsz;->a:I

    iput-object p1, p0, Lsz;->b:LiV1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(LTi0;LRg2;)Lpf2;
    .locals 12

    iget v3, p0, Lsz;->a:I

    iget-object v4, p0, Lsz;->b:LiV1;

    const-class v5, Ljava/lang/Object;

    const/4 v6, 0x0

    const/4 v7, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-virtual {p2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v3

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v8

    const-class v9, Ljava/util/Map;

    invoke-virtual {v9, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v10

    if-nez v10, :cond_0

    goto/16 :goto_3

    :cond_0
    const-class v6, Ljava/util/Properties;

    const/4 v10, 0x2

    const/4 v11, 0x1

    if-ne v3, v6, :cond_1

    new-array v3, v10, [Ljava/lang/reflect/Type;

    const-class v5, Ljava/lang/String;

    aput-object v5, v3, v7

    aput-object v5, v3, v11

    goto :goto_0

    :cond_1
    instance-of v6, v3, Ljava/lang/reflect/WildcardType;

    if-eqz v6, :cond_2

    check-cast v3, Ljava/lang/reflect/WildcardType;

    invoke-interface {v3}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v3

    aget-object v3, v3, v7

    :cond_2
    invoke-virtual {v9, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    invoke-static {v6}, La61;->u(Z)V

    invoke-static {v3, v8, v9}, LK8;->G(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object v6

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    invoke-static {v3, v8, v6, v9}, LK8;->g0(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/HashMap;)Ljava/lang/reflect/Type;

    move-result-object v3

    instance-of v6, v3, Ljava/lang/reflect/ParameterizedType;

    if-eqz v6, :cond_3

    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v3

    goto :goto_0

    :cond_3
    new-array v3, v10, [Ljava/lang/reflect/Type;

    aput-object v5, v3, v7

    aput-object v5, v3, v11

    :goto_0
    aget-object v5, v3, v7

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eq v5, v6, :cond_5

    const-class v6, Ljava/lang/Boolean;

    if-ne v5, v6, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v5}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v5

    invoke-virtual {p1, v5}, LTi0;->f(LRg2;)Lpf2;

    move-result-object v5

    goto :goto_2

    :cond_5
    :goto_1
    sget-object v5, LXf2;->c:LQf2;

    :goto_2
    aget-object v6, v3, v11

    invoke-static {v6}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v6

    invoke-virtual {p1, v6}, LTi0;->f(LRg2;)Lpf2;

    move-result-object v6

    move v8, v7

    invoke-virtual {v4, p2}, LiV1;->h(LRg2;)LPc1;

    move-result-object v7

    new-instance v0, LZV0;

    move-object v4, v3

    aget-object v3, v4, v8

    aget-object v4, v4, v11

    move-object v1, v5

    move-object v5, v4

    move-object v4, v1

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v7}, LZV0;-><init>(Lsz;LTi0;Ljava/lang/reflect/Type;Lpf2;Ljava/lang/reflect/Type;Lpf2;LPc1;)V

    move-object v6, v0

    :goto_3
    return-object v6

    :pswitch_0
    move v8, v7

    invoke-virtual {p2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v1

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v3

    const-class v7, Ljava/util/Collection;

    invoke-virtual {v7, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v9

    if-nez v9, :cond_6

    goto :goto_4

    :cond_6
    instance-of v6, v1, Ljava/lang/reflect/WildcardType;

    if-eqz v6, :cond_7

    check-cast v1, Ljava/lang/reflect/WildcardType;

    invoke-interface {v1}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v1

    aget-object v1, v1, v8

    :cond_7
    invoke-virtual {v7, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    invoke-static {v6}, La61;->u(Z)V

    invoke-static {v1, v3, v7}, LK8;->G(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object v6

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    invoke-static {v1, v3, v6, v7}, LK8;->g0(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/HashMap;)Ljava/lang/reflect/Type;

    move-result-object v1

    instance-of v3, v1, Ljava/lang/reflect/ParameterizedType;

    if-eqz v3, :cond_8

    check-cast v1, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v1}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v1

    aget-object v5, v1, v8

    :cond_8
    invoke-static {v5}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v1

    invoke-virtual {p1, v1}, LTi0;->f(LRg2;)Lpf2;

    move-result-object v1

    invoke-virtual {v4, p2}, LiV1;->h(LRg2;)LPc1;

    move-result-object v0

    new-instance v6, Lrz;

    invoke-direct {v6, p1, v5, v1, v0}, Lrz;-><init>(LTi0;Ljava/lang/reflect/Type;Lpf2;LPc1;)V

    :goto_4
    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
