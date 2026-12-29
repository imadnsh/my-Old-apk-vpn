.class public final Lgb;
.super Lcom/facebook/react/bridge/GuardedRunnable;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/swmansion/worklets/AndroidUIScheduler;Lcom/facebook/react/bridge/JSExceptionHandler;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lgb;->a:I

    .line 2
    iput-object p1, p0, Lgb;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/JSExceptionHandler;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/facebook/react/bridge/ReactContext;I)V
    .locals 0

    .line 1
    iput p3, p0, Lgb;->a:I

    iput-object p1, p0, Lgb;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method


# virtual methods
.method public final runGuarded()V
    .locals 4

    iget v0, p0, Lgb;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgb;->b:Ljava/lang/Object;

    check-cast v0, Lei2;

    invoke-virtual {v0}, Lei2;->c()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lgb;->b:Ljava/lang/Object;

    check-cast v0, LuA1;

    invoke-static {v0}, LuA1;->i(LuA1;)LS92;

    move-result-object v1

    iget-object v1, v1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    iget v3, v0, LuA1;->c:I

    iget v0, v0, LuA1;->d:I

    invoke-virtual {v1, v2, v3, v0}, Lcom/facebook/react/uimanager/UIManagerModule;->updateNodeSize(III)V

    :cond_0
    return-void

    :pswitch_1
    iget-object v0, p0, Lgb;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/worklets/AndroidUIScheduler;

    iget-object v0, v0, Lcom/swmansion/worklets/AndroidUIScheduler;->c:Lk5;

    invoke-virtual {v0}, Lk5;->run()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
