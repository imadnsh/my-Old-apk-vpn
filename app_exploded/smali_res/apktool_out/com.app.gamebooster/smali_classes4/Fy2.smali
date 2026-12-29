.class public final synthetic LFy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LFy2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LFy2;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/ironsource/te;->c()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/ironsource/s3;->e()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lcom/ironsource/s3;->d()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :pswitch_3
    invoke-static {}, Lcom/ironsource/h8;->i()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_4
    invoke-static {}, Lcom/ironsource/h8;->h()Lcom/ironsource/Fe;

    move-result-object v0

    return-object v0

    :pswitch_5
    invoke-static {}, Lcom/ironsource/dc;->d1()Lcom/ironsource/O1;

    move-result-object v0

    return-object v0

    :pswitch_6
    invoke-static {}, Lcom/ironsource/dc;->N0()Lcom/ironsource/lg;

    move-result-object v0

    return-object v0

    :pswitch_7
    invoke-static {}, Lcom/ironsource/dc;->U0()Lcom/ironsource/D5;

    move-result-object v0

    return-object v0

    :pswitch_8
    invoke-static {}, Lcom/ironsource/dc;->T0()Lcom/ironsource/cf;

    move-result-object v0

    return-object v0

    :pswitch_9
    invoke-static {}, Lcom/ironsource/dc;->a1()Lcom/ironsource/q0;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
