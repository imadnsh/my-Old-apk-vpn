.class public final LrG0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Lcom/facebook/react/bridge/UIManager;

.field public final c:LjG0;

.field public final d:I


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrG0;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v0, 0x2

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    iput-object v0, p0, LrG0;->b:Lcom/facebook/react/bridge/UIManager;

    new-instance v0, LjG0;

    invoke-direct {v0}, LjG0;-><init>()V

    iput-object v0, p0, LrG0;->c:LjG0;

    invoke-static {p1}, LpY0;->t(Lcom/facebook/react/bridge/ReactContext;)I

    move-result p1

    iput p1, p0, LrG0;->d:I

    return-void
.end method
