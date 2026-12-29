.class public final LSh2;
.super Ldi2;
.source "SourceFile"

# interfaces
.implements LRh2;


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Lcom/facebook/react/bridge/ReadableArray;

.field public d:I

.field public final synthetic e:Lei2;


# direct methods
.method public constructor <init>(Lei2;ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    iput-object p1, p0, LSh2;->e:Lei2;

    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    const/4 p1, 0x0

    iput p1, p0, LSh2;->d:I

    iput-object p3, p0, LSh2;->b:Ljava/lang/String;

    iput-object p4, p0, LSh2;->c:Lcom/facebook/react/bridge/ReadableArray;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, LSh2;->d:I

    return v0
.end method

.method public final b()V
    .locals 1

    iget v0, p0, LSh2;->d:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LSh2;->d:I

    return-void
.end method

.method public final c()V
    .locals 4

    iget-object v0, p0, LSh2;->e:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, LSh2;->b:Ljava/lang/String;

    iget-object v2, p0, LSh2;->c:Lcom/facebook/react/bridge/ReadableArray;

    iget v3, p0, Ldi2;->a:I

    invoke-virtual {v0, v3, v1, v2}, LN61;->dispatchCommand(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public final execute()V
    .locals 4

    :try_start_0
    iget-object v0, p0, LSh2;->e:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget v1, p0, Ldi2;->a:I

    iget-object v2, p0, LSh2;->b:Ljava/lang/String;

    iget-object v3, p0, LSh2;->c:Lcom/facebook/react/bridge/ReadableArray;

    invoke-virtual {v0, v1, v2, v3}, LN61;->dispatchCommand(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    sget-object v1, Lei2;->A:Ljava/lang/String;

    new-instance v2, Ljava/lang/RuntimeException;

    const-string v3, "Error dispatching View Command"

    invoke-direct {v2, v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
