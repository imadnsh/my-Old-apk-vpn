.class public final LoN1;
.super LYJ0;
.source "SourceFile"


# instance fields
.field public final z:Lcom/facebook/react/bridge/ReactContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, LYJ0;-><init>()V

    iput-object p1, p0, LoN1;->z:Lcom/facebook/react/bridge/ReactContext;

    return-void
.end method


# virtual methods
.method public final f(LO61;)V
    .locals 2

    const-string v0, "nativeViewHierarchyOptimizer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LoN1;->z:Lcom/facebook/react/bridge/ReactContext;

    const-class v0, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz p1, :cond_0

    new-instance v0, LWX0;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/uimanager/UIManagerModule;->addUIBlock(LBh2;)V

    :cond_0
    return-void
.end method
