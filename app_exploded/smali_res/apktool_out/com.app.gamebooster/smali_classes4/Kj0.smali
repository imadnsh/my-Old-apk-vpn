.class public final LKj0;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final a:D


# direct methods
.method public constructor <init>(IID)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-wide p3, p0, LKj0;->a:D

    return-void
.end method


# virtual methods
.method public final getCoalescingKey()S
    .locals 2

    iget-wide v0, p0, LKj0;->a:D

    double-to-int v0, v0

    int-to-short v0, v0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "headerHeight"

    iget-wide v2, p0, LKj0;->a:D

    invoke-interface {v0, v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topHeaderHeightChange"

    return-object v0
.end method
