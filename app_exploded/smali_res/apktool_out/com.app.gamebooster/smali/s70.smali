.class public final Ls70;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lt70;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:LE70;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lt70;

.field public l:I


# direct methods
.method public constructor <init>(Lt70;LAF;)V
    .locals 0

    iput-object p1, p0, Ls70;->k:Lt70;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Ls70;->j:Ljava/lang/Object;

    iget p1, p0, Ls70;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ls70;->l:I

    iget-object p1, p0, Ls70;->k:Lt70;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lt70;->b(LzK;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
