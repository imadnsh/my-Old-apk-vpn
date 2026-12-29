.class public final Lcom/vungle/ads/internal/model/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/g;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/g;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/g;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/g;->a:Lcom/vungle/ads/internal/model/g;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.AdPayload.AdUnit"

    const/16 v3, 0x1e

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "id"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_type"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_source"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "expiry"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "expiry_duration"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "deeplink_url"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "click_coordinates_enabled"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_load_optimization"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "mediation_name"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "info"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "sleep"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "error_code"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "tpat"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "vm_url"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "vm_version"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_market_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "notification"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "load_ad"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "viewability"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "template_type"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "template_settings"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "creative_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "app_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "show_close"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "show_close_incentivized"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ad_size"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "webview_settings"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "use_preloading"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "max_download_retry_attempts"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "embedded_browser_configs"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/g;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 32

    sget-object v0, Lv12;->a:Lv12;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    sget-object v4, LEx0;->a:LEx0;

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v5

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v6

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v7

    sget-object v8, Lsp;->a:Lsp;

    invoke-static {v8}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v9

    invoke-static {v8}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v10

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v11

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v12

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v13

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v14

    sget-object v15, Lcom/vungle/ads/internal/model/a0;->a:Lcom/vungle/ads/internal/model/a0;

    invoke-static {v15}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v15

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v16

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v17

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v18

    move-object/from16 v19, v1

    new-instance v1, LUh;

    move-object/from16 v20, v2

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LUh;-><init>(LyF0;I)V

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    move-object/from16 v21, v1

    new-instance v1, LUh;

    invoke-direct {v1, v0, v2}, LUh;-><init>(LyF0;I)V

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v22, Lcom/vungle/ads/internal/model/b0;->a:Lcom/vungle/ads/internal/model/b0;

    invoke-static/range {v22 .. v22}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v22

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v23

    sget-object v24, Lcom/vungle/ads/internal/model/x;->a:Lcom/vungle/ads/internal/model/x;

    invoke-static/range {v24 .. v24}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v24

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v25

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v26

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v27

    sget-object v28, Lcom/vungle/ads/internal/model/d;->a:Lcom/vungle/ads/internal/model/d;

    invoke-static/range {v28 .. v28}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v28

    sget-object v29, Lcom/vungle/ads/internal/model/h0;->a:Lcom/vungle/ads/internal/model/h0;

    invoke-static/range {v29 .. v29}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v29

    invoke-static {v8}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v8

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v4

    sget-object v30, Lcom/vungle/ads/internal/model/t;->a:Lcom/vungle/ads/internal/model/t;

    invoke-static/range {v30 .. v30}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v30

    move/from16 v31, v2

    const/16 v2, 0x1e

    new-array v2, v2, [LyF0;

    aput-object v19, v2, v31

    const/16 v19, 0x1

    aput-object v20, v2, v19

    const/16 v19, 0x2

    aput-object v3, v2, v19

    const/4 v3, 0x3

    aput-object v5, v2, v3

    const/4 v3, 0x4

    aput-object v6, v2, v3

    const/4 v3, 0x5

    aput-object v7, v2, v3

    const/4 v3, 0x6

    aput-object v9, v2, v3

    const/4 v3, 0x7

    aput-object v10, v2, v3

    const/16 v3, 0x8

    aput-object v11, v2, v3

    const/16 v3, 0x9

    aput-object v12, v2, v3

    const/16 v3, 0xa

    aput-object v13, v2, v3

    const/16 v3, 0xb

    aput-object v14, v2, v3

    const/16 v3, 0xc

    aput-object v15, v2, v3

    const/16 v3, 0xd

    aput-object v16, v2, v3

    const/16 v3, 0xe

    aput-object v17, v2, v3

    const/16 v3, 0xf

    aput-object v18, v2, v3

    const/16 v3, 0x10

    aput-object v21, v2, v3

    const/16 v3, 0x11

    aput-object v1, v2, v3

    const/16 v1, 0x12

    aput-object v22, v2, v1

    const/16 v1, 0x13

    aput-object v23, v2, v1

    const/16 v1, 0x14

    aput-object v24, v2, v1

    const/16 v1, 0x15

    aput-object v25, v2, v1

    const/16 v1, 0x16

    aput-object v0, v2, v1

    const/16 v0, 0x17

    aput-object v26, v2, v0

    const/16 v0, 0x18

    aput-object v27, v2, v0

    const/16 v0, 0x19

    aput-object v28, v2, v0

    const/16 v0, 0x1a

    aput-object v29, v2, v0

    const/16 v0, 0x1b

    aput-object v8, v2, v0

    const/16 v0, 0x1c

    aput-object v4, v2, v0

    const/16 v0, 0x1d

    aput-object v30, v2, v0

    return-object v2
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 65

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/g;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v4, 0x0

    move-object v2, v4

    move-object v3, v2

    move-object v5, v3

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v17, v15

    move-object/from16 v18, v17

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v21, v20

    move-object/from16 v22, v21

    move-object/from16 v23, v22

    move-object/from16 v24, v23

    move-object/from16 v25, v24

    move-object/from16 v26, v25

    move-object/from16 v27, v26

    move-object/from16 v28, v27

    move-object/from16 v29, v28

    move-object/from16 v30, v29

    move-object/from16 v31, v30

    move-object/from16 v32, v31

    const/16 v33, 0x1

    const/16 v34, 0x0

    :goto_0
    if-eqz v33, :cond_0

    move-object/from16 v35, v6

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v6

    move-object/from16 v36, v7

    const/4 v7, 0x2

    packed-switch v6, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v6}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v6, Lcom/vungle/ads/internal/model/t;->a:Lcom/vungle/ads/internal/model/t;

    const/16 v7, 0x1d

    invoke-interface {v0, v1, v7, v6, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const/high16 v7, 0x20000000

    :goto_1
    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v40, v2

    move-object v6, v5

    move/from16 v37, v7

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v26

    move-object/from16 v2, v30

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v3, v29

    :goto_2
    const/4 v4, 0x0

    goto/16 :goto_b

    :pswitch_1
    sget-object v6, LEx0;->a:LEx0;

    const/16 v7, 0x1c

    invoke-interface {v0, v1, v7, v6, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const/high16 v7, 0x10000000

    goto :goto_1

    :pswitch_2
    sget-object v6, Lsp;->a:Lsp;

    const/16 v7, 0x1b

    invoke-interface {v0, v1, v7, v6, v2}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/high16 v7, 0x8000000

    goto :goto_1

    :pswitch_3
    sget-object v6, Lcom/vungle/ads/internal/model/h0;->a:Lcom/vungle/ads/internal/model/h0;

    const/16 v7, 0x1a

    invoke-interface {v0, v1, v7, v6, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/high16 v7, 0x4000000

    goto :goto_1

    :pswitch_4
    sget-object v6, Lcom/vungle/ads/internal/model/d;->a:Lcom/vungle/ads/internal/model/d;

    const/16 v7, 0x19

    invoke-interface {v0, v1, v7, v6, v15}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    const/high16 v7, 0x2000000

    goto :goto_1

    :pswitch_5
    sget-object v6, LEx0;->a:LEx0;

    const/16 v7, 0x18

    invoke-interface {v0, v1, v7, v6, v14}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    const/high16 v7, 0x1000000

    goto :goto_1

    :pswitch_6
    sget-object v6, LEx0;->a:LEx0;

    const/16 v7, 0x17

    invoke-interface {v0, v1, v7, v6, v13}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    const/high16 v7, 0x800000

    goto :goto_1

    :pswitch_7
    sget-object v6, Lv12;->a:Lv12;

    const/16 v7, 0x16

    invoke-interface {v0, v1, v7, v6, v12}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    const/high16 v7, 0x400000

    goto :goto_1

    :pswitch_8
    sget-object v6, Lv12;->a:Lv12;

    const/16 v7, 0x15

    invoke-interface {v0, v1, v7, v6, v11}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    const/high16 v7, 0x200000

    goto :goto_1

    :pswitch_9
    sget-object v6, Lcom/vungle/ads/internal/model/x;->a:Lcom/vungle/ads/internal/model/x;

    const/16 v7, 0x14

    invoke-interface {v0, v1, v7, v6, v10}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    const/high16 v7, 0x100000

    goto/16 :goto_1

    :pswitch_a
    sget-object v6, Lv12;->a:Lv12;

    const/16 v7, 0x13

    invoke-interface {v0, v1, v7, v6, v9}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    const/high16 v7, 0x80000

    goto/16 :goto_1

    :pswitch_b
    sget-object v6, Lcom/vungle/ads/internal/model/b0;->a:Lcom/vungle/ads/internal/model/b0;

    const/16 v7, 0x12

    invoke-interface {v0, v1, v7, v6, v8}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    const/high16 v7, 0x40000

    goto/16 :goto_1

    :pswitch_c
    new-instance v6, LUh;

    sget-object v7, Lv12;->a:Lv12;

    move-object/from16 v40, v2

    const/4 v2, 0x0

    invoke-direct {v6, v7, v2}, LUh;-><init>(LyF0;I)V

    const/16 v2, 0x11

    move-object/from16 v7, v36

    invoke-interface {v0, v1, v2, v6, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    const/high16 v2, 0x20000

    move-object/from16 v6, v35

    move-object/from16 v35, v7

    move-object/from16 v7, v32

    move-object/from16 v32, v6

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move/from16 v37, v2

    move-object/from16 v36, v3

    :goto_3
    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v26

    move-object/from16 v3, v29

    :goto_4
    move-object/from16 v2, v30

    :goto_5
    move-object/from16 v26, v4

    goto/16 :goto_2

    :pswitch_d
    move-object/from16 v40, v2

    move-object/from16 v7, v36

    new-instance v2, LUh;

    sget-object v6, Lv12;->a:Lv12;

    move-object/from16 v36, v3

    const/4 v3, 0x0

    invoke-direct {v2, v6, v3}, LUh;-><init>(LyF0;I)V

    move-object/from16 v3, v35

    const/16 v6, 0x10

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const/high16 v2, 0x10000

    move-object v3, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v3

    move/from16 v37, v2

    move-object/from16 v35, v7

    move-object/from16 v16, v14

    move-object/from16 v14, v26

    move-object/from16 v3, v29

    move-object/from16 v2, v30

    move-object/from16 v7, v32

    move-object/from16 v26, v4

    move-object/from16 v32, v6

    const/4 v4, 0x0

    :goto_6
    move-object v6, v5

    move-object/from16 v5, v18

    goto/16 :goto_b

    :pswitch_e
    move-object/from16 v40, v2

    move-object/from16 v7, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v35

    sget-object v2, Lv12;->a:Lv12;

    const/16 v6, 0xf

    move-object/from16 v35, v7

    move-object/from16 v7, v32

    invoke-interface {v0, v1, v6, v2, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const v7, 0x8000

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v32, v3

    move-object v6, v5

    move/from16 v37, v7

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v26

    move-object/from16 v3, v29

    move-object v7, v2

    move-object/from16 v26, v4

    move-object/from16 v2, v30

    goto/16 :goto_2

    :pswitch_f
    move-object/from16 v7, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v35

    move-object/from16 v35, v7

    move-object/from16 v40, v2

    move-object/from16 v7, v32

    sget-object v2, Lv12;->a:Lv12;

    const/16 v6, 0xe

    move-object/from16 v32, v3

    move-object/from16 v3, v31

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x4000

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v31, v2

    :goto_7
    move/from16 v37, v3

    goto/16 :goto_3

    :pswitch_10
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v31

    sget-object v2, Lv12;->a:Lv12;

    const/16 v6, 0xd

    move-object/from16 v3, v30

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x2000

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move/from16 v37, v3

    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v26

    move-object/from16 v3, v29

    goto/16 :goto_5

    :pswitch_11
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v30

    sget-object v2, Lcom/vungle/ads/internal/model/a0;->a:Lcom/vungle/ads/internal/model/a0;

    const/16 v6, 0xc

    move-object/from16 v3, v29

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/16 v2, 0x1000

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move/from16 v37, v2

    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v26

    goto/16 :goto_4

    :pswitch_12
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v29

    sget-object v2, LEx0;->a:LEx0;

    const/16 v6, 0xb

    move-object/from16 v3, v28

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x800

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v28, v2

    goto/16 :goto_7

    :pswitch_13
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v28

    sget-object v2, LEx0;->a:LEx0;

    const/16 v6, 0xa

    move-object/from16 v3, v27

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x400

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v27, v2

    goto/16 :goto_7

    :pswitch_14
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v27

    sget-object v2, Lv12;->a:Lv12;

    const/16 v6, 0x9

    move-object/from16 v3, v26

    invoke-interface {v0, v1, v6, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x200

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move/from16 v37, v3

    move-object/from16 v26, v4

    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v3, v29

    const/4 v4, 0x0

    move-object v14, v2

    :goto_8
    move-object/from16 v2, v30

    goto/16 :goto_b

    :pswitch_15
    move-object/from16 v40, v2

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v3, v26

    sget-object v2, Lv12;->a:Lv12;

    move-object/from16 v6, v25

    move-object/from16 v25, v3

    const/16 v3, 0x8

    invoke-interface {v0, v1, v3, v2, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x100

    move-object v6, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    move/from16 v37, v3

    move-object/from16 v26, v4

    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v25

    move-object/from16 v3, v29

    const/4 v4, 0x0

    move-object/from16 v25, v2

    goto :goto_8

    :pswitch_16
    move-object/from16 v40, v2

    move-object/from16 v6, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    sget-object v2, Lsp;->a:Lsp;

    const/4 v3, 0x7

    move-object/from16 v26, v4

    move-object/from16 v4, v24

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x80

    move-object v4, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v4

    move-object/from16 v24, v2

    :goto_9
    move/from16 v37, v3

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v3, v29

    move-object/from16 v2, v30

    const/4 v4, 0x0

    move-object/from16 v25, v6

    goto/16 :goto_6

    :pswitch_17
    move-object/from16 v40, v2

    move-object/from16 v6, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v4, v24

    sget-object v2, Lsp;->a:Lsp;

    const/4 v3, 0x6

    move-object/from16 v4, v23

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x40

    move-object v4, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v4

    move-object/from16 v23, v2

    goto :goto_9

    :pswitch_18
    move-object/from16 v40, v2

    move-object/from16 v6, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v4, v23

    sget-object v2, Lv12;->a:Lv12;

    const/4 v3, 0x5

    move-object/from16 v4, v22

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x20

    move-object v4, v9

    move-object v9, v8

    move-object/from16 v8, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v4

    move-object/from16 v22, v2

    goto :goto_9

    :pswitch_19
    move-object/from16 v40, v2

    move-object/from16 v2, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    const/16 v6, 0x10

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v4, v22

    sget-object v3, LEx0;->a:LEx0;

    move-object/from16 v6, v21

    move-object/from16 v21, v2

    const/4 v2, 0x4

    invoke-interface {v0, v1, v2, v3, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v5

    move-object/from16 v16, v14

    move-object/from16 v5, v18

    move-object/from16 v14, v25

    move-object/from16 v3, v29

    const/4 v4, 0x0

    const/16 v37, 0x10

    move-object/from16 v25, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object v8, v2

    goto/16 :goto_8

    :pswitch_1a
    move-object/from16 v40, v2

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v4, v22

    const/16 v3, 0x8

    sget-object v2, LEx0;->a:LEx0;

    const/4 v3, 0x3

    move-object/from16 v4, v20

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v3, v29

    move-object/from16 v2, v30

    const/4 v4, 0x0

    const/16 v37, 0x8

    :goto_a
    move-object/from16 v25, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object v8, v6

    goto/16 :goto_6

    :pswitch_1b
    move-object/from16 v6, v36

    move-object/from16 v36, v3

    move v3, v7

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v6

    move-object/from16 v40, v2

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v26, v4

    move-object/from16 v4, v20

    sget-object v2, Lv12;->a:Lv12;

    move-object/from16 v4, v19

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v3, v29

    move-object/from16 v2, v30

    const/4 v4, 0x0

    const/16 v37, 0x4

    goto :goto_a

    :pswitch_1c
    move-object/from16 v6, v36

    move-object/from16 v36, v3

    move v3, v7

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v6

    move-object/from16 v40, v2

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v26, v4

    move-object/from16 v4, v19

    sget-object v2, Lv12;->a:Lv12;

    move-object/from16 v16, v4

    move-object/from16 v4, v18

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v16

    move-object/from16 v3, v29

    const/4 v4, 0x0

    const/16 v37, 0x2

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v25, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object v8, v6

    move-object v6, v5

    move-object v5, v2

    goto/16 :goto_8

    :pswitch_1d
    move-object/from16 v40, v2

    move-object/from16 v16, v19

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v4, v18

    const/4 v3, 0x1

    sget-object v2, Lv12;->a:Lv12;

    move-object/from16 v3, v17

    move-object/from16 v17, v4

    const/4 v4, 0x0

    invoke-interface {v0, v1, v4, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v3, v29

    const/16 v37, 0x1

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v25, v21

    move-object/from16 v21, v15

    move-object v15, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object v8, v6

    move-object v6, v5

    move-object/from16 v5, v17

    move-object/from16 v17, v2

    goto/16 :goto_8

    :goto_b
    or-int v34, v34, v37

    move/from16 v29, v33

    move-object/from16 v33, v7

    move-object/from16 v7, v35

    move/from16 v35, v34

    move/from16 v34, v29

    move-object/from16 v29, v21

    move-object/from16 v21, v8

    move-object v8, v9

    move-object v9, v10

    move-object v10, v11

    move-object v11, v12

    move-object v12, v13

    move-object v13, v15

    move-object/from16 v15, v29

    move-object/from16 v30, v3

    move-object/from16 v29, v28

    move-object/from16 v28, v27

    move-object/from16 v27, v14

    move-object/from16 v14, v16

    move-object/from16 v16, v5

    move-object v5, v6

    move-object/from16 v6, v32

    move-object/from16 v32, v31

    move-object/from16 v31, v2

    move-object/from16 v3, v36

    move-object/from16 v2, v40

    goto :goto_c

    :pswitch_1e
    move-object/from16 v40, v2

    move-object/from16 v16, v19

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v7, v32

    move-object/from16 v32, v35

    move-object/from16 v35, v36

    move-object/from16 v36, v3

    move-object/from16 v26, v4

    move-object/from16 v3, v17

    move-object/from16 v17, v18

    const/4 v4, 0x0

    move-object/from16 v2, v21

    move-object/from16 v21, v6

    move-object/from16 v6, v32

    move-object/from16 v32, v31

    move-object/from16 v31, v30

    move-object/from16 v30, v29

    move-object/from16 v29, v28

    move-object/from16 v28, v27

    move-object/from16 v27, v25

    move-object/from16 v25, v2

    move-object/from16 v33, v7

    move-object/from16 v16, v17

    move-object/from16 v7, v35

    move-object/from16 v17, v3

    move/from16 v35, v34

    move/from16 v34, v4

    move-object/from16 v2, v40

    move-object/from16 v3, v36

    :goto_c
    move-object/from16 v18, v16

    move-object/from16 v4, v26

    move-object/from16 v26, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v29

    move-object/from16 v29, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v32

    move-object/from16 v32, v33

    move/from16 v33, v34

    move/from16 v34, v35

    goto/16 :goto_0

    :cond_0
    move-object/from16 v40, v2

    move-object/from16 v36, v3

    move-object/from16 v35, v7

    move-object/from16 v3, v17

    move-object/from16 v17, v18

    move-object/from16 v16, v19

    move-object/from16 v7, v32

    move-object/from16 v32, v6

    move-object/from16 v6, v21

    move-object/from16 v21, v25

    move-object/from16 v25, v26

    move-object/from16 v26, v4

    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v33, Lcom/vungle/ads/internal/model/i;

    move-object v0, v3

    check-cast v0, Ljava/lang/String;

    move-object/from16 v18, v17

    check-cast v18, Ljava/lang/String;

    move-object/from16 v37, v16

    check-cast v37, Ljava/lang/String;

    move-object/from16 v38, v20

    check-cast v38, Ljava/lang/Integer;

    move-object/from16 v39, v6

    check-cast v39, Ljava/lang/Integer;

    check-cast v22, Ljava/lang/String;

    move-object/from16 v41, v23

    check-cast v41, Ljava/lang/Boolean;

    move-object/from16 v42, v24

    check-cast v42, Ljava/lang/Boolean;

    move-object/from16 v43, v21

    check-cast v43, Ljava/lang/String;

    move-object/from16 v44, v25

    check-cast v44, Ljava/lang/String;

    move-object/from16 v45, v27

    check-cast v45, Ljava/lang/Integer;

    move-object/from16 v46, v28

    check-cast v46, Ljava/lang/Integer;

    move-object/from16 v47, v29

    check-cast v47, Ljava/util/Map;

    move-object/from16 v48, v30

    check-cast v48, Ljava/lang/String;

    move-object/from16 v49, v31

    check-cast v49, Ljava/lang/String;

    move-object/from16 v50, v7

    check-cast v50, Ljava/lang/String;

    move-object/from16 v51, v32

    check-cast v51, Ljava/util/List;

    move-object/from16 v52, v35

    check-cast v52, Ljava/util/List;

    move-object/from16 v53, v8

    check-cast v53, Lcom/vungle/ads/internal/model/d0;

    move-object/from16 v54, v9

    check-cast v54, Ljava/lang/String;

    move-object/from16 v55, v10

    check-cast v55, Lcom/vungle/ads/internal/model/z;

    move-object/from16 v56, v11

    check-cast v56, Ljava/lang/String;

    move-object/from16 v57, v12

    check-cast v57, Ljava/lang/String;

    move-object/from16 v58, v13

    check-cast v58, Ljava/lang/Integer;

    move-object/from16 v59, v14

    check-cast v59, Ljava/lang/Integer;

    move-object/from16 v60, v15

    check-cast v60, Lcom/vungle/ads/internal/model/f;

    move-object/from16 v61, v36

    check-cast v61, Lcom/vungle/ads/internal/model/j0;

    move-object/from16 v62, v40

    check-cast v62, Ljava/lang/Boolean;

    move-object/from16 v63, v26

    check-cast v63, Ljava/lang/Integer;

    move-object/from16 v64, v5

    check-cast v64, Ljava/util/List;

    move-object/from16 v35, v0

    move-object/from16 v36, v18

    move-object/from16 v40, v22

    invoke-direct/range {v33 .. v64}, Lcom/vungle/ads/internal/model/i;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/vungle/ads/internal/model/d0;Ljava/lang/String;Lcom/vungle/ads/internal/model/z;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vungle/ads/internal/model/f;Lcom/vungle/ads/internal/model/j0;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V

    return-object v33

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

    sget-object v0, Lcom/vungle/ads/internal/model/g;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/i;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/g;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/i;->a(Lcom/vungle/ads/internal/model/i;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
