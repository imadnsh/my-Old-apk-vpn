.class public final Lcom/vungle/ads/internal/network/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/network/b;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/network/b;

    invoke-direct {v0}, Lcom/vungle/ads/internal/network/b;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/network/b;->a:Lcom/vungle/ads/internal/network/b;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.network.FailedTpat"

    const/4 v3, 0x6

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "method"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "headers"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "body"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "retryAttempt"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "retryCount"

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v3}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "tpatKey"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/network/b;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 7

    new-instance v0, LBj0;

    sget-object v1, Lv12;->a:Lv12;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v1, v2}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    const/4 v4, 0x6

    new-array v4, v4, [LyF0;

    sget-object v5, Lcom/vungle/ads/internal/network/e;->a:Lcom/vungle/ads/internal/network/e;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    aput-object v0, v4, v2

    const/4 v0, 0x2

    aput-object v3, v4, v0

    sget-object v0, LEx0;->a:LEx0;

    const/4 v2, 0x3

    aput-object v0, v4, v2

    const/4 v2, 0x4

    aput-object v0, v4, v2

    const/4 v0, 0x5

    aput-object v1, v4, v0

    return-object v4
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/network/b;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v8, v2

    move v10, v3

    move v14, v10

    move v15, v14

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    :goto_0
    if-eqz v8, :cond_0

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v9

    packed-switch v9, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v9}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v9, Lv12;->a:Lv12;

    const/4 v11, 0x5

    invoke-interface {v0, v1, v11, v9, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v10, v10, 0x20

    goto :goto_0

    :pswitch_1
    const/4 v9, 0x4

    invoke-interface {v0, v1, v9}, LkC;->l(LAQ1;I)I

    move-result v15

    or-int/lit8 v10, v10, 0x10

    goto :goto_0

    :pswitch_2
    const/4 v9, 0x3

    invoke-interface {v0, v1, v9}, LkC;->l(LAQ1;I)I

    move-result v14

    or-int/lit8 v10, v10, 0x8

    goto :goto_0

    :pswitch_3
    sget-object v9, Lv12;->a:Lv12;

    const/4 v11, 0x2

    invoke-interface {v0, v1, v11, v9, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v10, v10, 0x4

    goto :goto_0

    :pswitch_4
    new-instance v9, LBj0;

    sget-object v11, Lv12;->a:Lv12;

    const/4 v12, 0x1

    invoke-direct {v9, v11, v11, v12}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-interface {v0, v1, v2, v9, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v10, v10, 0x2

    goto :goto_0

    :pswitch_5
    sget-object v9, Lcom/vungle/ads/internal/network/e;->a:Lcom/vungle/ads/internal/network/e;

    invoke-interface {v0, v1, v3, v9, v7}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v10, v10, 0x1

    goto :goto_0

    :pswitch_6
    move v8, v3

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v9, Lcom/vungle/ads/internal/network/d;

    move-object v11, v7

    check-cast v11, Lcom/vungle/ads/internal/network/g;

    move-object v12, v6

    check-cast v12, Ljava/util/Map;

    move-object v13, v5

    check-cast v13, Ljava/lang/String;

    move-object/from16 v16, v4

    check-cast v16, Ljava/lang/String;

    invoke-direct/range {v9 .. v16}, Lcom/vungle/ads/internal/network/d;-><init>(ILcom/vungle/ads/internal/network/g;Ljava/util/Map;Ljava/lang/String;IILjava/lang/String;)V

    return-object v9

    :pswitch_data_0
    .packed-switch -0x1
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

    sget-object v0, Lcom/vungle/ads/internal/network/b;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/network/d;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/network/b;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/network/d;->a(Lcom/vungle/ads/internal/network/d;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
