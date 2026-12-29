.class public final LUw0;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final a:LUY;

.field public final b:LhE1;


# direct methods
.method public constructor <init>(IILUY;LhE1;)V
    .locals 1

    const-string v0, "mInsets"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mFrame"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, LUw0;->a:LUY;

    iput-object p4, p0, LUw0;->b:LhE1;

    return-void
.end method


# virtual methods
.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 6

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LUw0;->a:LUY;

    invoke-static {v2}, Lfk0;->G(LUY;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "insets"

    invoke-interface {v0, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v2, "rect"

    iget-object v3, p0, LUw0;->b:LhE1;

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, v3, LhE1;->a:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v4, v1

    const-string v1, "x"

    invoke-interface {v2, v1, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, v3, LhE1;->b:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v4, v1

    const-string v1, "y"

    invoke-interface {v2, v1, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, v3, LhE1;->c:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v4, v1

    const-string v1, "width"

    invoke-interface {v2, v1, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, v3, LhE1;->d:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v3, v1

    const-string v1, "height"

    invoke-interface {v2, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "frame"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topInsetsChange"

    return-object v0
.end method
