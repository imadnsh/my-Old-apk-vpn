.class public final synthetic Lcom/unity3d/coherence/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/unity3d/coherence/f;->a:J

    return-void
.end method


# virtual methods
.method public final a(IILjava/lang/String;)V
    .locals 2

    iget-wide v0, p0, Lcom/unity3d/coherence/f;->a:J

    invoke-static {v0, v1, p1, p2, p3}, Lcom/unity3d/coherence/CoherenceBridge;->postPlatformEvent(JIILjava/lang/String;)V

    return-void
.end method
