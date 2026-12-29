.class public final Lhy;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Landroid/content/Context;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/io/File;

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lhy;->j:Ljava/lang/Object;

    iget p1, p0, Lhy;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lhy;->k:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p0}, LIK1;->T(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Ljava/io/File;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
