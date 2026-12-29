.class public final LnO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adjust/sdk/ActivityPackage;

.field public final synthetic c:Lcom/adjust/sdk/SdkClickHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/adjust/sdk/SdkClickHandler;Lcom/adjust/sdk/ActivityPackage;I)V
    .locals 0

    iput p3, p0, LnO1;->a:I

    iput-object p1, p0, LnO1;->c:Lcom/adjust/sdk/SdkClickHandler;

    iput-object p2, p0, LnO1;->b:Lcom/adjust/sdk/ActivityPackage;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LnO1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LnO1;->b:Lcom/adjust/sdk/ActivityPackage;

    iget-object v1, p0, LnO1;->c:Lcom/adjust/sdk/SdkClickHandler;

    invoke-static {v1, v0}, Lcom/adjust/sdk/SdkClickHandler;->f(Lcom/adjust/sdk/SdkClickHandler;Lcom/adjust/sdk/ActivityPackage;)V

    invoke-static {v1}, Lcom/adjust/sdk/SdkClickHandler;->d(Lcom/adjust/sdk/SdkClickHandler;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LnO1;->c:Lcom/adjust/sdk/SdkClickHandler;

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->c(Lcom/adjust/sdk/SdkClickHandler;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LnO1;->b:Lcom/adjust/sdk/ActivityPackage;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->b(Lcom/adjust/sdk/SdkClickHandler;)Lcom/adjust/sdk/ILogger;

    move-result-object v1

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->c(Lcom/adjust/sdk/SdkClickHandler;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "Added sdk_click %d"

    invoke-interface {v1, v4, v3}, Lcom/adjust/sdk/ILogger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->b(Lcom/adjust/sdk/SdkClickHandler;)Lcom/adjust/sdk/ILogger;

    move-result-object v1

    invoke-virtual {v2}, Lcom/adjust/sdk/ActivityPackage;->getExtendedString()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "%s"

    invoke-interface {v1, v3, v2}, Lcom/adjust/sdk/ILogger;->verbose(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->d(Lcom/adjust/sdk/SdkClickHandler;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
