.class public final synthetic LSz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LqO;


# instance fields
.field public final synthetic a:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, LSz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->t:LqO;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LqO;->a()V

    :cond_0
    return-void
.end method
