.class public final Lcom/vungle/ads/internal/model/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/s1;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/s1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/s1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/s1;->a:Lcom/vungle/ads/internal/model/s1;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.CommonRequestBody.RequestParam"

    const/16 v3, 0x8

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "placements"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_size"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "mediation_name"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_start_time"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "app_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "placement_reference_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "user"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "csb"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/s1;->b:LGp1;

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

    sget-object v1, Lv12;->a:Lv12;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LUh;-><init>(LyF0;I)V

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v3, Lcom/vungle/ads/internal/model/w0;->a:Lcom/vungle/ads/internal/model/w0;

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v4

    sget-object v5, LQT0;->a:LQT0;

    invoke-static {v5}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v5

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v6

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v7

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v8, Lcom/vungle/ads/internal/model/f1;->a:Lcom/vungle/ads/internal/model/f1;

    invoke-static {v8}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v8

    const/16 v9, 0x8

    new-array v9, v9, [LyF0;

    aput-object v0, v9, v2

    const/4 v0, 0x1

    aput-object v3, v9, v0

    const/4 v0, 0x2

    aput-object v4, v9, v0

    const/4 v0, 0x3

    aput-object v5, v9, v0

    const/4 v0, 0x4

    aput-object v6, v9, v0

    const/4 v0, 0x5

    aput-object v7, v9, v0

    const/4 v0, 0x6

    aput-object v1, v9, v0

    const/4 v0, 0x7

    aput-object v8, v9, v0

    return-object v9
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/s1;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v12, v2

    move v14, v3

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    :goto_0
    if-eqz v12, :cond_0

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v13

    packed-switch v13, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v13}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v13, Lcom/vungle/ads/internal/model/f1;->a:Lcom/vungle/ads/internal/model/f1;

    const/4 v15, 0x7

    invoke-interface {v0, v1, v15, v13, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit16 v14, v14, 0x80

    goto :goto_0

    :pswitch_1
    sget-object v13, Lv12;->a:Lv12;

    const/4 v15, 0x6

    invoke-interface {v0, v1, v15, v13, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v14, v14, 0x40

    goto :goto_0

    :pswitch_2
    sget-object v13, Lv12;->a:Lv12;

    const/4 v15, 0x5

    invoke-interface {v0, v1, v15, v13, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v14, v14, 0x20

    goto :goto_0

    :pswitch_3
    sget-object v13, Lv12;->a:Lv12;

    const/4 v15, 0x4

    invoke-interface {v0, v1, v15, v13, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v14, v14, 0x10

    goto :goto_0

    :pswitch_4
    sget-object v13, LQT0;->a:LQT0;

    const/4 v15, 0x3

    invoke-interface {v0, v1, v15, v13, v8}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    or-int/lit8 v14, v14, 0x8

    goto :goto_0

    :pswitch_5
    sget-object v13, Lv12;->a:Lv12;

    const/4 v15, 0x2

    invoke-interface {v0, v1, v15, v13, v9}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    or-int/lit8 v14, v14, 0x4

    goto :goto_0

    :pswitch_6
    sget-object v13, Lcom/vungle/ads/internal/model/w0;->a:Lcom/vungle/ads/internal/model/w0;

    invoke-interface {v0, v1, v2, v13, v10}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    or-int/lit8 v14, v14, 0x2

    goto :goto_0

    :pswitch_7
    new-instance v13, LUh;

    sget-object v15, Lv12;->a:Lv12;

    const/4 v2, 0x0

    invoke-direct {v13, v15, v2}, LUh;-><init>(LyF0;I)V

    invoke-interface {v0, v1, v3, v13, v11}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    or-int/lit8 v14, v14, 0x1

    const/4 v2, 0x1

    goto :goto_0

    :pswitch_8
    move v12, v3

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v13, Lcom/vungle/ads/internal/model/u1;

    move-object v15, v11

    check-cast v15, Ljava/util/List;

    move-object/from16 v16, v10

    check-cast v16, Lcom/vungle/ads/internal/model/y0;

    move-object/from16 v17, v9

    check-cast v17, Ljava/lang/String;

    move-object/from16 v18, v8

    check-cast v18, Ljava/lang/Long;

    move-object/from16 v19, v7

    check-cast v19, Ljava/lang/String;

    move-object/from16 v20, v6

    check-cast v20, Ljava/lang/String;

    move-object/from16 v21, v5

    check-cast v21, Ljava/lang/String;

    move-object/from16 v22, v4

    check-cast v22, Lcom/vungle/ads/internal/model/h1;

    invoke-direct/range {v13 .. v22}, Lcom/vungle/ads/internal/model/u1;-><init>(ILjava/util/List;Lcom/vungle/ads/internal/model/y0;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/model/h1;)V

    return-object v13

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_8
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

    sget-object v0, Lcom/vungle/ads/internal/model/s1;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/u1;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/s1;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/u1;->a(Lcom/vungle/ads/internal/model/u1;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
