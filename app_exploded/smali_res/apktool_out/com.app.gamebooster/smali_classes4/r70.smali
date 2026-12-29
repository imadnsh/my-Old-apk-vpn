.class public final Lr70;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lt70;

.field public g:Lo70;

.field public h:Z

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lt70;

.field public k:I


# direct methods
.method public constructor <init>(Lt70;LAF;)V
    .locals 0

    iput-object p1, p0, Lr70;->j:Lt70;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lr70;->i:Ljava/lang/Object;

    iget p1, p0, Lr70;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr70;->k:I

    iget-object p1, p0, Lr70;->j:Lt70;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lt70;->a(LcK;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
