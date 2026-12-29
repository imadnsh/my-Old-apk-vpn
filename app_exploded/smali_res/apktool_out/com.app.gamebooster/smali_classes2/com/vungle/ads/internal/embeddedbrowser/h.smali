.class public abstract Lcom/vungle/ads/internal/embeddedbrowser/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/d0;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;Lcom/vungle/ads/internal/embeddedbrowser/o;Ljava/lang/Object;Lte0;Lte0;)V
    .locals 13

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "resolution"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coordinator"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "owner"

    move-object/from16 v9, p8

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onAdClick"

    move-object/from16 v10, p9

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onAdLeftApplication"

    move-object/from16 v11, p10

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, v6, Lcom/vungle/ads/internal/embeddedbrowser/a0;

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lcom/vungle/ads/internal/embeddedbrowser/o;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "EmbeddedBrowserClickFlow"

    const-string v1, "browser already active, click consumed"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    if-eqz p2, :cond_1

    const/4 v1, 0x0

    const/4 v5, 0x1

    move-object v2, p0

    move-object v0, p2

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-static/range {v0 .. v5}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    invoke-interface {v11}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :cond_1
    invoke-static/range {p3 .. p5}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/d0;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v0

    const/4 v12, 0x0

    if-eqz v0, :cond_2

    invoke-static {p0, p1, v0}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/e;->b:Lcom/vungle/ads/internal/embeddedbrowser/e;

    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/g;->b:Lcom/vungle/ads/internal/embeddedbrowser/g;

    move-object/from16 v3, p5

    invoke-static {v7, v3, v0, v1, v12}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/e;Lcom/vungle/ads/internal/embeddedbrowser/g;Z)V

    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    invoke-interface {v11}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :cond_2
    move-object/from16 v3, p5

    if-eqz v0, :cond_3

    move-object v1, p0

    move-object v6, p1

    move-object v2, v0

    move-object v4, v3

    move-object v3, v7

    move-object v0, v8

    move-object v5, v9

    move-object v7, v11

    invoke-virtual/range {v0 .. v7}, Lcom/vungle/ads/internal/embeddedbrowser/o;->a(Landroid/content/Context;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/Object;Ljava/lang/String;Lte0;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v12, 0x1

    :cond_3
    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    if-eqz v12, :cond_4

    goto :goto_0

    :cond_4
    const/4 v5, 0x1

    const/16 v6, 0x10

    const/4 v0, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    move-object v1, p1

    move-object/from16 v3, p5

    invoke-static/range {v0 .. v6}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface/range {p10 .. p10}, Lte0;->invoke()Ljava/lang/Object;

    :cond_5
    :goto_0
    return-void
.end method
