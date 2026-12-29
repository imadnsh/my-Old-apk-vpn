.class public final LMj0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/react/bridge/WritableMap;

.field public final b:J

.field public final c:LeZ;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/WritableMap;JLeZ;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMj0;->a:Lcom/facebook/react/bridge/WritableMap;

    iput-wide p2, p0, LMj0;->b:J

    iput-object p4, p0, LMj0;->c:LeZ;

    return-void
.end method
