.class public final LGB1;
.super Lcom/facebook/react/bridge/GuardedRunnable;
.source "SourceFile"


# instance fields
.field public final synthetic a:LHB1;

.field public final synthetic b:LSw0;


# direct methods
.method public constructor <init>(LHB1;LSw0;LS92;)V
    .locals 0

    iput-object p1, p0, LGB1;->a:LHB1;

    iput-object p2, p0, LGB1;->b:LSw0;

    invoke-direct {p0, p3}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method


# virtual methods
.method public final runGuarded()V
    .locals 8

    iget-object v0, p0, LGB1;->a:LHB1;

    invoke-virtual {v0}, LHB1;->getReactContext()LS92;

    move-result-object v1

    iget-object v1, v1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v3

    iget-object v0, p0, LGB1;->b:LSw0;

    iget v4, v0, LSw0;->b:I

    iget v5, v0, LSw0;->a:I

    iget v6, v0, LSw0;->d:I

    iget v7, v0, LSw0;->c:I

    invoke-virtual/range {v2 .. v7}, Lcom/facebook/react/uimanager/UIManagerModule;->updateInsetsPadding(IIIII)V

    :cond_0
    return-void
.end method
