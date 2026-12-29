.class public final LBi;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/util/List;

.field public g:LX7;

.field public h:I

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LCi;

.field public l:I


# direct methods
.method public constructor <init>(LCi;LAF;)V
    .locals 0

    iput-object p1, p0, LBi;->k:LCi;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LBi;->j:Ljava/lang/Object;

    iget p1, p0, LBi;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LBi;->l:I

    iget-object p1, p0, LBi;->k:LCi;

    invoke-virtual {p1, p0}, LCi;->b(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
