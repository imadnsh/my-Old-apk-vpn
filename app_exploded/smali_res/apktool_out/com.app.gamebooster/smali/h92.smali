.class public final synthetic Lh92;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lh92;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lh92;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/ironsource/dc;->b1()Lcom/ironsource/i6;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/ironsource/dc;->f1()Lcom/ironsource/Ie;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lcom/ironsource/dc;->h1()Lcom/ironsource/dc;

    move-result-object v0

    return-object v0

    :pswitch_2
    invoke-static {}, Lcom/ironsource/dc;->e1()Lcom/ironsource/S;

    move-result-object v0

    return-object v0

    :pswitch_3
    invoke-static {}, Lcom/ironsource/dc;->V0()Lcom/ironsource/vf;

    move-result-object v0

    return-object v0

    :pswitch_4
    invoke-static {}, Lcom/ironsource/dc;->K0()Lcom/ironsource/le;

    move-result-object v0

    return-object v0

    :pswitch_5
    invoke-static {}, Lcom/ironsource/dc;->R0()Lcom/ironsource/E8;

    move-result-object v0

    return-object v0

    :pswitch_6
    invoke-static {}, Lcom/ironsource/dc;->Y0()Lcom/ironsource/Ed;

    move-result-object v0

    return-object v0

    :pswitch_7
    invoke-static {}, Lcom/ironsource/dc;->X0()Lcom/ironsource/T3;

    move-result-object v0

    return-object v0

    :pswitch_8
    invoke-static {}, Lcom/ironsource/dc;->Q0()Lcom/ironsource/Gd;

    move-result-object v0

    return-object v0

    :pswitch_9
    invoke-static {}, Lcom/ironsource/dc;->g1()Lcom/ironsource/r;

    move-result-object v0

    return-object v0

    :pswitch_a
    invoke-static {}, Lcom/ironsource/dc;->P0()Lcom/ironsource/rf;

    move-result-object v0

    return-object v0

    :pswitch_b
    invoke-static {}, Lcom/ironsource/dc;->c1()Lcom/ironsource/F1;

    move-result-object v0

    return-object v0

    :pswitch_c
    invoke-static {}, Lcom/ironsource/dc;->L0()Lcom/ironsource/k9;

    move-result-object v0

    return-object v0

    :pswitch_d
    invoke-static {}, Lcom/ironsource/dc;->Z0()Lcom/ironsource/Sd;

    move-result-object v0

    return-object v0

    :pswitch_e
    invoke-static {}, Lcom/ironsource/dc;->M0()Lcom/ironsource/o5;

    move-result-object v0

    return-object v0

    :pswitch_f
    invoke-static {}, Lcom/ironsource/dc;->O0()Lcom/ironsource/Sd;

    move-result-object v0

    return-object v0

    :pswitch_10
    invoke-static {}, Lcom/ironsource/dc;->S0()Lcom/ironsource/sf;

    move-result-object v0

    return-object v0

    :pswitch_11
    invoke-static {}, Lcom/ironsource/ag;->e()LSG;

    move-result-object v0

    return-object v0

    :pswitch_12
    invoke-static {}, Lcom/ironsource/ag;->f()Lcom/ironsource/Fe;

    move-result-object v0

    return-object v0

    :pswitch_13
    new-instance v0, LJx;

    invoke-direct {v0}, LJx;-><init>()V

    return-object v0

    :pswitch_14
    invoke-static {}, Lcom/unity3d/ads/core/domain/WebViewScreenCapture;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :pswitch_15
    invoke-static {}, Lcom/unity3d/ads/adplayer/WebViewAdPlayer;->e()Lcom/unity3d/ads/adplayer/model/WebViewEvent;

    move-result-object v0

    return-object v0

    :pswitch_16
    invoke-static {}, Lcom/ironsource/We;->h()Lcom/ironsource/We;

    move-result-object v0

    return-object v0

    :pswitch_17
    invoke-static {}, Lcom/ironsource/We;->m()Lcom/ironsource/A7;

    move-result-object v0

    return-object v0

    :pswitch_18
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->a()Landroid/os/Handler;

    move-result-object v0

    return-object v0

    :pswitch_19
    new-instance v0, LnX1;

    new-instance v1, LT72;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, LT72;-><init>(I)V

    invoke-direct {v0, v1}, LnX1;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, LnX1;->d()V

    return-object v0

    :pswitch_1a
    sget-object v0, LA92;->b:Lz92;

    return-object v0

    :pswitch_1b
    new-instance v0, Lyx0;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_1c
    new-instance v0, Lyx0;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
