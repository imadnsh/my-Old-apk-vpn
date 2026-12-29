.class public final LEh2;
.super Lcom/facebook/react/bridge/GuardedRunnable;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/facebook/react/uimanager/UIManagerModule;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/UIManagerModule;Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/Object;)V
    .locals 0

    iput-object p1, p0, LEh2;->c:Lcom/facebook/react/uimanager/UIManagerModule;

    iput p3, p0, LEh2;->a:I

    iput-object p4, p0, LEh2;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method


# virtual methods
.method public final runGuarded()V
    .locals 3

    iget-object v0, p0, LEh2;->c:Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-static {v0}, Lcom/facebook/react/uimanager/UIManagerModule;->a(Lcom/facebook/react/uimanager/UIManagerModule;)LCh2;

    move-result-object v0

    iget-object v1, v0, LCh2;->d:LuS1;

    iget v2, p0, LEh2;->a:I

    invoke-virtual {v1, v2}, LuS1;->a(I)LeC1;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Attempt to set local data for view with unknown tag: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v2, p0, LEh2;->b:Ljava/lang/Object;

    invoke-interface {v1, v2}, LeC1;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LCh2;->f()V

    return-void
.end method
