.class public final LK41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic e:Lcom/facebook/react/bridge/Callback;


# direct methods
.method public constructor <init>(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;I)V
    .locals 0

    iput p1, p0, LK41;->b:I

    iput p4, p0, LK41;->c:I

    iput-object p2, p0, LK41;->d:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p3, p0, LK41;->e:Lcom/facebook/react/bridge/Callback;

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 4

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LK41;->d:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v1, p0, LK41;->e:Lcom/facebook/react/bridge/Callback;

    iget v2, p0, LK41;->b:I

    iget v3, p0, LK41;->c:I

    invoke-virtual {p1, v2, v0, v1, v3}, LL41;->q(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;I)V

    return-void
.end method
