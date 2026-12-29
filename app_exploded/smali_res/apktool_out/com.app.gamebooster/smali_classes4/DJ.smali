.class public final LDJ;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/io/Serializable;

.field public g:Ljava/util/Iterator;

.field public synthetic h:Ljava/lang/Object;

.field public i:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LDJ;->h:Ljava/lang/Object;

    iget p1, p0, LDJ;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LDJ;->i:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, LGz0;->u(Ljava/util/List;LWJ;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
