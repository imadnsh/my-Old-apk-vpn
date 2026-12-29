.class public abstract Lkg0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(Ljg0;)V
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Ljg0;->x:I

    iput v0, p0, Lkg0;->a:I

    iget v0, p1, Ljg0;->d:I

    iput v0, p0, Lkg0;->b:I

    iget v0, p1, Ljg0;->f:I

    iput v0, p0, Lkg0;->c:I

    iget p1, p1, Ljg0;->C:I

    iput p1, p0, Lkg0;->d:I

    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    const-string v0, "numberOfPointers"

    iget v1, p0, Lkg0;->a:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "handlerTag"

    iget v1, p0, Lkg0;->b:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "state"

    iget v1, p0, Lkg0;->c:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "pointerType"

    iget v1, p0, Lkg0;->d:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-void
.end method
