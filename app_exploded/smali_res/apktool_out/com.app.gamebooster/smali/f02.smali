.class public final Lf02;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lg02;

.field public g:LA90;

.field public h:Lh02;

.field public i:LZA0;

.field public j:Ljava/lang/Object;

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lg02;

.field public m:I


# direct methods
.method public constructor <init>(Lg02;LyF;)V
    .locals 0

    iput-object p1, p0, Lf02;->l:Lg02;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lf02;->k:Ljava/lang/Object;

    iget p1, p0, Lf02;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lf02;->m:I

    iget-object p1, p0, Lf02;->l:Lg02;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lg02;->collect(LA90;LyF;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
