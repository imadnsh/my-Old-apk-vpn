.class public final Lmk2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LGe0;

.field public g:Lte0;

.field public h:F

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lnk2;

.field public k:I


# direct methods
.method public constructor <init>(Lnk2;LAF;)V
    .locals 0

    iput-object p1, p0, Lmk2;->j:Lnk2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lmk2;->i:Ljava/lang/Object;

    iget p1, p0, Lmk2;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lmk2;->k:I

    iget-object p1, p0, Lmk2;->j:Lnk2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lnk2;->a(LIb;Lrl;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
