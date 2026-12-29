.class public final Lvp2;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final a:Lup2;

.field public final b:Z

.field public final c:Lcom/facebook/react/bridge/WritableMap;

.field public final d:Lcom/facebook/react/bridge/WritableMap;


# direct methods
.method public constructor <init>(IILup2;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V
    .locals 1

    const-string v0, "targetRect"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "thresholdRect"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, Lvp2;->a:Lup2;

    iput-boolean p6, p0, Lvp2;->b:Z

    invoke-static {p4}, Lwp2;->c(Landroid/graphics/Rect;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    iput-object p1, p0, Lvp2;->c:Lcom/facebook/react/bridge/WritableMap;

    invoke-static {p5}, Lwp2;->c(Landroid/graphics/Rect;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    iput-object p1, p0, Lvp2;->d:Lcom/facebook/react/bridge/WritableMap;

    return-void
.end method


# virtual methods
.method public final experimental_isSynchronous()Z
    .locals 1

    iget-boolean v0, p0, Lvp2;->b:Z

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lvp2;->a:Lup2;

    iget v1, v1, Lup2;->a:I

    const-string v2, "mode"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "targetRect"

    iget-object v2, p0, Lvp2;->c:Lcom/facebook/react/bridge/WritableMap;

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v1, "thresholdRect"

    iget-object v2, p0, Lvp2;->d:Lcom/facebook/react/bridge/WritableMap;

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "modeChange"

    return-object v0
.end method
