.class public final LuP;
.super Lzy1;
.source "SourceFile"


# instance fields
.field public final f:Z


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/MainActivity;Z)V
    .locals 1

    const-string v0, "main"

    invoke-direct {p0, p1, v0}, Lzy1;-><init>(Lcom/facebook/react/ReactActivity;Ljava/lang/String;)V

    iput-boolean p2, p0, LuP;->f:Z

    return-void
.end method


# virtual methods
.method public final isFabricEnabled()Z
    .locals 1

    iget-boolean v0, p0, LuP;->f:Z

    return v0
.end method
