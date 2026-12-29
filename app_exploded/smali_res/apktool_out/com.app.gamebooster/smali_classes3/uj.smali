.class public final Luj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adjust/sdk/AttributionHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/adjust/sdk/AttributionHandler;I)V
    .locals 0

    iput p2, p0, Luj;->a:I

    iput-object p1, p0, Luj;->b:Lcom/adjust/sdk/AttributionHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Luj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Luj;->b:Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->h(Lcom/adjust/sdk/AttributionHandler;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Luj;->b:Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->b(Lcom/adjust/sdk/AttributionHandler;)V

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->f(Lcom/adjust/sdk/AttributionHandler;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Luj;->b:Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->g(Lcom/adjust/sdk/AttributionHandler;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
