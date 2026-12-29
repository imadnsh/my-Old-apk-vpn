.class public final Ll21;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LlO1;

.field public g:LVE1;

.field public h:F

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LcT;

.field public k:I


# direct methods
.method public constructor <init>(LcT;LAF;)V
    .locals 0

    iput-object p1, p0, Ll21;->j:LcT;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Ll21;->i:Ljava/lang/Object;

    iget p1, p0, Ll21;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ll21;->k:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, Ll21;->j:LcT;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LcT;->a(LcT;LlO1;Li21;FFLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
