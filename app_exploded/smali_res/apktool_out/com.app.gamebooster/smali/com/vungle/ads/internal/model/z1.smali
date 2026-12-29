.class public final Lcom/vungle/ads/internal/model/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/z1;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/z1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/z1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/z1;->a:Lcom/vungle/ads/internal/model/z1;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.ConfigPayload"

    const/16 v3, 0x15

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "reuse_assets"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "config"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "endpoints"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "log_metrics"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "placements"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "user"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "config_extension"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "disable_ad_id"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ri_enabled"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "session_timeout"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "wait_for_connectivity_for_tpat"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "sdk_session_timeout"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "signals_disabled"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "fpd_enabled"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "rta_debugging"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "config_last_validated_ts"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "auto_redirect"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "enable_ot"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "prewarm_webview"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "vm_templates"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ilrd"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/z1;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 24

    sget-object v0, Lcom/vungle/ads/internal/model/d2;->a:Lcom/vungle/ads/internal/model/d2;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/model/h2;->a:Lcom/vungle/ads/internal/model/h2;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v2, Lcom/vungle/ads/internal/model/k2;->a:Lcom/vungle/ads/internal/model/k2;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    sget-object v3, Lcom/vungle/ads/internal/model/d3;->a:Lcom/vungle/ads/internal/model/d3;

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    new-instance v4, LUh;

    sget-object v5, Lcom/vungle/ads/internal/model/u3;->a:Lcom/vungle/ads/internal/model/u3;

    const/4 v6, 0x0

    invoke-direct {v4, v5, v6}, LUh;-><init>(LyF0;I)V

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v4

    sget-object v5, Lcom/vungle/ads/internal/model/g3;->a:Lcom/vungle/ads/internal/model/g3;

    invoke-static {v5}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v5

    sget-object v7, Lv12;->a:Lv12;

    invoke-static {v7}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v8

    sget-object v9, Lsp;->a:Lsp;

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v10

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v11

    sget-object v12, LEx0;->a:LEx0;

    invoke-static {v12}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v13

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v14

    invoke-static {v12}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v15

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v16

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v17

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v18

    sget-object v19, LQT0;->a:LQT0;

    invoke-static/range {v19 .. v19}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v19

    sget-object v20, Lcom/vungle/ads/internal/model/a2;->a:Lcom/vungle/ads/internal/model/a2;

    invoke-static/range {v20 .. v20}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v20

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v21

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v9

    move/from16 v22, v6

    new-instance v6, LBj0;

    move-object/from16 v23, v0

    const/4 v0, 0x1

    invoke-direct {v6, v7, v12, v0}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-static {v6}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v6

    sget-object v7, Lcom/vungle/ads/internal/model/u2;->a:Lcom/vungle/ads/internal/model/u2;

    invoke-static {v7}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v7

    const/16 v12, 0x15

    new-array v12, v12, [LyF0;

    aput-object v23, v12, v22

    aput-object v1, v12, v0

    const/4 v0, 0x2

    aput-object v2, v12, v0

    const/4 v0, 0x3

    aput-object v3, v12, v0

    const/4 v0, 0x4

    aput-object v4, v12, v0

    const/4 v0, 0x5

    aput-object v5, v12, v0

    const/4 v0, 0x6

    aput-object v8, v12, v0

    const/4 v0, 0x7

    aput-object v10, v12, v0

    const/16 v0, 0x8

    aput-object v11, v12, v0

    const/16 v0, 0x9

    aput-object v13, v12, v0

    const/16 v0, 0xa

    aput-object v14, v12, v0

    const/16 v0, 0xb

    aput-object v15, v12, v0

    const/16 v0, 0xc

    aput-object v16, v12, v0

    const/16 v0, 0xd

    aput-object v17, v12, v0

    const/16 v0, 0xe

    aput-object v18, v12, v0

    const/16 v0, 0xf

    aput-object v19, v12, v0

    const/16 v0, 0x10

    aput-object v20, v12, v0

    const/16 v0, 0x11

    aput-object v21, v12, v0

    const/16 v0, 0x12

    aput-object v9, v12, v0

    const/16 v0, 0x13

    aput-object v6, v12, v0

    const/16 v0, 0x14

    aput-object v7, v12, v0

    return-object v12
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 48

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/z1;->b:LGp1;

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

    const/16 v24, 0x1

    const/16 v26, 0x0

    :goto_0
    move-object/from16 v25, v2

    if-eqz v24, :cond_0

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v2

    move-object/from16 v27, v3

    const/4 v3, 0x2

    packed-switch v2, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v2}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v2, Lcom/vungle/ads/internal/model/u2;->a:Lcom/vungle/ads/internal/model/u2;

    const/16 v3, 0x14

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const/high16 v2, 0x100000

    or-int v26, v26, v2

    move-object/from16 v2, v25

    move-object/from16 v3, v27

    goto :goto_0

    :pswitch_1
    new-instance v2, LBj0;

    sget-object v3, Lv12;->a:Lv12;

    move-object/from16 v31, v4

    sget-object v4, LEx0;->a:LEx0;

    move-object/from16 v32, v15

    const/4 v15, 0x1

    invoke-direct {v2, v3, v4, v15}, LBj0;-><init>(LyF0;LyF0;I)V

    const/16 v3, 0x13

    invoke-interface {v0, v1, v3, v2, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/high16 v3, 0x80000

    move-object v5, v2

    move-object/from16 v16, v21

    move-object/from16 v2, v25

    move-object/from16 v15, v32

    :goto_1
    const/4 v4, 0x0

    goto/16 :goto_3

    :pswitch_2
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0x12

    invoke-interface {v0, v1, v3, v2, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/high16 v3, 0x40000

    move-object v6, v2

    :goto_2
    move-object/from16 v16, v21

    move-object/from16 v2, v25

    goto :goto_1

    :pswitch_3
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0x11

    invoke-interface {v0, v1, v3, v2, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/high16 v3, 0x20000

    move-object v7, v2

    goto :goto_2

    :pswitch_4
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lcom/vungle/ads/internal/model/a2;->a:Lcom/vungle/ads/internal/model/a2;

    const/16 v3, 0x10

    invoke-interface {v0, v1, v3, v2, v8}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/high16 v3, 0x10000

    move-object v8, v2

    goto :goto_2

    :pswitch_5
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, LQT0;->a:LQT0;

    const/16 v3, 0xf

    invoke-interface {v0, v1, v3, v2, v9}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const v3, 0x8000

    move-object v9, v2

    goto :goto_2

    :pswitch_6
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0xe

    invoke-interface {v0, v1, v3, v2, v10}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x4000

    move-object v10, v2

    goto :goto_2

    :pswitch_7
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0xd

    invoke-interface {v0, v1, v3, v2, v11}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x2000

    move-object v11, v2

    goto :goto_2

    :pswitch_8
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0xc

    invoke-interface {v0, v1, v3, v2, v12}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x1000

    move-object v12, v2

    goto :goto_2

    :pswitch_9
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, LEx0;->a:LEx0;

    const/16 v3, 0xb

    invoke-interface {v0, v1, v3, v2, v13}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x800

    move-object v13, v2

    goto :goto_2

    :pswitch_a
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, Lsp;->a:Lsp;

    const/16 v3, 0xa

    invoke-interface {v0, v1, v3, v2, v14}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x400

    move-object v14, v2

    goto/16 :goto_2

    :pswitch_b
    move-object/from16 v31, v4

    move-object/from16 v32, v15

    sget-object v2, LEx0;->a:LEx0;

    const/16 v3, 0x9

    invoke-interface {v0, v1, v3, v2, v15}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x200

    move-object v15, v2

    goto/16 :goto_2

    :pswitch_c
    move-object/from16 v31, v4

    sget-object v2, Lsp;->a:Lsp;

    move-object/from16 v4, v27

    const/16 v3, 0x8

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x100

    move-object/from16 v27, v2

    goto/16 :goto_2

    :pswitch_d
    move-object/from16 v31, v4

    move-object/from16 v4, v27

    sget-object v2, Lsp;->a:Lsp;

    const/4 v3, 0x7

    move-object/from16 v4, v25

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x80

    move-object/from16 v16, v21

    goto/16 :goto_1

    :pswitch_e
    move-object/from16 v31, v4

    move-object/from16 v4, v25

    sget-object v2, Lv12;->a:Lv12;

    const/4 v3, 0x6

    move-object/from16 v4, v17

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x40

    move-object/from16 v17, v2

    goto/16 :goto_2

    :pswitch_f
    move-object/from16 v31, v4

    move-object/from16 v4, v17

    sget-object v2, Lcom/vungle/ads/internal/model/g3;->a:Lcom/vungle/ads/internal/model/g3;

    const/4 v3, 0x5

    move-object/from16 v4, v18

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0x20

    move-object/from16 v18, v2

    goto/16 :goto_2

    :pswitch_10
    move-object/from16 v31, v4

    move-object/from16 v4, v18

    const/16 v3, 0x10

    new-instance v2, LUh;

    sget-object v3, Lcom/vungle/ads/internal/model/u3;->a:Lcom/vungle/ads/internal/model/u3;

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LUh;-><init>(LyF0;I)V

    move-object/from16 v4, v19

    const/4 v3, 0x4

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    move-object/from16 v16, v21

    move-object/from16 v2, v25

    const/16 v3, 0x10

    goto/16 :goto_1

    :pswitch_11
    move-object/from16 v31, v4

    move-object/from16 v4, v19

    const/16 v3, 0x8

    sget-object v2, Lcom/vungle/ads/internal/model/d3;->a:Lcom/vungle/ads/internal/model/d3;

    const/4 v3, 0x3

    move-object/from16 v4, v20

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    move-object/from16 v16, v21

    move-object/from16 v2, v25

    const/16 v3, 0x8

    goto/16 :goto_1

    :pswitch_12
    move-object/from16 v31, v4

    move-object/from16 v4, v20

    const/16 v30, 0x4

    sget-object v2, Lcom/vungle/ads/internal/model/k2;->a:Lcom/vungle/ads/internal/model/k2;

    move-object/from16 v4, v21

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v2

    move-object/from16 v2, v25

    move/from16 v3, v30

    goto/16 :goto_1

    :pswitch_13
    move-object/from16 v31, v4

    move-object/from16 v4, v21

    sget-object v2, Lcom/vungle/ads/internal/model/h2;->a:Lcom/vungle/ads/internal/model/h2;

    move-object/from16 v16, v4

    move-object/from16 v4, v22

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    move-object/from16 v2, v25

    const/4 v3, 0x2

    goto/16 :goto_1

    :pswitch_14
    move-object/from16 v31, v4

    move-object/from16 v16, v21

    move-object/from16 v4, v22

    const/4 v3, 0x1

    sget-object v2, Lcom/vungle/ads/internal/model/d2;->a:Lcom/vungle/ads/internal/model/d2;

    move-object/from16 v3, v23

    const/4 v4, 0x0

    invoke-interface {v0, v1, v4, v2, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v23, v2

    move-object/from16 v2, v25

    const/4 v3, 0x1

    :goto_3
    or-int v26, v26, v3

    move-object/from16 v21, v16

    :goto_4
    move-object/from16 v3, v27

    move-object/from16 v4, v31

    goto/16 :goto_0

    :pswitch_15
    move-object/from16 v31, v4

    move-object/from16 v16, v21

    move-object/from16 v3, v23

    const/4 v4, 0x0

    move/from16 v24, v4

    move-object/from16 v2, v25

    goto :goto_4

    :cond_0
    move-object/from16 v27, v3

    move-object/from16 v31, v4

    move-object/from16 v16, v21

    move-object/from16 v3, v23

    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    move-object/from16 v4, v25

    new-instance v25, Lcom/vungle/ads/internal/model/j3;

    move-object/from16 v23, v3

    check-cast v23, Lcom/vungle/ads/internal/model/f2;

    move-object/from16 v28, v22

    check-cast v28, Lcom/vungle/ads/internal/model/j2;

    move-object/from16 v29, v16

    check-cast v29, Lcom/vungle/ads/internal/model/m2;

    move-object/from16 v30, v20

    check-cast v30, Lcom/vungle/ads/internal/model/f3;

    check-cast v19, Ljava/util/List;

    move-object/from16 v32, v18

    check-cast v32, Lcom/vungle/ads/internal/model/i3;

    move-object/from16 v33, v17

    check-cast v33, Ljava/lang/String;

    move-object/from16 v34, v4

    check-cast v34, Ljava/lang/Boolean;

    move-object/from16 v35, v27

    check-cast v35, Ljava/lang/Boolean;

    move-object/from16 v36, v15

    check-cast v36, Ljava/lang/Integer;

    move-object/from16 v37, v14

    check-cast v37, Ljava/lang/Boolean;

    move-object/from16 v38, v13

    check-cast v38, Ljava/lang/Integer;

    move-object/from16 v39, v12

    check-cast v39, Ljava/lang/Boolean;

    move-object/from16 v40, v11

    check-cast v40, Ljava/lang/Boolean;

    move-object/from16 v41, v10

    check-cast v41, Ljava/lang/Boolean;

    move-object/from16 v42, v9

    check-cast v42, Ljava/lang/Long;

    move-object/from16 v43, v8

    check-cast v43, Lcom/vungle/ads/internal/model/c2;

    move-object/from16 v44, v7

    check-cast v44, Ljava/lang/Boolean;

    move-object/from16 v45, v6

    check-cast v45, Ljava/lang/Boolean;

    move-object/from16 v46, v5

    check-cast v46, Ljava/util/Map;

    move-object/from16 v47, v31

    check-cast v47, Lcom/vungle/ads/internal/model/c3;

    move-object/from16 v31, v19

    move-object/from16 v27, v23

    invoke-direct/range {v25 .. v47}, Lcom/vungle/ads/internal/model/j3;-><init>(ILcom/vungle/ads/internal/model/f2;Lcom/vungle/ads/internal/model/j2;Lcom/vungle/ads/internal/model/m2;Lcom/vungle/ads/internal/model/f3;Ljava/util/List;Lcom/vungle/ads/internal/model/i3;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Lcom/vungle/ads/internal/model/c2;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Lcom/vungle/ads/internal/model/c3;)V

    return-object v25

    :pswitch_data_0
    .packed-switch -0x1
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

    sget-object v0, Lcom/vungle/ads/internal/model/z1;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/j3;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/z1;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/j3;->a(Lcom/vungle/ads/internal/model/j3;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
