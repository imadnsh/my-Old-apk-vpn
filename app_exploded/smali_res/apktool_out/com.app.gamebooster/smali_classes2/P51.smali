.class public final LP51;
.super Lkg0;
.source "SourceFile"


# instance fields
.field public final e:Z


# direct methods
.method public constructor <init>(LM61;)V
    .locals 0

    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    iget-boolean p1, p1, Ljg0;->h:Z

    iput-boolean p1, p0, LP51;->e:Z

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v0, "pointerInside"

    iget-boolean v1, p0, LP51;->e:Z

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method
