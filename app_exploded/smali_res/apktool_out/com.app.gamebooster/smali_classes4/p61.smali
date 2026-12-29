.class public final Lp61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjA1;


# instance fields
.field public final synthetic a:Lcom/facebook/react/bridge/ReactContext;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp61;->a:Lcom/facebook/react/bridge/ReactContext;

    iput-object p2, p0, Lp61;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    iget-object v0, p0, Lp61;->a:Lcom/facebook/react/bridge/ReactContext;

    if-eq p1, v0, :cond_0

    iget-object p1, p0, Lp61;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_0
    return-void
.end method
