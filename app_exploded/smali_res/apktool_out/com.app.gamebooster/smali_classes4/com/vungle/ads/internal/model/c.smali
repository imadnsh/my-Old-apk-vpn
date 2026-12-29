.class public final Lcom/vungle/ads/internal/model/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/c;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/c;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/c;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/c;->a:Lcom/vungle/ads/internal/model/c;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.AdPayload"

    const/4 v3, 0x7

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "ads"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "config"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "expiryWindowStart"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "mraidFiles"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "incentivizedTextSettings"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "assetsFullyDownloaded"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "indexFilePath"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/c;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 10

    new-instance v0, LUh;

    sget-object v1, Lcom/vungle/ads/internal/model/u;->a:Lcom/vungle/ads/internal/model/u;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LUh;-><init>(LyF0;I)V

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/model/z1;->a:Lcom/vungle/ads/internal/model/z1;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v3, LQT0;->a:LQT0;

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    new-instance v4, LwF;

    const-class v5, Ljava/util/concurrent/ConcurrentHashMap;

    sget-object v6, LIF1;->a:LJF1;

    invoke-virtual {v6, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lv12;->a:Lv12;

    const/4 v7, 0x2

    new-array v8, v7, [LyF0;

    aput-object v6, v8, v2

    const/4 v9, 0x1

    aput-object v6, v8, v9

    invoke-direct {v4, v5, v8}, LwF;-><init>(LXD0;[LyF0;)V

    new-instance v5, LBj0;

    invoke-direct {v5, v6, v6, v9}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-static {v6}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v6

    const/4 v8, 0x7

    new-array v8, v8, [LyF0;

    aput-object v0, v8, v2

    aput-object v1, v8, v9

    aput-object v3, v8, v7

    const/4 v0, 0x3

    aput-object v4, v8, v0

    const/4 v0, 0x4

    aput-object v5, v8, v0

    sget-object v0, Lsp;->a:Lsp;

    const/4 v1, 0x5

    aput-object v0, v8, v1

    const/4 v0, 0x6

    aput-object v6, v8, v0

    return-object v8
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/c;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v10, v2

    move v12, v3

    move/from16 v18, v12

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    :goto_0
    if-eqz v10, :cond_0

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v11

    const/4 v13, 0x2

    packed-switch v11, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v11}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v11, Lv12;->a:Lv12;

    const/4 v13, 0x6

    invoke-interface {v0, v1, v13, v11, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v12, v12, 0x40

    goto :goto_0

    :pswitch_1
    const/4 v11, 0x5

    invoke-interface {v0, v1, v11}, LkC;->D(LAQ1;I)Z

    move-result v18

    or-int/lit8 v12, v12, 0x20

    goto :goto_0

    :pswitch_2
    new-instance v11, LBj0;

    sget-object v13, Lv12;->a:Lv12;

    invoke-direct {v11, v13, v13, v2}, LBj0;-><init>(LyF0;LyF0;I)V

    const/4 v13, 0x4

    invoke-interface {v0, v1, v13, v11, v5}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v12, v12, 0x10

    goto :goto_0

    :pswitch_3
    new-instance v11, LwF;

    sget-object v14, LIF1;->a:LJF1;

    const-class v15, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v14, v15}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    new-array v13, v13, [LyF0;

    sget-object v15, Lv12;->a:Lv12;

    aput-object v15, v13, v3

    aput-object v15, v13, v2

    invoke-direct {v11, v14, v13}, LwF;-><init>(LXD0;[LyF0;)V

    const/4 v13, 0x3

    invoke-interface {v0, v1, v13, v11, v6}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v12, v12, 0x8

    goto :goto_0

    :pswitch_4
    sget-object v11, LQT0;->a:LQT0;

    invoke-interface {v0, v1, v13, v11, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v12, v12, 0x4

    goto :goto_0

    :pswitch_5
    sget-object v11, Lcom/vungle/ads/internal/model/z1;->a:Lcom/vungle/ads/internal/model/z1;

    invoke-interface {v0, v1, v2, v11, v8}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    or-int/lit8 v12, v12, 0x2

    goto :goto_0

    :pswitch_6
    new-instance v11, LUh;

    sget-object v13, Lcom/vungle/ads/internal/model/u;->a:Lcom/vungle/ads/internal/model/u;

    invoke-direct {v11, v13, v3}, LUh;-><init>(LyF0;I)V

    invoke-interface {v0, v1, v3, v11, v9}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    or-int/lit8 v12, v12, 0x1

    goto :goto_0

    :pswitch_7
    move v10, v3

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v11, Lcom/vungle/ads/internal/model/m0;

    move-object v13, v9

    check-cast v13, Ljava/util/List;

    move-object v14, v8

    check-cast v14, Lcom/vungle/ads/internal/model/j3;

    move-object v15, v7

    check-cast v15, Ljava/lang/Long;

    move-object/from16 v16, v6

    check-cast v16, Ljava/util/concurrent/ConcurrentHashMap;

    move-object/from16 v17, v5

    check-cast v17, Ljava/util/Map;

    move-object/from16 v19, v4

    check-cast v19, Ljava/lang/String;

    invoke-direct/range {v11 .. v19}, Lcom/vungle/ads/internal/model/m0;-><init>(ILjava/util/List;Lcom/vungle/ads/internal/model/j3;Ljava/lang/Long;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/Map;ZLjava/lang/String;)V

    return-object v11

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/c;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/m0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/c;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
