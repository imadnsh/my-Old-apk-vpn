.class public final Lcom/unity3d/coherence/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/unity3d/coherence/c;


# direct methods
.method public constructor <init>(Lcom/unity3d/coherence/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/coherence/d;->a:Lcom/unity3d/coherence/c;

    return-void
.end method


# virtual methods
.method public final a(Ly80;)[B
    .locals 3

    iget-object v0, p0, Lcom/unity3d/coherence/d;->a:Lcom/unity3d/coherence/c;

    iget-wide v0, v0, Lcom/unity3d/coherence/c;->c:J

    const/4 v2, 0x1

    iget p1, p1, Ly80;->b:I

    invoke-static {v0, v1, v2, p1}, Lcom/unity3d/coherence/CoherenceBridge;->getCommonAttributes(JII)[B

    move-result-object p1

    return-object p1
.end method
