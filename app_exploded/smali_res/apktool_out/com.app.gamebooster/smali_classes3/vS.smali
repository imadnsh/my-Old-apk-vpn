.class public final LvS;
.super LSa1;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lty2;


# direct methods
.method public synthetic constructor <init>(Lty2;I)V
    .locals 0

    iput p2, p0, LvS;->a:I

    iput-object p1, p0, LvS;->b:Lty2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, LvS;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvS;->b:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LJS;

    new-instance v1, LES;

    const/4 v2, 0x3

    invoke-direct {v1, v0, v2}, LES;-><init>(LJS;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_0
    iget-object v0, p0, LvS;->b:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LJS;

    invoke-static {}, Lcom/facebook/react/devsupport/InspectorFlags;->getFuseboxEnabled()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, LJS;->h:LxS;

    iget-object v1, v1, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    if-eqz v1, :cond_0

    const-string/jumbo v2, "{ \"id\":1,\"method\":\"Debugger.disable\" }"

    invoke-interface {v1, v2}, LNm0;->sendEventToAllConnections(Ljava/lang/String;)V

    :cond_0
    new-instance v1, LES;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, LES;-><init>(LJS;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
