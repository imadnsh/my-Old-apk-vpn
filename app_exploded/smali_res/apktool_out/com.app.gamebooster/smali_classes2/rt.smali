.class public final Lrt;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lzs1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lst;

.field public i:I


# direct methods
.method public constructor <init>(Lst;LAF;)V
    .locals 0

    iput-object p1, p0, Lrt;->h:Lst;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lrt;->g:Ljava/lang/Object;

    iget p1, p0, Lrt;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lrt;->i:I

    iget-object p1, p0, Lrt;->h:Lst;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lst;->e(Lzs1;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
