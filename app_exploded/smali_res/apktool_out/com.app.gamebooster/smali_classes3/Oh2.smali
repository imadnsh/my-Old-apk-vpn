.class public final LOh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lai2;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReadableMap;

.field public final b:Lcom/facebook/react/bridge/Callback;

.field public final synthetic c:Lei2;


# direct methods
.method public constructor <init>(Lei2;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOh2;->c:Lei2;

    iput-object p2, p0, LOh2;->a:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p3, p0, LOh2;->b:Lcom/facebook/react/bridge/Callback;

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 3

    iget-object v0, p0, LOh2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, LOh2;->a:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v2, p0, LOh2;->b:Lcom/facebook/react/bridge/Callback;

    invoke-virtual {v0, v1, v2}, LN61;->configureLayoutAnimation(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V

    return-void
.end method
