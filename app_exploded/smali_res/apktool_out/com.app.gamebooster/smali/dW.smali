.class public final LdW;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lkotlin/jvm/functions/Function2;

.field public g:Lql;

.field public h:LXE1;

.field public i:Lrw;

.field public j:LUp1;

.field public k:F

.field public synthetic l:Ljava/lang/Object;

.field public m:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LdW;->l:Ljava/lang/Object;

    iget p1, p0, LdW;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LdW;->m:I

    const/4 p1, 0x0

    const-wide/16 v0, 0x0

    invoke-static {p1, v0, v1, p1, p0}, LgW;->c(Lql;JLca;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
